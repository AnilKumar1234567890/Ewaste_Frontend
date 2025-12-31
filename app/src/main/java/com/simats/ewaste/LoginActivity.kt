package com.simats.ewaste

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject

class LoginActivity : AppCompatActivity() {

    private lateinit var emailInput: EditText
    private lateinit var passwordInput: EditText
    private lateinit var loginButton: Button
    private lateinit var signupText: TextView
    private lateinit var forgotPasswordText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        emailInput = findViewById(R.id.email_input)
        passwordInput = findViewById(R.id.password_input)
        loginButton = findViewById(R.id.login_button)
        signupText = findViewById(R.id.signup_text)
        forgotPasswordText = findViewById(R.id.forgot_password)

        loginButton.setOnClickListener {
            val email = emailInput.text.toString()
            val password = passwordInput.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val url = "https://321zsr5b-80.inc1.devtunnels.ms/ewaste/login.php"

            val jsonObject = JSONObject()
            jsonObject.put("email", email)
            jsonObject.put("password", password)

            val request = JsonObjectRequest(Request.Method.POST, url, jsonObject,
                {
                    val status = it.getString("status")
                    val message = it.getString("message")
                    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()

                    if (status == "success") {
                        val name = it.getString("name")
                        val intent = Intent(this, HomeActivity::class.java)
                        intent.putExtra("name", name)
                        startActivity(intent)
                        finish()
                    }
                },
                {
                    Toast.makeText(this, it.message, Toast.LENGTH_SHORT).show()
                }
            )

            Volley.newRequestQueue(this).add(request)
        }

        val signupString = "Don't have an account? Sign Up"
        val spannableSignup = SpannableString(signupString)
        spannableSignup.setSpan(
            ForegroundColorSpan(Color.parseColor("#00C853")),
            signupString.indexOf("Sign Up"),
            signupString.length,
            0
        )
        signupText.text = spannableSignup

        signupText.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

        forgotPasswordText.setOnClickListener {
            val intent = Intent(this, ForgotPasswordActivity::class.java)
            startActivity(intent)
        }
    }
}