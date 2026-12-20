package com.niraj_bhatt.bing_phone.service;

import android.content.Context;

import com.github.liaoheng.util.L;

import com.niraj_bhatt.bing_phone.model.BingWallpaperState;
import com.niraj_bhatt.bing_phone.model.Config;
import com.niraj_bhatt.bing_phone.model.Wallpaper;
import com.niraj_bhatt.bing_phone.util.BingWallpaperUtils;
import com.niraj_bhatt.bing_phone.util.LogDebugFileUtils;
import com.niraj_bhatt.bing_phone.util.NotificationUtils;
import com.niraj_bhatt.bing_phone.util.SetWallpaperStateBroadcastReceiverHelper;
import com.niraj_bhatt.bing_phone.util.Settings;
import com.niraj_bhatt.bing_phone.widget.AppWidget_5x1;
import com.niraj_bhatt.bing_phone.widget.AppWidget_5x2;

/**
 * @author liaoheng
 * @version 2020-07-01 09:59
 */
public class SetWallpaperServiceHelper {
    private final String TAG;
    private final Context mContext;

    public SetWallpaperServiceHelper(Context context, String tag) {
        mContext = context;
        TAG = tag;
    }

    public void begin(Config config, boolean showNotification) {
        sendSetWallpaperBroadcast(BingWallpaperState.BEGIN);
        L.alog().i(TAG, "start set wallpaper : %s", config);
        new Thread(() -> {
            if (Settings.isEnableLogProvider(mContext)) {
                LogDebugFileUtils.get().i(TAG, "Start set wallpaper : %s", config);
            }
        }).start();
        if (!showNotification) {
            return;
        }
        if (!config.isShowNotification()) {
            return;
        }
        NotificationUtils.showStartNotification(mContext);
    }

    public void failure(Config config, Throwable throwable) {
        L.alog().e(TAG, throwable, "set wallpaper failure");
        new Thread(() -> {
            if (Settings.isEnableLogProvider(mContext)) {
                LogDebugFileUtils.get().e(TAG, throwable, "Set wallpaper failure");
            }
        }).start();
        sendSetWallpaperBroadcast(BingWallpaperState.FAIL);
        if (!config.isShowNotification()) {
            return;
        }
        NotificationUtils.clearStartNotification(mContext);
        NotificationUtils.showFailureNotification(mContext);
    }

    public void success(Config config, Wallpaper image) {
        L.alog().i(TAG, "set wallpaper success");
        new Thread(() -> {
            if (Settings.isEnableLogProvider(mContext)) {
                LogDebugFileUtils.get().i(TAG, "Set wallpaper success");
            }
            if (config.isBackground()) {
                if (!Settings.getLastWallpaperImageUrl(mContext).equals(image.getImageUrl())) {
                    BingWallpaperUtils.taskComplete(mContext, TAG);
                    showSuccessNotification(image, Settings.isAutomaticUpdateNotification(mContext));
                    Settings.setLastWallpaperImageUrl(mContext, image.getImageUrl());
                }
            } else {
                showSuccessNotification(image, config.isShowNotification());
            }
        }).start();
        AppWidget_5x2.start(mContext, image);
        AppWidget_5x1.start(mContext, image);
        sendSetWallpaperBroadcast(BingWallpaperState.SUCCESS);
    }

    private void showSuccessNotification(Wallpaper image, boolean isShow) {
        NotificationUtils.clearStartNotification(mContext);
        NotificationUtils.clearFailureNotification(mContext);
        if (isShow) {
            NotificationUtils.showSuccessNotification(mContext, image.getTitle());
        }
    }

    public void sendSetWallpaperBroadcast(BingWallpaperState state) {
        SetWallpaperStateBroadcastReceiverHelper.sendSetWallpaperBroadcast(mContext, state);
    }

}
