package pt.inesctec.idsappstorebackend.services;

import pt.inesctec.idsappstorebackend.entities.App;
import pt.inesctec.idsappstorebackend.models.AppCreateDTO;
import pt.inesctec.idsappstorebackend.models.AppVersionDTO;

import java.util.List;

public interface AppService {

    int createApp(AppCreateDTO appDTO, String userAccount,String appStoreId);

    int createAppVersion(String appID, AppVersionDTO appVersionDTO);

    void deleteApp(String appID);

    void deleteAppVersion(String appID, String version);

    App getApp(String appId);

    List<App> getUserApps(String userID);

    List<App> getAllApps(String appStoreId);



}
