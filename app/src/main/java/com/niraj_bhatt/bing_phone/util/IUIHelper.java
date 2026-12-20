package com.niraj_bhatt.bing_phone.util;

import android.content.Context;

import androidx.annotation.NonNull;

import java.io.File;
import java.io.IOException;

import com.niraj_bhatt.bing_phone.model.Config;

/**
 * @author liaoheng
 * @version 2018-12-24 11:11
 */
public interface IUIHelper {
    void setWallpaper(Context context, @NonNull Config config, File wallpaper, @NonNull String url)
            throws IOException;

    void register(Context context, BottomViewListener listener);

    void unregister(Context context);
}
