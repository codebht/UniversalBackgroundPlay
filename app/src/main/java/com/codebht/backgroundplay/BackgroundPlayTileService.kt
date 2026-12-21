package com.codebht.backgroundplay

import android.media.MediaMetadata
import android.media.session.MediaController
import android.media.session.PlaybackState
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService

class BackgroundPlayTileService : TileService() {

    private var currentController: MediaController? = null

    private val callback = object : MediaController.Callback() {

        override fun onPlaybackStateChanged(state: PlaybackState?) {
            updateTileState()
        }

        override fun onMetadataChanged(metadata: MediaMetadata?) {
            updateTileState()
        }

        override fun onSessionDestroyed() {
            updateTileState()
        }
    }

    override fun onStartListening() {
        super.onStartListening()
        updateTileState()
    }

    override fun onStopListening() {
        currentController?.unregisterCallback(callback)
        currentController = null
        super.onStopListening()
    }

    override fun onClick() {
        super.onClick()

        val controller = MediaSessions.youtubeController(this)

        if (controller != null) {
            val state = controller.playbackState?.state

            try {
                if (state == PlaybackState.STATE_PLAYING ||
                    state == PlaybackState.STATE_BUFFERING
                ) {
                    controller.transportControls.pause()
                } else {
                    controller.transportControls.play()
                }
            } catch (_: Exception) {
            }
        }

        updateTileState()
    }

    private fun updateTileState() {
        val tile = qsTile ?: return
        val controller = MediaSessions.youtubeController(this)

        if (currentController !== controller) {
            currentController?.unregisterCallback(callback)
            currentController = controller
            currentController?.registerCallback(callback)
        }

        val state = controller?.playbackState?.state

        val playing = state == PlaybackState.STATE_PLAYING

        val title = controller?.metadata?.getString(
            MediaMetadata.METADATA_KEY_TITLE
        )

        tile.label = "YouTube Background Play"

        tile.subtitle = when {
            controller == null -> "No YouTube session"
            playing -> title ?: "YouTube playing"
            state == PlaybackState.STATE_PAUSED -> "YouTube paused"
            state == PlaybackState.STATE_BUFFERING -> "Buffering"
            else -> "YouTube session detected"
        }

        tile.state = if (playing) {
            Tile.STATE_ACTIVE
        } else {
            Tile.STATE_INACTIVE
        }

        tile.updateTile()
    }
}
