
                
package com.codebht.backgroundplay

import android.app.Activity
import android.app.NotificationManager
import android.content.ComponentName
import android.content.Intent
import android.media.MediaMetadata
import android.media.session.PlaybackState
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var statusText: TextView
    private lateinit var titleText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 48, 32, 32)
        }

        layout.addView(TextView(this).apply {
            text = "Universal Background Play"
            textSize = 24f
        })

        statusText = TextView(this).apply {
            textSize = 16f
        }

        titleText = TextView(this).apply {
            textSize = 18f
        }

        layout.addView(statusText)
        layout.addView(titleText)

        fun addButton(label: String, action: () -> Unit) {
            layout.addView(Button(this).apply {
                text = label
                setOnClickListener { action() }
            })
        }

        addButton("Enable Notification Access") {
            startActivity(
                Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)
            )
        }

        addButton("Refresh YouTube") {
            refreshMedia()
        }

        addButton("Play") {
            MediaSessions.youtubeController(this)
                ?.transportControls?.play()
            refreshMedia()
        }

        addButton("Pause") {
            MediaSessions.youtubeController(this)
                ?.transportControls?.pause()
            refreshMedia()
        }

        addButton("Previous") {
            MediaSessions.youtubeController(this)
                ?.transportControls?.skipToPrevious()
            refreshMedia()
        }

        addButton("Next") {
            MediaSessions.youtubeController(this)
                ?.transportControls?.skipToNext()
            refreshMedia()
        }

        setContentView(layout)
    }

    override fun onResume() {
        super.onResume()
        refreshMedia()
    }

    private fun refreshMedia() {
        val component = ComponentName(
            this,
            MediaAccessService::class.java
        )

        val enabled = getSystemService(NotificationManager::class.java)
            ?.isNotificationListenerAccessGranted(component) == true

        statusText.text = if (enabled) {
            "Notification access: Enabled"
        } else {
            "Notification access: Not enabled"
        }

        val controller = MediaSessions.youtubeController(this)

        if (controller == null) {
            titleText.text = "No YouTube media session detected"
            return
        }

        val title = controller.metadata?.getString(
            MediaMetadata.METADATA_KEY_TITLE
        ) ?: "Unknown title"

        val artist = controller.metadata?.getString(
            MediaMetadata.METADATA_KEY_ARTIST
        ) ?: "Unknown artist"

        val state = controller.playbackState?.state

        val playback = when (state) {
            PlaybackState.STATE_PLAYING -> "Playing"
            PlaybackState.STATE_BUFFERING -> "Buffering"
            PlaybackState.STATE_PAUSED -> "Paused"
            else -> "Not playing"
        }

        titleText.text = """
            App: ${controller.packageName}
            Title: $title
            Artist: $artist
            Status: $playback
        """.trimIndent()
    }
}
