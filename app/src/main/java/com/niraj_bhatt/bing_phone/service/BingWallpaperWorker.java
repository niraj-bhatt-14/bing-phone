package com.niraj_bhatt.bing_phone.service;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import com.github.liaoheng.util.L;

import java.util.Map;

import com.niraj_bhatt.bing_phone.model.Config;
import com.niraj_bhatt.bing_phone.model.Wallpaper;
import com.niraj_bhatt.bing_phone.util.BingWallpaperUtils;
import com.niraj_bhatt.bing_phone.util.LogDebugFileUtils;
import com.niraj_bhatt.bing_phone.util.Settings;

/**
 * @author liaoheng
 * @version 2019-03-18 10:42
 */
public class BingWallpaperWorker extends Worker {
    private final String TAG = BingWallpaperWorker.class.getSimpleName();
    private final SetWallpaperDelegate mSetWallpaperDelegate;

    public BingWallpaperWorker(@NonNull Context appContext,
            @NonNull WorkerParameters workerParams) {
        super(appContext, workerParams);
        mSetWallpaperDelegate = new SetWallpaperDelegate(appContext, TAG);
    }

    @NonNull
    @Override
    public ListenableWorker.Result doWork() {
        L.alog().d(TAG, "action worker id : %s", getId());
        if (Settings.isEnableLogProvider(getApplicationContext())) {
            LogDebugFileUtils.get()
                    .i(TAG, "action worker id : %s", getId());
        }
        Map<String, Object> map = getInputData().getKeyValueMap();
        Config config = Config.to(map);
        if (config == null) {
            config = BingWallpaperUtils.checkRunningToConfig(getApplicationContext(), TAG);
            if (config == null) {
                return Result.success();
            }
        }
        mSetWallpaperDelegate.setWallpaper(Wallpaper.to(map), config, true);
        return Result.success();
    }
}
