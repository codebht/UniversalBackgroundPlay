package com.codebht.backgroundplay

import android.media.session.PlaybackState
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService

class BackgroundPlayTileService : TileService() {

    override fun onStartListening() {
        super.onStartListening()
        updateTileState()
    }

    override fun onClick() {
        super.onClick()

        val controller = MediaSessions.activeController(this)
        val state = controller?.playbackState?.state

        if (controller != null) {
            if (state == PlaybackState.STATE_PLAYING ||
                state == PlaybackState.STATE_BUFFERING
            ) {
                controller.transportControls.pause()
            } else {
                controller.transportControls.play()
            }
        }

        updateTileState()
    }

    private fun updateTileState() {
        val tile = qsTile ?: return
        val controller = MediaSessions.activeController(this)
        val state = controller?.playbackState?.state

        tile.label = "Background Play"
        tile.subtitle = controller?.metadata?.description?.title?.toString()
            ?: "No active media"

        tile.state = if (
            state == PlaybackState.STATE_PLAYING ||
            state == PlaybackState.STATE_BUFFERING
        ) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE

        tile.updateTile()
    }
}
