package com.niraj_bhatt.bing_phone.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import com.github.liaoheng.util.L;

import com.niraj_bhatt.bing_phone.util.BingWallpaperJobManager;
import com.niraj_bhatt.bing_phone.util.BingWallpaperUtils;
import com.niraj_bhatt.bing_phone.util.LogDebugFileUtils;
import com.niraj_bhatt.bing_phone.util.Settings;
import com.niraj_bhatt.bing_phone.widget.AppWidget_5x1;
import com.niraj_bhatt.bing_phone.widget.AppWidget_5x2;

/**
 * 接收定时闹钟与开机自启事件
 *
 * @author liaoheng
 * @version 2016-09-19 15:49
 */
public class AutoSetWallpaperBroadcastReceiver extends BroadcastReceiver {

    public static final String ACTION = "com.niraj_bhatt.bing_phone.ALARM_TASK_SCHEDULE";
    private final String TAG = AutoSetWallpaperBroadcastReceiver.class.getSimpleName();

    @Override
    public void onReceive(Context context, Intent intent) {
        if (Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) {
            new Thread(() -> {
                AppWidget_5x1.start(context, null);
                AppWidget_5x2.start(context, null);

                if (Settings.getJobType(context) == Settings.TIMER) {
                    BingWallpaperJobManager.enableTimer(context);
                }
            }).start();
            return;
        }
        if (ACTION.equals(intent.getAction())) {
            new Thread(() -> {
                L.alog().d(TAG, "timer : %s", intent.getAction());
                if (Settings.isEnableLog(context)) {
                    LogDebugFileUtils.get()
                            .i(TAG, "timer : %s", intent.getAction());
                }
                BingWallpaperUtils.checkStartSetWallpaper(context, TAG);
            }).start();
        }
    }
}
