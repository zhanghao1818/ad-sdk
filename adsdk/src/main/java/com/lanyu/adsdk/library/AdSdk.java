package com.lanyu.adsdk.library;

import android.content.Context;

import java.util.HashMap;
import java.util.Map;

public class AdSdk {

    public static final String SDK_TAG = "AdSdk-Library";

    private static String sdkChannel;
    private static Map<String, String> sdkExtras = new HashMap<>();
    private static Context applicationContext;
    public static final String SDK_VERSION = "1.0.0";
    public static final String SDK_SERVER_URL = "https://rdapi.hzjianyue.cn/cpc/article";

    @SafeVarargs
    public static void init(Context context, String channel, Map<String, String>... extras) {
        applicationContext = context.getApplicationContext();
        sdkChannel = channel;
        if (extras != null && extras.length > 0) {
            sdkExtras.putAll(extras[0]);
        }
    }

    public static Context getApplicationContext() {
        return applicationContext;
    }

    public static String getSdkChannel() {
        return sdkChannel;
    }

    public static Map<String, String> getSdkExtras() {
        if (sdkExtras == null) {
            sdkExtras = new HashMap<>();
        }
        return sdkExtras;
    }
}
