package com.simats.ewaste

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.google.android.material.appbar.MaterialToolbar
import org.json.JSONObject

class ForgotPasswordActivity : AppCompatActivity() {

    private lateinit var emailInput: EditText
    private lateinit var sendResetButton: Button
    private lateinit var backToLoginText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        toolbar.setNavigationOnClickListener { finish() }

        emailInput = findViewById(R.id.email_input)
        sendResetButton = findViewById(R.id.send_reset_button)
        backToLoginText = findViewById(R.id.back_to_login_text)

        sendResetButton.setOnClickListener {
            val email = emailInput.text.toString()

            if (email.isEmpty()) {
                Toast.makeText(this, "Please enter your email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val url = "https://321zsr5b-80.inc1.devtunnels.ms/ewaste/forgot_password.php"

            val jsonObject = JSONObject()
            jsonObject.put("email", email)

            val request = JsonObjectRequest(Request.Method.POST, url, jsonObject,
                {
                    val message = it.getString("message")
                    Toast.makeText(this, message, Toast.LENGTH_LONG).show()
                    finish()
                },
                {
                    Toast.makeText(this, it.message, Toast.LENGTH_SHORT).show()
                })

            Volley.newRequestQueue(this).add(request)
        }

        backToLoginText.setOnClickListener {
            finish()
        }
    }
}
