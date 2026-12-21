package com.codebht.backgroundplay

import android.content.ComponentName
import android.content.Context
import android.media.session.MediaController
import android.media.session.MediaSessionManager
import android.media.session.PlaybackState

object MediaSessions {
    fun activeControllers(context: Context): List<MediaController> {
        return try {
            val manager = context.getSystemService(
                Context.MEDIA_SESSION_SERVICE
            ) as MediaSessionManager

            manager.getActiveSessions(
                ComponentName(context, MediaAccessService::class.java)
            )
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun activeController(context: Context): MediaController? {
        val controllers = activeControllers(context)
        return controllers.firstOrNull {
            val state = it.playbackState?.state
            state == PlaybackState.STATE_PLAYING ||
                state == PlaybackState.STATE_BUFFERING
        } ?: controllers.firstOrNull()
    }
}
