package com.kessi.photopipcollagemaker;

import android.app.Application;
import android.os.Build;
import android.os.StrictMode;

import com.onesignal.OneSignal;


public class MyApplication extends Application {

    private static final String ONESIGNAL_APP_ID = "64b25434-c793-4922-b7f4-a66efef26ba7";

    @Override
    public void onCreate() {
        super.onCreate();

        // OneSignal Initialization
        OneSignal.setLogLevel(OneSignal.LOG_LEVEL.VERBOSE, OneSignal.LOG_LEVEL.NONE);
        OneSignal.initWithContext(this);
        OneSignal.setAppId(ONESIGNAL_APP_ID);


        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            StrictMode.VmPolicy.Builder builder = new StrictMode.VmPolicy.Builder();
            builder.detectFileUriExposure();
            StrictMode.setVmPolicy(builder.build());
        }

    }

}
