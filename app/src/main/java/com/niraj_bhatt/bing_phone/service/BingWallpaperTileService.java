package com.niraj_bhatt.bing_phone.service;

import android.os.Build;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import android.widget.Toast;

import androidx.annotation.RequiresApi;

import com.github.liaoheng.util.Callback5;

import com.niraj_bhatt.bing_phone.R;
import com.niraj_bhatt.bing_phone.model.BingWallpaperState;
import com.niraj_bhatt.bing_phone.model.Config;
import com.niraj_bhatt.bing_phone.util.BingWallpaperUtils;
import com.niraj_bhatt.bing_phone.util.Callback4;
import com.niraj_bhatt.bing_phone.util.SetWallpaperStateBroadcastReceiverHelper;
import com.niraj_bhatt.bing_phone.util.Settings;

/**
 * @author liaoheng
 * @version 2020-01-14 16:16
 */
@RequiresApi(api = Build.VERSION_CODES.N)
public class BingWallpaperTileService extends TileService {

    private SetWallpaperStateBroadcastReceiverHelper mReceiverHelper;

    @Override
    public void onCreate() {
        super.onCreate();
        mReceiverHelper = new SetWallpaperStateBroadcastReceiverHelper(
                new Callback4.EmptyCallback<BingWallpaperState>() {

                    @Override
                    public void onFinish(BingWallpaperState bingWallpaperState) {
                        updateState(Tile.STATE_INACTIVE);
                    }
                });
        mReceiverHelper.register(this);
    }

    @Override
    public void onDestroy() {
        mReceiverHelper.unregister(this);
        updateState(Tile.STATE_INACTIVE);
        super.onDestroy();
    }

    @Override
    public void onClick() {
        super.onClick();
        BingWallpaperUtils.setWallpaper(getApplicationContext(), null,
                new Config.Builder().setWallpaperMode(Settings.getAutoModeValue(this))
                        .setBackground(false)
                        .setShowNotification(true)
                        .build(), new Callback5.EmptyCallback() {
                    @Override
                    public void onAllow() {
                        updateState(Tile.STATE_ACTIVE);
                        if (Settings.getJobType(getApplicationContext()) == Settings.LIVE_WALLPAPER) {
                            return;
                        }
                        Toast.makeText(getApplicationContext(), getString(R.string.set_wallpaper_running),
                                Toast.LENGTH_SHORT)
                                .show();
                    }
                });
    }

    private void updateState(int stateInactive) {
        if (getQsTile() == null) {
            return;
        }
        getQsTile().setState(stateInactive);
        getQsTile().updateTile();
    }
}
