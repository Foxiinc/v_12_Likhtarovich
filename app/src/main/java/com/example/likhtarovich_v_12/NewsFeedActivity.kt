package com.example.likhtarovich_v_12

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.button.MaterialButton

class NewsFeedActivity : AppCompatActivity() {

    private lateinit var databaseHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_news_feed)

        databaseHelper = DatabaseHelper(this)

        val username = intent.getStringExtra(getString(R.string.extra_username))
            ?: databaseHelper.getUserName()
            ?: getString(R.string.default_username)

        val textGreeting = findViewById<TextView>(R.id.textGreeting)
        val greeting = getString(R.string.greeting, username)
        val spannable = SpannableString(greeting)
        val nameStart = greeting.indexOf(username)
        if (nameStart >= 0) {
            spannable.setSpan(
                ForegroundColorSpan(ContextCompat.getColor(this, R.color.red_primary)),
                nameStart,
                nameStart + username.length,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }
        textGreeting.text = spannable

        findViewById<ImageButton>(R.id.btnSettings).setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        findViewById<MaterialButton>(R.id.btnExit).setOnClickListener {
            val intent = Intent(this, AuthActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            }
            startActivity(intent)
            finish()
        }

        findViewById<MaterialButton>(R.id.btnOnline).setOnClickListener {
            val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))
            startActivity(browserIntent)
        }

        findViewById<MaterialButton>(R.id.btnSnapshot).setOnClickListener {
            openMap()
        }
    }

    private fun openMap() {
        val address = getString(R.string.map_address)
        val mapIntentUri = Uri.parse("geo:55.753215,37.610141?q=${Uri.encode(address)}")
        val mapIntent = Intent(Intent.ACTION_VIEW, mapIntentUri)
        mapIntent.setPackage("com.google.android.apps.maps")
        startActivity(mapIntent)
    }
}
