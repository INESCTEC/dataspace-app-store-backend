package pt.inesctec.idsappstorebackend.services;

import pt.inesctec.idsappstorebackend.entities.App;
import pt.inesctec.idsappstorebackend.models.AppCreateDTO;

public interface AppService {

    App createApp(AppCreateDTO appDTO, String userAccount,String appStoreId);

    void deleteApp(String appID);

    public App getApp(String appId);
}
