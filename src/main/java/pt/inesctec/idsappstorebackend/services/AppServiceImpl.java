package pt.inesctec.idsappstorebackend.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pt.inesctec.idsappstorebackend.entities.App;
import pt.inesctec.idsappstorebackend.models.AppCreateDTO;
import pt.inesctec.idsappstorebackend.repositories.AppRepository;
import pt.inesctec.idsappstorebackend.utils.Hash;

import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.util.UUID;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AppServiceImpl implements AppService{

    private final AppRepository appRepository;
    private final DockerRegistryService dockerRegistryService;

    @Override
    public App createApp(AppCreateDTO appDTO, String userAccount, String appStoreId) {
        App app = new App();
        app.setActive(false);
        app.setVisible(true);
        app.setDescription(appDTO.getDescription());
        app.setRegistrationDate(LocalDateTime.now());
        app.setName(appDTO.getName());
        app.setProvider(appDTO.getProvider());
        app.setBuiltForConnector(appDTO.getBuiltForConnector());
        app.setOpenAPIURL(appDTO.getOpenAPIURL());
        app.setCertificationStatus("None");
        app.setFkOwnerUserAccount(userAccount);
        app.setFkAppStoreId(appStoreId);
        app.setVersion(appDTO.getVersion());
        app.setFkOwnerUserAccount(userAccount);
        app.setRegistryBaseURL(dockerRegistryService.getRegistryServerNoProtocol()+"/"+generateRegistryName(appDTO.getName()));
        this.appRepository.save(app);
        return app;
    }

    @Override
    public void deleteApp(String appID) {
        this.appRepository.deleteById(appID);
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

    private String generateRegistryName(String appName){
        //remove all white space with dashes and limite max lenght to 20 chars if longer than that.
        String validatedName = appName.replaceAll("\\s+","-");
        if(validatedName.length()>20)
            validatedName.substring(0,20);
        List<App> appList = this.appRepository.findByName(appName);
        //if the list is not empty, then the app must get a random name for the registry.
        if(!appName.isEmpty()) {
            try {
                validatedName= Hash.sha512(appName).substring(0,20);
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
        return validatedName;
    }
}
