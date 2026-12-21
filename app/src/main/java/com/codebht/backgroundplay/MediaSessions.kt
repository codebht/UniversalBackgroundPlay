package com.codebht.backgroundplay

import android.content.ComponentName
import android.content.Context
import android.media.session.MediaController
import android.media.session.MediaSessionManager
import android.media.session.PlaybackState

object MediaSessions {

    private const val YOUTUBE_PACKAGE = "com.google.android.youtube"

    fun youtubeControllers(context: Context): List<MediaController> {
        return try {
            val manager = context.getSystemService(
                Context.MEDIA_SESSION_SERVICE
            ) as MediaSessionManager

            manager.getActiveSessions(
                ComponentName(context, MediaAccessService::class.java)
            ).filter {
                it.packageName == YOUTUBE_PACKAGE
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun youtubeController(context: Context): MediaController? {
        val controllers = youtubeControllers(context)

        return controllers.firstOrNull {
            it.playbackState?.state == PlaybackState.STATE_PLAYING
        } ?: controllers.firstOrNull()
    }
}
