package pt.inesctec.idsappstorebackend.services;

import pt.inesctec.idsappstorebackend.entities.AppStore;
import pt.inesctec.idsappstorebackend.models.AppStoreDTO;

import java.util.UUID;

public interface AppStoreService {

    public AppStore createAppStoreInstance(AppStoreDTO appStoreDTO);

    void deleteAppStoreInstance(String storeId);
}