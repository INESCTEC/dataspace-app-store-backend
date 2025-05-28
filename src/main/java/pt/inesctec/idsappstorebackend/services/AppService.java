/*
 *
 *  * Copyright (C) [2025], INESC TEC
 *  *
 *  * This software is authored by:
 *  * Fábio André Castanheira Luís Coelho
 *  *
 *  * This program is free software: you can redistribute it and/or modify it under the terms of the GNU Affero General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.
 *  * This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU Affero General Public License for more details.
 *  * You should have received a copy of the GNU Affero General Public License along with this program.  If not, see <https://www.gnu.org/licenses/>.
 *  *
 *
 */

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
