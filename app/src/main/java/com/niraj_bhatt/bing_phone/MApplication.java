package com.niraj_bhatt.bing_phone;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.startup.AppInitializer;
import androidx.work.Configuration;

import com.github.liaoheng.Common;
import com.github.liaoheng.util.L;
import com.github.liaoheng.util.LanguageContextWrapper;

import net.danlew.android.joda.JodaTimeInitializer;

import io.reactivex.rxjava3.plugins.RxJavaPlugins;
import com.niraj_bhatt.bing_phone.data.db.DBHelper;
import com.niraj_bhatt.bing_phone.util.CacheUtils;
import com.niraj_bhatt.bing_phone.util.Constants;
import com.niraj_bhatt.bing_phone.util.CrashReportHandle;
import com.niraj_bhatt.bing_phone.util.LogDebugFileUtils;
import com.niraj_bhatt.bing_phone.util.NetUtils;
import com.niraj_bhatt.bing_phone.util.NotificationUtils;
import com.niraj_bhatt.bing_phone.util.SettingTrayPreferences;
import com.niraj_bhatt.bing_phone.util.TasksUtils;
import com.niraj_bhatt.bing_phone.util.WorkerManager;

/**
 * @author liaoheng
 * @version 2016-09-19 11:34
 */
public class MApplication extends Application implements Configuration.Provider {

    @Override
    public void onCreate() {
        super.onCreate();
        LanguageContextWrapper.init(this);
        Common.init(this, Constants.PROJECT_NAME, BuildConfig.DEBUG);
        AppInitializer.getInstance(this).initializeComponent(JodaTimeInitializer.class);
        SettingTrayPreferences.init(getApplicationContext());
        LogDebugFileUtils.init(getApplicationContext());
        TasksUtils.init(getApplicationContext());
        new Thread(() -> {
            NetUtils.get().init(getApplicationContext());
            CacheUtils.init(getApplicationContext());
            DBHelper.toChangeDataStore(getApplicationContext());
            CrashReportHandle.init(getApplicationContext());
        }).start();
        RxJavaPlugins.setErrorHandler(throwable -> L.alog().w("RxJavaPlugins", throwable));
        Constants.Config.isPhone = getString(R.string.screen_type).equals("phone");

        NotificationUtils.createNotificationChannels(this);
    }

    @NonNull
    @Override
    public Configuration getWorkManagerConfiguration() {
        return WorkerManager.getConfig(BuildConfig.DEBUG);
    }
}
