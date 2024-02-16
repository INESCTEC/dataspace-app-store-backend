package pt.inesctec.idsappstorebackend.services;

import pt.inesctec.idsappstorebackend.entities.App;
import pt.inesctec.idsappstorebackend.models.AppCreateDTO;

import java.util.List;
import java.util.UUID;

public interface AppService {

    App createApp(AppCreateDTO appDTO, String userAccount,String appStoreId);

    void deleteApp(String appID);

    public App getApp(String appId);

    public List<App> getUserApps(String userID);

    public List<App> getAllApps(String appStoreId);
}
