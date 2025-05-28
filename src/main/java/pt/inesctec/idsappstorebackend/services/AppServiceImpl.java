/*
 *
 *  * Copyright (C) [2025], INESC TEC
 *  *
 *  * This software is authored by:
 *  * Fábio André Castanheira Luís Coelho
 *  *
 *  * This program is free software: you can redistribute it and/or modify it under the terms of the GNU Affero General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.
 *  * This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU Affero General Public License for more details.
 *  * You should have received a copy of the GNU Affero General Public License along with this program.  If not, see <https://www.gnu.org/licenses/>.
 *  *
 *
 */

package pt.inesctec.idsappstorebackend.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.squareup.okhttp.ConnectionSpec;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import pt.inesctec.idsappstorebackend.entities.*;
import pt.inesctec.idsappstorebackend.exceptions.HarborClientException;
import pt.inesctec.idsappstorebackend.exceptions.NotFoundException;
import pt.inesctec.idsappstorebackend.models.*;
import pt.inesctec.idsappstorebackend.models.harbor.Artifact;
import pt.inesctec.idsappstorebackend.models.harbor.RepositoryReplyDTO;
import pt.inesctec.idsappstorebackend.models.harbor.Tag;
import pt.inesctec.idsappstorebackend.models.ids.SelfDescriptionDTO;
import pt.inesctec.idsappstorebackend.models.marketplace.MarketPlaceTxnReceiptDTO;
import pt.inesctec.idsappstorebackend.models.marketplace.Receipt;
import pt.inesctec.idsappstorebackend.repositories.*;
import pt.inesctec.idsappstorebackend.utils.CertificationLevels;
import pt.inesctec.idsappstorebackend.utils.Hash;
import pt.inesctec.idsappstorebackend.utils.ResponseMessage;
import reactor.core.publisher.Mono;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.Principal;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import static java.nio.charset.StandardCharsets.UTF_8;


@Service
@RequiredArgsConstructor
public class AppServiceImpl implements AppService{

    private final AppRepository appRepository;
    private final AppVersionRepository appVersionRepository;
    private final AppVersionImageRepository appVersionImageRepository;

    private final AppPurchaseRepository appPurchaseRepository;
    private final UserRepository userRepository;

    private final NotificationService notificationService;
    private final HarborServiceImpl harborService;
    private final IDPService idp;


    @Autowired
    private final OkHttpClient okhttpClient;

    @Value("${app.deployURL}")
    private String appDeployUrl;

    @Value("${app.deployURLFilesFolder}")
    private String appDeployFilesConfigFolder;

    @Value("${marketplace.buy_asset_url}")
    private String engMarketPlaceBaseUrl;

