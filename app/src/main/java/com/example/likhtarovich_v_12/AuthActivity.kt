package com.example.likhtarovich_v_12

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class AuthActivity : AppCompatActivity() {

    private lateinit var databaseHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_auth)

        databaseHelper = DatabaseHelper(this)

        val editUsername = findViewById<TextInputEditText>(R.id.editUsername)
        val editPassword = findViewById<TextInputEditText>(R.id.editPassword)
        val btnAuthorize = findViewById<MaterialButton>(R.id.btnAuthorize)
        val textRegister = findViewById<TextView>(R.id.textRegister)

        textRegister.setOnClickListener {
            Toast.makeText(this, R.string.register, Toast.LENGTH_SHORT).show()
        }

        btnAuthorize.setOnClickListener {
            val username = editUsername.text?.toString()?.trim().orEmpty()
            val password = editPassword.text?.toString()?.trim().orEmpty()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, R.string.error_empty_fields, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            databaseHelper.saveUser(username)

            val intent = Intent(this, NewsFeedActivity::class.java).apply {
                putExtra(getString(R.string.extra_username), username)
            }
            startActivity(intent)
        }
    }
}
