package pt.inesctec.idsappstorebackend.utils;

public final class AppStorePaths {


    //Users
    public static final String USERS_PATH = "${base-path}/users";
    public static final String USERS_VERIFICATION_PATH = "${base-path}/users/verification";
    public static final String USERS_FORGOT_PASSWORD_PATH = "${base-path}/users/forgot-password";
    public static final String USERS_RESET_PASSWORD_PATH = "${base-path}/users/reset-password";
    public static final String USERS_CHANGE_PASSWORD_PATH = "${base-path}/users/change-password";
    public static final String USERS_PATH_ID = USERS_PATH + "/{userId}";
    public static final String USERS_SIGNUP_PATH = USERS_PATH + "/signup";
    public static final String USERS_LOGIN_PATH = USERS_PATH + "/login";

    //Store
    public static final String STORE_PATH = "${base-path}/store";

    //App
    public static final String APP_PATH = STORE_PATH + "/{appStoreId}/app";

    public static final String APP_PATH_ID = APP_PATH + "/{appId}";

    //Notification

    public static final String NOTIFICATION_PATH = USERS_PATH + "/notifications";

    public static final String NOTIFICATION_ID = NOTIFICATION_PATH + "{notificationId}";
}
