package pt.inesctec.idsappstorebackend.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pt.inesctec.idsappstorebackend.entities.App;
import pt.inesctec.idsappstorebackend.models.AppCreateDTO;
import pt.inesctec.idsappstorebackend.repositories.AppRepository;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AppServiceImpl implements AppService{

    private final AppRepository appRepository;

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
        app.setFkAppStoreId(UUID.fromString(appStoreId));
        app.setVersion(appDTO.getVersion());
        app.setFkOwnerUserAccount(userAccount);
        this.appRepository.save(app);
        return app;
    }

    @Override
    public void deleteApp(String appID) {
        this.appRepository.deleteById(UUID.fromString(appID));
    }

    public App getApp(String appId){
        return this.appRepository.findByAppId(UUID.fromString(appId));
    }
}
