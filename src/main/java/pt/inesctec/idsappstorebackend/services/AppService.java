package pt.inesctec.idsappstorebackend.services;

import com.squareup.okhttp.Response;
import org.springframework.security.oauth2.jwt.Jwt;
import pt.inesctec.idsappstorebackend.entities.App;
import pt.inesctec.idsappstorebackend.entities.UserAccount;
import pt.inesctec.idsappstorebackend.models.AppCreateOrEditDTO;
import pt.inesctec.idsappstorebackend.models.AppVersionDTO;
import pt.inesctec.idsappstorebackend.models.AppVersionImageDTO;
import pt.inesctec.idsappstorebackend.models.AppVersionWithListDTO;
import pt.inesctec.idsappstorebackend.models.harbor.Artifact;
import pt.inesctec.idsappstorebackend.models.harbor.Tag;

import java.util.List;

public interface AppService {

    int createApp(AppCreateOrEditDTO appDTO, String userAccount, String appStoreId);

    int editApp(String appId,AppCreateOrEditDTO appDTO, String requesterUser);

    String createAppVersion(String appID, AppVersionDTO appVersionDTO, String requesterUser);

    int createAppVersionImage(String appId, String appVersionId, AppVersionImageDTO appVersionImageDTO, String userAccount);

    int editAppVersion(String appID, String appVersionId, AppVersionDTO appVersionDTO, String requesterUser);

    int toggleAppVisibility(String appID, boolean visible, String requesterUser);

    int deleteApp(String appID, String requesterUser);

    public int deleteAppVersion(String appID,String version, String requesterUser);

    App getApp(String appId);

    List<App> getUserApps(String userID);

    List<App> getUserAppPurchases(String userID);

    List<App> getAllApps(String appStoreId);

    List<App> getDownloadedAppsByUser(String fkUserId);

    int purchaseApp(String appId, String requesterUserId);

    void updateOpenAPIURL(String appId, String fileName);

    //List<Tag> getappVersionTags(String appId);

    AppVersionWithListDTO getappVersionTags(String appId,String appVersionId);

    List<Artifact> getappVersions(String appId);

    void updateSellerWalletAddress(String userAccountEmail, String sellerWalletAddress);

    void updateHasDockerComposeFile(String appId, String appVersionId, boolean value);

    int validateMarketPlaceAppTxn(Jwt principal, String appId, String hash);
}
