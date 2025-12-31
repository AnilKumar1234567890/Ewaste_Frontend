package com.simats.ewaste

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var adminLoginButton: Button
    private lateinit var userLoginButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        Log.d("MainActivity", "onCreate called")
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        adminLoginButton = findViewById(R.id.admin_login)
        userLoginButton = findViewById(R.id.user_login)

        adminLoginButton.setOnClickListener {
            Log.d("MainActivity", "Admin login button clicked")
            Toast.makeText(this, "Admin login coming soon!", Toast.LENGTH_SHORT).show()
        }

        userLoginButton.setOnClickListener {
            Log.d("MainActivity", "User login button clicked")
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
    }
}
