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

package pt.inesctec.idsappstorebackend.utils;

public final class AppStorePaths {


    //Users
    public static final String USERS_PATH = "${base-path}/users";
    public static final String USERS_INFO = USERS_PATH + "/user/info";
    public static final String USERS_VERIFICATION_PATH = "${base-path}/users/verification";
    public static final String USERS_FORGOT_PASSWORD_PATH = "${base-path}/users/forgot-password";
    public static final String USERS_RESET_PASSWORD_PATH = "${base-path}/users/reset-password";
    public static final String USERS_CHANGE_PASSWORD_PATH = "${base-path}/users/change-password";

    public static final String USERS_UPDATE_IDS_INFO_PATH = "${base-path}/users/ids-info";
    public static final String USERS_PATH_ID = USERS_PATH + "/{userId}";
    public static final String USERS_SIGNUP_PATH = USERS_PATH + "/signup";
    public static final String USERS_LOGIN_PATH = USERS_PATH + "/login";
    public static final String USERS_ROLES_PATH = USERS_PATH + "/user/roles";

    //Store
    public static final String STORE_PATH = "${base-path}/store";

    //App
    public static final String APP_PATH = STORE_PATH + "/{appStoreId}/app";
    public static final String MY_APP_PATH = STORE_PATH + "/{appStoreId}/app/my-apps";
    public static final String MY_APP_PURCHASES_PATH = STORE_PATH + "/{appStoreId}/app/my-app-purchases";
    public static final String APP_PATH_ID = APP_PATH + "/{appId}";
    public static final String APP_PATH_ID_VALIDATE_MARKETPLACE_TXN_APP = APP_PATH + "/{appId}/txn/{hash}";
    public static final String APP_PATH_ID_VISIBILITY = APP_PATH + "/{appId}/toggleVisibility";
    public static final String APP_VERSION_PATH_ID = APP_PATH_ID + "/version/{appVersionId}";
    public static final String APP_VERSION_IMAGE_PATH_ID = APP_VERSION_PATH_ID + "/image";
    public static final String APP_VERSION_COMPOSE = APP_VERSION_PATH_ID+ "/compose";
    public static final String APP_YAML_UPLOAD_PATH_URL = APP_VERSION_PATH_ID + "/openapi";
    public static final String APP_EXE_UPLOAD_PATH = APP_VERSION_PATH_ID + "/executable";
    public static final String APP_EXE_UPLOAD_PATH_URL = APP_VERSION_PATH_ID + "/executable/{appVersionImageId}";
    public static final String APP_VALUES_YAML_UPLOAD_PATH_URL = APP_VERSION_PATH_ID + "/values";
    public static final String APP_VERSION_INFO = APP_VERSION_PATH_ID + "/images";
    public static final String APP_VERSION_IMAGE_PATH_URL = APP_VERSION_PATH_ID + "/images/{imageId}";
    public static final String APP_TSG_CONFIG = APP_VERSION_PATH_ID+"/tsg-config";
    public static final String APP_STAGG_TESTS = APP_VERSION_PATH_ID+"/staggFeature";

    //Notification
    public static final String NOTIFICATION_PATH = USERS_PATH + "/notifications";
    public static final String NOTIFICATION_ID = NOTIFICATION_PATH + "/{notificationId}";

    //Docker Registry
    public static final String REGISTRY_PATH = "${base-path}/registry";
    public static final String REGISTRY_CATALOG_PATH = "/_catalog";

    public static final String REGISTRY_IMAGE_PATH = "/{imageName}";

    public static final String REGISTRY_IMAGE_TAG_PATH = "/tags/{tag}";
    public static final String REGISTRY_TAGS_PATH = "/tags/list";

    //IDS Connector
    public static final String IDS_CONNECTOR_BASE_PATH = "${base-path}/ids/connector";

    public static final String IDS_CONNECTOR_BASE_PATH_RESOURCES = "${base-path}/ids/connector/resources";
    public static final String IDS_CONNECTOR_SELF_DESCRIPTION = IDS_CONNECTOR_BASE_PATH +"/selfdescription";

    public static final String IDS_METADATA_BROKER_PATH = "${base-path}/ids/broker/connectors/full";

    //TESTS
    public static final String TEST_ENDPOINT = "${base-path}/test";
}
