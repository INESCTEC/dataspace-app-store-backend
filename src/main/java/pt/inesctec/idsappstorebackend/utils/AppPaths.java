package pt.inesctec.idsappstorebackend.utils;

public final class AppPaths {

    public static final String STORE_PATH = "${base-path}/store";
    public static final String APP_PATH = STORE_PATH + "/{appStoreId}/app";

    public static final String APP_PATH_ID = APP_PATH + "/{appId}";
}
