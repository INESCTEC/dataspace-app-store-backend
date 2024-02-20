package pt.inesctec.idsappstorebackend.services;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pt.inesctec.idsappstorebackend.entities.App;
import pt.inesctec.idsappstorebackend.entities.AppVersion;
import pt.inesctec.idsappstorebackend.exceptions.NotFoundException;
import pt.inesctec.idsappstorebackend.models.AppCreateDTO;
import pt.inesctec.idsappstorebackend.models.AppVersionDTO;
import pt.inesctec.idsappstorebackend.models.DockerImageTagsDTO;
import pt.inesctec.idsappstorebackend.repositories.AppRepository;
import pt.inesctec.idsappstorebackend.repositories.AppVersionRepository;
import pt.inesctec.idsappstorebackend.utils.Hash;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AppServiceImpl implements AppService{

    private final AppRepository appRepository;
    private final DockerRegistryService dockerRegistryService;
    private final AppVersionRepository appVersionRepository;

    @Override
    public int createApp(AppCreateDTO appDTO, String userAccount, String appStoreId) {
        App appInRepo = this.appRepository.findByName(appDTO.getName());
        if(appInRepo!=null)
            return 302; //found
        else {
            App app = new App();
            app.setActive(false);
            app.setVisible(true);
            app.setDescription(appDTO.getDescription());
            app.setRegistrationDate(LocalDateTime.now());
            app.setName(appDTO.getName());
            app.setProvider(appDTO.getProvider());
            app.setBuiltForConnector(appDTO.getBuiltForConnector());
            app.setOpenAPIURL(appDTO.getOpenAPIURL());
            app.setFkOwnerUserAccount(userAccount);
            app.setFkAppStoreId(appStoreId);
            app.setFkOwnerUserAccount(userAccount);
            app.setRegistryBaseURL(dockerRegistryService.getRegistryServerNoProtocol() + "/" + generateRegistryName(appDTO.getName()));
            this.appRepository.save(app);
            return 200; // created
        }
    }

    @Override
    public int createAppVersion(String appID, AppVersionDTO appVersionDTO) {
        App appInRepo = this.appRepository.findByAppId(appID);
        if(appInRepo==null)
            return 404; //found
        if(searchVersionInAppVersionList(appInRepo.getAppVersionList(),appVersionDTO.getVersion())==302)
            return 302;
        else{
            AppVersion appVersion = new AppVersion();
            appVersion.setVersionComments(appVersionDTO.getVersionComments());
            appVersion.setVersion(appVersionDTO.getVersion());
            appVersion.setCertificationStatus(appVersionDTO.getCertificationStatus());
            appVersion.setFkAppId(appID);
            appInRepo.addAppVersion(appVersion);
            this.appRepository.save(appInRepo);
            return 200;
        }
    }

    @Override
    //Deletes app and all images from the repository
    public void deleteApp(String appID) {
        //collecting app versions available
        App app = this.appRepository.findByAppId(appID);

        //collect all tags available in the registry for this image:
        DockerImageTagsDTO tags = null;
        try{
            tags = dockerRegistryService.listTags(extractRepositoryName(app.getRegistryBaseURL()));
        }
        catch (NotFoundException exception){
            System.err.println("Attempting to delete Image that is not found in registry. Going to continue.");
        }

        List<AppVersion> appVersionList = app.getAppVersionList();
        if(appVersionList!=null){
            for(AppVersion appVersion : appVersionList){
                //check if version exists in the registry tags list
                if(tags !=null && tags.getTags().contains(appVersion.getVersion())){
                    //delete image in registry
                    try{
                        dockerRegistryService.deleteImage(extractRepositoryName(app.getRegistryBaseURL()), appVersion.getVersion());
                    }
                    catch (RuntimeException ignored){

                    }
                }
            }
        }
        this.appRepository.deleteById(appID);
    }

    @Override

    public void deleteAppVersion(String appID,String version) {
        App app = this.appRepository.findByAppId(appID);
        List<AppVersion> appVersionList = app.getAppVersionList();
        if(appVersionList!=null){
            for(AppVersion appVersion : appVersionList){
                //check if version exists in the registry tags list
                if(appVersion.getVersion().equals(version)){
                    //delete image in registry
                    try{
                        dockerRegistryService.deleteImage(extractRepositoryName(app.getRegistryBaseURL()),appVersion.getVersion());
                    }
                    catch (RuntimeException ignored){

                    }
                    finally {
                        appVersionRepository.deleteByVersionAndFkAppId(version,app.getAppId());
                    }
                }
            }
        }
    }

    public App getApp(String appId){
        return this.appRepository.findByAppId(appId);
    }

    public List<App> getAllApps(String appStoreId){
        return this.appRepository.findByFkAppStoreId(appStoreId);
    }

    public List<App> getUserApps(String userID){
        return this.appRepository.findMyApps(userID);
    }

    private String extractRepositoryName(String registryBaseUrl){
        return registryBaseUrl.split("/")[1];
    }

    private String generateRegistryName(String appName){
        //remove all white space with dashes and limite max lenght to 20 chars if longer than that.
        String validatedName = appName.replaceAll("\\s+","-");
        if(validatedName.length()>20)
            validatedName=validatedName.substring(0,20);
        App app = this.appRepository.findByName(appName);
        //if the list is not empty, then the app must get a random name for the registry.
        if(app!=null) {
            try {
                validatedName= Hash.sha512(appName).substring(0,20);
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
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
}
