package com.example.likhtarovich_v_12

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.CheckBox
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.button.MaterialButton

class SettingsActivity : AppCompatActivity() {

    private lateinit var databaseHelper: DatabaseHelper
    private lateinit var checkShowExpiry: CheckBox
    private lateinit var checkShowPromotions: CheckBox
    private lateinit var checkNotifyReady: CheckBox

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        databaseHelper = DatabaseHelper(this)

        checkShowExpiry = findViewById(R.id.checkShowExpiry)
        checkShowPromotions = findViewById(R.id.checkShowPromotions)
        checkNotifyReady = findViewById(R.id.checkNotifyReady)

        loadSettings()

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            saveSettings()
            finish()
        }

        findViewById<ImageButton>(R.id.btnLogout).setOnClickListener {
            saveSettings()
            val intent = Intent(this, AuthActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            }
            startActivity(intent)
            finish()
        }

        findViewById<MaterialButton>(R.id.btnResetSettings).setOnClickListener {
            databaseHelper.resetSettings()
            loadSettings()
            Toast.makeText(this, R.string.settings_reset_toast, Toast.LENGTH_SHORT).show()
        }

        showLocationToast()
    }

    override fun onPause() {
        super.onPause()
        saveSettings()
    }

    private fun loadSettings() {
        val settings = databaseHelper.getSettings()
        checkShowExpiry.isChecked = settings.showExpiry
        checkShowPromotions.isChecked = settings.showPromotions
        checkNotifyReady.isChecked = settings.notifyReady
    }

    private fun saveSettings() {
        databaseHelper.saveSettings(
            showExpiry = checkShowExpiry.isChecked,
            showPromotions = checkShowPromotions.isChecked,
            notifyReady = checkNotifyReady.isChecked
        )
    }

    private fun showLocationToast() {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(32, 16, 32, 16)
            background = ContextCompat.getDrawable(this@SettingsActivity, R.drawable.bg_toast)
        }

        val logo = ImageView(this).apply {
            setImageResource(R.drawable.ic_app_logo)
            layoutParams = LinearLayout.LayoutParams(48, 48).apply {
                marginEnd = 16
            }
        }

        val text = TextView(this).apply {
            setText(R.string.location_disabled_toast)
            setTextColor(ContextCompat.getColor(this@SettingsActivity, R.color.white))
            textSize = 14f
        }

        layout.addView(logo)
        layout.addView(text)

        val toast = Toast(this)
        toast.duration = Toast.LENGTH_LONG
        toast.view = layout
        toast.setGravity(Gravity.BOTTOM or Gravity.CENTER_HORIZONTAL, 0, 100)
        toast.show()
    }
}
