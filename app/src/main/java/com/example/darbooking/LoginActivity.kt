package com.example.darbooking

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etUser = findViewById<EditText>(R.id.etUser)
        val cbRemember = findViewById<CheckBox>(R.id.cbRemember)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        prefs = getSharedPreferences("DarBookingPrefs", MODE_PRIVATE)

        etUser.setText(prefs.getString("USER", ""))
        cbRemember.isChecked = prefs.getBoolean("REMEMBER", false)

        btnLogin.setOnClickListener {
            val name = etUser.text.toString().trim()
            if (name.isEmpty()) {
                Toast.makeText(this, "Saisis ton nom d'utilisateur", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val editor = prefs.edit()
            editor.putString("CURRENT_USER", name)

            if (cbRemember.isChecked) {
                editor.putString("USER", name)
                editor.putBoolean("REMEMBER", true)
            } else {
                editor.remove("USER")
                editor.putBoolean("REMEMBER", false)
            }
            editor.apply()

            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}