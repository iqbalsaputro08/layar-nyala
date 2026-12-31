package com.iqbal.layarnyala;

import android.content.Intent;
import android.os.Build;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;

public class KeepScreenOnTileService extends TileService {

    @Override
    public void onStartListening() {
        super.onStartListening();
        updateTileState();
    }

    @Override
    public void onClick() {
        super.onClick();
        if (KeepScreenOnService.isRunning) {
            Intent stopIntent = new Intent(this, KeepScreenOnService.class);
            stopIntent.setAction(KeepScreenOnService.ACTION_STOP);
            startService(stopIntent);
            updateTileState(false);
        } else {
            Intent startIntent = new Intent(this, KeepScreenOnService.class);
            startIntent.setAction(KeepScreenOnService.ACTION_START);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                startForegroundService(startIntent);
            } else {
                startService(startIntent);
            }
            updateTileState(true);
        }
    }

    private void updateTileState() {
        updateTileState(KeepScreenOnService.isRunning);
    }

    private void updateTileState(boolean active) {
        Tile tile = getQsTile();
        if (tile == null) return;

        tile.setState(active ? Tile.STATE_ACTIVE : Tile.STATE_INACTIVE);
        tile.setLabel("Layar Nyala");
        tile.updateTile();
    }
}
