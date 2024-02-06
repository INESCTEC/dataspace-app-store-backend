package pt.inesctec.idsappstorebackend.services;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import pt.inesctec.idsappstorebackend.entities.App;
import pt.inesctec.idsappstorebackend.models.AppStoreDTO;
import pt.inesctec.idsappstorebackend.repositories.AppStoreRepository;
import pt.inesctec.idsappstorebackend.entities.AppStore;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AppStoreServiceImpl implements AppStoreService{

    private final AppStoreRepository appStoreRepository;

    private static final Logger LOG = LoggerFactory.getLogger(UserServiceJPA.class);

    public AppStore createAppStoreInstance(AppStoreDTO appStoreDTO){
        AppStore appStore = new AppStore();
        appStore.setDescription(appStoreDTO.getDescription());
        appStore.setRegistrationDate(LocalDateTime.now());
        this.appStoreRepository.save(appStore);

        return appStore;
    }

    public void deleteAppStoreInstance(String storeId){
        this.appStoreRepository.deleteById(storeId);
    }



}
