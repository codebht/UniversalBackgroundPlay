package com.codebht.backgroundplay

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import android.widget.LinearLayout

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 48, 32, 32)
        }

        val title = TextView(this).apply {
            text = "Universal Background Play"
            textSize = 24f
        }

        val description = TextView(this).apply {
            text = """
                Welcome!

                Universal media controller.

                Background playback features
                will be added in the next stage.
            """.trimIndent()
            textSize = 16f
        }

        layout.addView(title)
        layout.addView(description)
        setContentView(layout)
    }
}
