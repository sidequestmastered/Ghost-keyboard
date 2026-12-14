package com.ghostboard.ime

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.inputmethod.InputMethodManager
import android.content.Context
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 32, 24, 24)
        }
        val title = TextView(this).apply {
            text = "GhostBoard"
            textSize = 26f
        }
        val info = TextView(this).apply {
            text = "\nInvisible QWERTY input method\n\n1. Enable GhostBoard in Android keyboard settings.\n2. Select GhostBoard as your current keyboard.\n3. Open Minecraft and tap a text field.\n\nThe keyboard area is transparent but still receives touch input."
            textSize = 16f
        }
        val enable = Button(this).apply {
            text = "Open keyboard settings"
            setOnClickListener { startActivity(Intent(Settings.ACTION_INPUT_METHOD_SETTINGS)) }
        }
        val choose = Button(this).apply {
            text = "Choose current keyboard"
            setOnClickListener {
                val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                imm.showInputMethodPicker()
            }
        }
        layout.addView(title)
        layout.addView(info)
        layout.addView(enable)
        layout.addView(choose)
        setContentView(layout)
    }
}
