package pt.inesctec.idsappstorebackend.services;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Service;
import pt.inesctec.idsappstorebackend.entities.App;
import pt.inesctec.idsappstorebackend.entities.UserAccount;
import pt.inesctec.idsappstorebackend.models.AppDTO;
import pt.inesctec.idsappstorebackend.repositories.AppRepository;

@Service
@RequiredArgsConstructor
public class AppServiceImpl implements AppService{

    private final AppRepository appRepository;

    @Override
    public App createApp(AppDTO appDTO, String userAccount) {
        App app = new App();
        app.setActive(false);
        app.setVisible(true);
        app.setDescription(appDTO.getDescription());
        app.setName(appDTO.getName());
        app.setProvider(appDTO.getProvider());
        app.setBuiltForConnector(appDTO.getBuiltForConnector());
        app.setOpenAPIURL(appDTO.getOpenAPIURL());
        app.setCertificationStatus("None");
        app.setFkOwnerUserAccount(appDTO.getFkOwnerUserAccount());
        app.setFkAppStoreId(appDTO.getFkAppStoreId());
        app.setVersion(appDTO.getVersion());
        app.setFkOwnerUserAccount(userAccount);
        this.appRepository.save(app);
        return app;
    }

    @Override
    public void deleteApp(String appID) {

    }
}
