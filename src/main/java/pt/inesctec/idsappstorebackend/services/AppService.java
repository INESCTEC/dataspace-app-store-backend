package pt.inesctec.idsappstorebackend.services;

import pt.inesctec.idsappstorebackend.entities.App;
import pt.inesctec.idsappstorebackend.entities.UserAccount;
import pt.inesctec.idsappstorebackend.models.AppDTO;

public interface AppService {

    App createApp(AppDTO appDTO, String userAccount);

    void deleteApp(String appID);
}