    @Override
    public int createApp(AppCreateOrEditDTO appDTO, String userAccountEmail, String appStoreId) {
        UserAccount userAccount = userRepository.findByEmail(userAccountEmail);
        if(this.harborService.userExistsInHarbor(userAccountEmail)){
            App appInRepo = this.appRepository.findByName(appDTO.getName().toLowerCase());
            if(appInRepo!=null)
                return 302; //found
            else {
                //create resources in Harbor
                String registryAppName = generateRegistryName(appDTO.getName().toLowerCase());
                try {
                    harborService.createProject(registryAppName);
                    harborService.addMemberToProject(registryAppName,userAccountEmail, HarborServiceImpl.PROJECT_ADMIN);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                App app = new App();
                app.setActive(true);
                app.setVisible(false);
                app.setDescription(appDTO.getDescription());
                app.setRegistrationDate(Timestamp.from(Instant.now()));
                app.setName(appDTO.getName());
                app.setProvider(appDTO.getProvider());
                app.setBuiltForConnector(appDTO.getBuiltForConnector());
                app.setConnectorVersion(appDTO.getConnectorVersion());
                app.setOpenAPIURL(appDTO.getOpenAPIURL());
                app.setDeployURL(appDTO.getDeployURL());
                app.setDockerRunCmd(appDTO.getDockerRunCmd());
                app.setFkOwnerUserAccount(userAccountEmail);
                app.setFkAppStoreId(appStoreId);
                app.setCertificationStatus(CertificationLevels.CERTIFIED);
                app.setType(appDTO.getType());
                app.setPrice(appDTO.getPrice());
                app.setRegistryBaseURL(harborService.getRegistryServerNoProtocol() + "/" + registryAppName);
                if(userAccount!=null){
                    app.setSellerWallet(userAccount.getSellerWallet());
                }
                this.appRepository.save(app);

                return 200; // created
            }
        }
        //the user does not exist in harbor and its needed.
        else return 404;
    }

    @Override
    public int editApp(String appId,AppCreateOrEditDTO appDTO, String requesterUser) {
        App appInRepo = this.appRepository.findByAppId(appId);
        String registryAppName = generateRegistryName(appInRepo.getName().toLowerCase());
        if(!requesterUser.equals(appInRepo.getFkOwnerUserAccount()))
            if(!idp.isUserAdmin(requesterUser)){
                return 403; // forbidden. Requester user does not own app.
            }
        if(appDTO.getName()!=null && !appDTO.getName().isEmpty())
            appInRepo.setName(appDTO.getName());
        if(appDTO.getBuiltForConnector()!=null && !appDTO.getBuiltForConnector().isEmpty())
            appInRepo.setBuiltForConnector(appDTO.getBuiltForConnector());
        if(appDTO.getConnectorVersion()!=null && !appDTO.getConnectorVersion().isEmpty())
            appInRepo.setConnectorVersion(appDTO.getConnectorVersion());
        if(appDTO.getDescription()!=null && !appDTO.getDescription().isEmpty())
            appInRepo.setDescription(appDTO.getDescription());
        if(appDTO.getOpenAPIURL()!=null && !appDTO.getOpenAPIURL().isEmpty())
            appInRepo.setOpenAPIURL(appDTO.getOpenAPIURL());
        if(appDTO.getDeployURL()!=null && !appDTO.getDeployURL().isEmpty())
            appInRepo.setDeployURL(appDTO.getDeployURL());
        if(appDTO.getDockerRunCmd()!=null && !appDTO.getDockerRunCmd().isEmpty())
            appInRepo.setDockerRunCmd(appDTO.getDockerRunCmd());
        if(appDTO.getType()!=null && !appDTO.getType().isEmpty())
            appInRepo.setType(appDTO.getType());
        if(appDTO.getProvider()!=null && !appDTO.getProvider().isEmpty())
            appInRepo.setProvider(appDTO.getProvider().toUpperCase());
        if(appDTO.getPrice()!=0){
            appInRepo.setPrice(appDTO.getPrice());
        }
        if(appDTO.getReadme()!=null && !appDTO.getReadme().isEmpty())
            appInRepo.setReadme(appDTO.getReadme());

        appInRepo.setBillable((appDTO.isBillable()));

        appRepository.save(appInRepo);

            try {
                harborService.updateProjectVisibility(registryAppName,!appDTO.isBillable());
            } catch (HarborClientException e) {
                return 206;
            } catch (IOException e) {

                throw new RuntimeException(e);
            }

        return 202;
    }

    @Override
    public String createAppVersion(String appID, AppVersionDTO appVersionDTO, String requesterUser) {
        App appInRepo = this.appRepository.findByAppId(appID);
        //check if user is owner of the app
        if(!requesterUser.equals(appInRepo.getFkOwnerUserAccount()))
            if(!idp.isUserAdmin(requesterUser)){
                return ""+403; // forbidden. Requester user does not own app.
            }
        if(appInRepo==null)
            return ""+404; //found
        if(searchVersionInAppVersionList(appInRepo.getAppVersionList(),appVersionDTO.getVersion())==302)
            return ""+302;
        else{
            AppVersion appVersion = new AppVersion();
            appVersion.setVersionComments(appVersionDTO.getVersionComments());
            appVersion.setVersion(appVersionDTO.getVersion());
            appVersion.setCertificationStatus(appVersionDTO.getCertificationStatus());
            appVersion.setFkAppId(appID);
            appInRepo.addAppVersion(appVersion);
            appInRepo.setCertificationStatus(CertificationLevels.CERTIFIED);
            this.appRepository.save(appInRepo);

            appInRepo = this.appRepository.findByAppId(appID);
            String versionID= this.searchVersionUUIDInAppVersionList(appInRepo.getAppVersionList(),appVersionDTO.getVersion());

            return versionID;
        }
    }

    @Override
    public int createAppVersionImage(String appId, String appVersionId, AppVersionImageDTO appVersionImageDTO, String requesterUser) {
        App appInRepo = this.appRepository.findByAppId(appId);
        //check if user is owner of the app
        if(!requesterUser.equals(appInRepo.getFkOwnerUserAccount()))
            if(!idp.isUserAdmin(requesterUser)){
                return 403; // forbidden. Requester user does not own app.
            }
        if(appInRepo==null)
            return 404; //found
        if(searchAppVersionImageFromAppList(appInRepo,appVersionId,appVersionImageDTO.getComponentName(),appVersionImageDTO.getComponentVersion())==302)
            return 302;
        else {
            AppVersionImage image = new AppVersionImage();
            image.setFkAppVersionId(appVersionId);
            image.setComponentName(appVersionImageDTO.getComponentName());
            image.setComponentVersion(appVersionImageDTO.getComponentVersion());
            image.setRegistryImageURLName(appInRepo.getRegistryBaseURL()+"/"+appVersionImageDTO.getComponentName()+":"+appVersionImageDTO.getComponentVersion());
            image.setImageType("docker");

            for(AppVersion version : appInRepo.getAppVersionList()){
                if(version.getAppVersionId().equals(appVersionId)){
                    version.getAppVersionImageList().add(image);
                }
            }
            this.appRepository.save(appInRepo);

            return 200;
        }
    }

    @Override
    public int editAppVersion(String appID, String appVersionId, AppVersionDTO appVersionDTO, String requesterUser) {
        App appInRepo = this.appRepository.findByAppId(appID);
        AppVersion appVersionInRepo = this.appVersionRepository.findByAppVersionIdAndFkAppId(appVersionId,appID);
        //check if user is owner of the app
        if(!requesterUser.equals(appInRepo.getFkOwnerUserAccount()))
            if(!idp.isUserAdmin(requesterUser)){
                return 403; // forbidden. Requester user does not own app.
            }
        if(appInRepo==null)
            return 404; //found
        if(appVersionInRepo.getVersion()!=null && !appVersionDTO.getVersion().isEmpty()){
            appVersionInRepo.setVersion(appVersionDTO.getVersion());
        }
        if(appVersionInRepo.getVersionComments()!=null && !appVersionDTO.getVersionComments().isEmpty()){
            appVersionInRepo.setVersionComments(appVersionDTO.getVersionComments());
        }
        if(appVersionInRepo.getCertificationStatus()!=null && !appVersionDTO.getCertificationStatus().isEmpty()){
            appVersionInRepo.setCertificationStatus(appVersionDTO.getCertificationStatus());
        }
        this.appVersionRepository.save(appVersionInRepo);

        return 202;
    }

    @Override
    public int toggleAppVisibility(String appID, boolean visible, String requesterUser) {
        App appInRepo = this.appRepository.findByAppId(appID);
        //check if user is owner of the app
        if(!requesterUser.equals(appInRepo.getFkOwnerUserAccount()))
            if(!idp.isUserAdmin(requesterUser)){
                return 403; // forbidden. Requester user does not own app.
            }
        if(appInRepo==null)
            return 404; //found
        appInRepo.setVisible(visible);
        appRepository.save(appInRepo);

        return 202;
    }

    @Override
    //Deletes app and all images from the repository
    public int deleteApp(String appID, String requesterUser) {
        //collecting app versions available
        App app = this.appRepository.findByAppId(appID);

        if(!requesterUser.equals(app.getFkOwnerUserAccount())){
            if(!idp.isUserAdmin(requesterUser)){
                return 403; // forbidden. Requester user does not own app.
            }
        }

        List<HarborResponse> repositoryRemovalReplyList = new ArrayList<>();
        HarborResponse projectRemovalReply = null;

        String registryAppName = generateRegistryName(app.getName().toLowerCase());
        try {
            List<RepositoryReplyDTO> repositories = harborService.getRepositories(registryAppName);

            if(repositories!=null && !repositories.isEmpty()) {
                for (RepositoryReplyDTO repo : repositories) {
                    repositoryRemovalReplyList.add(harborService.removeRepository(registryAppName, repo.getName().split("/")[1]));
                }
            }


            //if all repos were removed, the project can be removed.
            if(repositories.isEmpty() || repositoryRemovalReplyList.stream().allMatch(harborResponse -> harborResponse.getCode().equals("200"))){
                projectRemovalReply = harborService.removeProject(registryAppName);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (HarborClientException e) {

        }

        if(projectRemovalReply==null || projectRemovalReply.getCode().equals("200")){
            this.appRepository.deleteById(appID);
            return 200;
        }
        else{
            return 400;
        }
    }

    @Override
    public int deleteAppVersion(String appID, String version, String requesterUser) {
        App app = this.appRepository.findByAppId(appID);
        String appRegistryName = generateRegistryName(app.getName().toLowerCase());
        if(!requesterUser.equals(app.getFkOwnerUserAccount())){
            if(!idp.isUserAdmin(requesterUser)){
                return 403; // forbidden. Requester user does not own app.
            }
        }

        AppVersion appVersion = this.appVersionRepository.findByAppVersionIdAndFkAppId(version,appID);
        int res = 200;
        if(appVersion!=null){
            for(AppVersionImage appVersionImage : appVersion.getAppVersionImageList()){
               int aux = deleteAppVersionImage(app.getAppId(),appVersion.getAppVersionId(),appVersionImage.getVersionImageId(),requesterUser);
               if(aux!=200)
                   res = 400;
            }
            this.appVersionRepository.deleteByAppVersion(appVersion.getAppVersionId());
        }

        return res;

    }

    public int deleteAppVersionImage(String appID, String version, String imageIdString, String requesterUser) {
        AppVersionImage appVersionImage = this.appVersionImageRepository.findByVersionImageId(imageIdString);
        App app = this.appRepository.findByAppId(appID);

        String appRegistryName = generateRegistryName(app.getName().toLowerCase());
        HarborResponse artifactRemovalReply = null;
        if(!requesterUser.equals(app.getFkOwnerUserAccount())){
            if(!idp.isUserAdmin(requesterUser)){
                return 403; // forbidden. Requester user does not own app.
            }
        }
        {
            try {
                artifactRemovalReply = this.harborService.removeRepositoryArtifact(appRegistryName,appVersionImage.getComponentName(),appVersionImage.getComponentVersion());
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        this.appVersionImageRepository.deleteByAppVersionImageId(imageIdString);

        return Integer.parseInt(artifactRemovalReply.getCode());

    }

    public App getApp(String appId){
        return this.appRepository.findByAppId(appId);
    }

    public List<App> getAllApps(String appStoreId){
        return this.appRepository.findByFkAppStoreId(appStoreId);
    }

    @Override
    public List<App> getDownloadedAppsByUser(String userAccount) {
        return this.appRepository.findByAppDownloads_FkUser(userAccount);
    }

    public List<App> getUserApps(String userID){
        return this.appRepository.findMyApps(userID);
    }

    @Override
    public List<App> getUserAppPurchases(String userID) {
        List<AppPurchase> appPurchases = this.appPurchaseRepository.findByFkUser(userID);
        List<App> myAppPurchases = new ArrayList<>();

        if(appPurchases!=null && !appPurchases.isEmpty()){
            for(AppPurchase purchase : appPurchases){
                myAppPurchases.add(appRepository.findByAppId(purchase.getFkAppId()));
            }
        }
        return myAppPurchases;
    }

    private String extractRepositoryName(String registryBaseUrl){
        return registryBaseUrl.split("/")[1];
    }

    public String generateRegistryName(String appName){
        //remove all white space with dashes and limite max lenght to 30 chars if longer than that.
        String validatedName = appName.replaceAll("\\s+","-");
        if(validatedName.length()>30)
            validatedName=validatedName.substring(0,30);
        if(validatedName.charAt(validatedName.length()-1)=='-'){
            validatedName=validatedName.substring(0,validatedName.length()-1);
        }
        return validatedName;
    }

    private int searchVersionInAppVersionList(List<AppVersion> appVersionList, String version){
        int ret = 200;
        for(AppVersion appVersion : appVersionList){
            if (appVersion.getVersion().equals(version)) {
                ret = 302;
                break;
            }
        }
        return ret;
    }

    private String searchVersionUUIDInAppVersionList(List<AppVersion> appVersionList, String version){
        String ret="";
        for(AppVersion appVersion : appVersionList){
            if (appVersion.getVersion().equals(version)) {
                ret = appVersion.getAppVersionId();
                break;
            }
        }
        return ret;
    }

    private int searchAppVersionImageFromAppList(App app, String appVersionId, String appVersionImageName, String appVersionImageId){
        int ret = 200;
        for(AppVersion appVersion : app.getAppVersionList()){
            if(appVersion.getAppVersionId().equals(appVersionId))
                for(AppVersionImage image : appVersion.getAppVersionImageList()){
                    if(image.getComponentName().equals(appVersionImageName) && image.getComponentVersion().equals(appVersionImageId)){
                       ret = 302;
                    }
                }
        }
        return ret;
    }

    public int purchaseApp(String appId, String requesterUserId){
        App app = this.appRepository.findByAppId(appId);
        AppPurchase purchase = this.appPurchaseRepository.findByFkAppIdAndFkUser(appId,requesterUserId);
        if(app!=null && purchase == null){
            AppPurchase newPurchase = new AppPurchase();
            newPurchase.setFkUser(requesterUserId);
            newPurchase.setPurchasedDate(LocalDateTime.now());
            newPurchase.setFkAppId(appId);
            this.appPurchaseRepository.save(newPurchase);
            NotificationInputDTO notificationInputDTO = new NotificationInputDTO();
            notificationInputDTO.setAppId(appId);
            notificationInputDTO.setType("New App Download");
            notificationInputDTO.setMessage("App "+app.getName()+" downloaded once!");
            this.notificationService.createUserNotification(app.getFkOwnerUserAccount(),notificationInputDTO);
            return HttpStatus.OK.value();
        }
        //purchase exists already
        if(app!=null && purchase != null){
            return HttpStatus.FOUND.value();
        }
        else return HttpStatus.NOT_FOUND.value();

    }

    public List<Artifact> getappVersions(String appId){
        App app = appRepository.findByAppId(appId);
        String appRegistryName = generateRegistryName(app.getName().toLowerCase());
        List<Artifact> artifacts = null;

        try {
            artifacts = this.harborService.getArtifact(appRegistryName,appRegistryName+"-core");
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (HarborClientException e) {
            throw new RuntimeException(e);
        }
        return artifacts;
    }

    public AppVersionWithListDTO getappVersionTags(String appId,String appVersionId){
        App app = this.appRepository.findByAppId(appId);
        //String appRegistryName = generateRegistryName(app.getName().toLowerCase());
        String appRegistryName = app.getRegistryBaseURL().split("registry.haslab-dataspace.pt/")[1];
        AppVersion appVersion = this.appVersionRepository.findByAppVersionIdAndFkAppId(appVersionId,appId);

        List<AppVersion> appVersionList = app.getAppVersionList();

        List<Artifact> artifacts = null;

        AppVersionWithListDTO appVersionWithListDTO = new AppVersionWithListDTO();
        appVersionWithListDTO.setVersionId(appVersion.getAppVersionId());
        appVersionWithListDTO.setCertificationStatus(appVersion.getCertificationStatus());
        appVersionWithListDTO.setAppVersionName(appVersion.getVersion());
        appVersionWithListDTO.setRegistrationDate(appVersion.getRegistrationDate());
        appVersionWithListDTO.setVersionComments(appVersion.getVersionComments());

        List<AppVersionImageDTO> appVersionImageDTOS = new ArrayList<>();

        for(AppVersionImage image :appVersion.getAppVersionImageList()){
            try {
                artifacts = this.harborService.getArtifact(appRegistryName, image.getComponentName());
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (HarborClientException e) {
                throw new RuntimeException(e);
            }
            if(artifacts!=null && artifacts.size()>0){
                AppVersionImageDTO imageDTO = new AppVersionImageDTO();
                imageDTO.setComponentName(image.getComponentName());
                imageDTO.setVersionImageId(image.getVersionImageId());
                imageDTO.setRegistry_url(image.getRegistryImageURLName());
                imageDTO.setImageType("docker");
                for(Artifact artifact : artifacts){
                    if(artifact!=null && artifact.getTags()!=null){
                        for(Tag tag : artifact.getTags()){
                            if(tag.containsName(image.getComponentVersion())){
                                imageDTO.setComponentVersion(image.getComponentVersion());
                                imageDTO.setPushDate(tag.getPush_time());
                            }
                        }
                    }

                }
                appVersionImageDTOS.add(imageDTO);
            }
            if((artifacts==null || artifacts.size()==0) && image.getImageType().equals("exe")){
                AppVersionImageDTO imageDTO = new AppVersionImageDTO();
                imageDTO.setComponentName(image.getComponentName());
                imageDTO.setVersionImageId(image.getVersionImageId());
                imageDTO.setRegistry_url(image.getRegistryImageURLName());
                imageDTO.setImageType("exe");
                imageDTO.setComponentVersion(image.getComponentVersion());
                appVersionImageDTOS.add(imageDTO);
            }
        }
        appVersionWithListDTO.setAppVersionImageList(appVersionImageDTOS);

        return appVersionWithListDTO;
    }


    public void updateOpenAPIURL(String appId, String fileName){
        App app = getApp(appId);
        app.setOpenAPIURL(this.appDeployUrl+fileName);
        this.appRepository.save(app);
    }

    public void updateDeployURL(String appId, String imageName){
        App app = getApp(appId);
        app.setDeployURL(imageName);
        this.appRepository.save(app);
    }

    public void updateSellerWalletAddress(String userAccountEmail, String sellerWalletAddress){
        List<App> userApps = this.appRepository.findMyApps(userAccountEmail);
        for(App app : userApps){
            app.setSellerWallet(sellerWalletAddress);
        }
        this.appRepository.saveAll(userApps);
    }

    public void updateHasDockerComposeFile(String appId, String appVersionId, boolean value){
        AppVersion appVersion = this.appVersionRepository.findByAppVersionIdAndFkAppId(appVersionId,appId);
        appVersion.setHasComposeFile(value);
        this.appVersionRepository.save(appVersion);
    }

    public int validateMarketPlaceAppTxn(Jwt principal, String appId, String hash){
        int reply = 404;
        App app = appRepository.findByAppId(appId);
        String userAccount = idp.getUserEmailByAuthenticationPrincipal(principal);
        String appRegistryName = generateRegistryName(app.getName().toLowerCase());
        WebClient webClient = WebClient.builder()
                .baseUrl(engMarketPlaceBaseUrl)
                .build();

        String json= webClient.get()
                .uri("/receipts/search/findFiltered?appId="+appId+"&hash="+hash)
                .accept(MediaType.APPLICATION_JSON)
                .header("Authorization", "Bearer "+principal.getTokenValue())
                .retrieve()
                .bodyToMono(String.class)
                .onErrorResume(WebClientResponseException.class,
                        ex -> ex.getStatusCode() == HttpStatus.NOT_FOUND ? Mono.error(new NotFoundException()) : Mono.error(ex))
                .block();

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES,false);
        MarketPlaceTxnReceiptDTO marketPlaceTxnReceiptDTO;
        try {
            marketPlaceTxnReceiptDTO = mapper.readerFor(MarketPlaceTxnReceiptDTO.class).readValue(json);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        //validate
        if(marketPlaceTxnReceiptDTO!=null) {
            for (Receipt receipt : marketPlaceTxnReceiptDTO.get_embedded().getReceipts()) {
                if (receipt.getHash().equals(hash) && receipt.getAppId().equals(appId) && receipt.getBuyerId().equals(userAccount)){
                    reply = 200;

                    AppPurchase exists = appPurchaseRepository.findByFkAppIdAndFkUser(appId,receipt.getBuyerId());
                    if(exists==null){
                        AppPurchase appPurchase = new AppPurchase();
                        appPurchase.setPurchasedDate(receipt.getPurchaseDate().toInstant()
                                .atZone(ZoneId.systemDefault())
                                .toLocalDateTime());
                        appPurchase.setFkAppId(appId);
                        appPurchase.setFkUser(receipt.getBuyerId());
                        appPurchaseRepository.save(appPurchase);
                        try {
                            harborService.addMemberToProject(appRegistryName,userAccount, HarborServiceImpl.DEVELOPER);
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        notificationService.createUserNotification(receipt.getSellerId(),new NotificationInputDTO("User "+receipt.getBuyerId()+" purchased your app and is now using it.",appId,"Info"));
                    }
                }
            }
        }
        return reply;
    }
}
