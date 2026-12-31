package com.iqbal.layarnyala;

import android.content.Context;
import android.os.PowerManager;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;

public class KeepScreenOnTileService extends TileService {

    private PowerManager.WakeLock wakeLock;
    private boolean isKeepingOn = false;

    @Override
    public void onStartListening() {
        super.onStartListening();
        updateTileState();
    }

    @Override
    public void onClick() {
        super.onClick();
        if (isKeepingOn) {
            releaseWakeLock();
        } else {
            acquireWakeLock();
        }
        updateTileState();
    }

    private void acquireWakeLock() {
        PowerManager powerManager = (PowerManager) getSystemService(Context.POWER_SERVICE);
        if (powerManager != null) {
            if (wakeLock == null) {
                wakeLock = powerManager.newWakeLock(
                        PowerManager.SCREEN_BRIGHT_WAKE_LOCK | PowerManager.ON_AFTER_RELEASE,
                        "LayarNyala::KeepScreenOnTag"
                );
            }
            if (!wakeLock.isHeld()) {
                wakeLock.acquire();
            }
            isKeepingOn = true;
        }
    }

    private void releaseWakeLock() {
        if (wakeLock != null && wakeLock.isHeld()) {
            wakeLock.release();
        }
        isKeepingOn = false;
    }

    private void updateTileState() {
        Tile tile = getQsTile();
        if (tile == null) return;

        if (isKeepingOn) {
            tile.setState(Tile.STATE_ACTIVE);
            tile.setLabel("Layar Nyala");
        } else {
            tile.setState(Tile.STATE_INACTIVE);
            tile.setLabel("Layar Nyala");
        }
        tile.updateTile();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        releaseWakeLock();
    }
}
