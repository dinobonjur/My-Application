package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etUsername     = findViewById<EditText>(R.id.etUsername)
        val etPassword     = findViewById<EditText>(R.id.etPassword)
        val btnLogin       = findViewById<MaterialButton>(R.id.btnLogin)
        val tvCreateAcct   = findViewById<TextView>(R.id.tvCreateAccount)
        val tvForgotPass   = findViewById<TextView>(R.id.tvForgotPassword)

        // LOGIN button
        btnLogin.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            when {
                username.isEmpty() -> {
                    etUsername.error = "Username is required"
                    etUsername.requestFocus()
                }
                password.isEmpty() -> {
                    etPassword.error = "Password is required"
                    etPassword.requestFocus()
                }
                password.length < 6 -> {
                    etPassword.error = "Password must be at least 6 characters"
                    etPassword.requestFocus()
                }
                else -> {
                    // TODO: Replace with real auth (Firebase, API, etc.)
                    Toast.makeText(this, "Logging in as $username...", Toast.LENGTH_SHORT).show()

                    // Navigate to MainActivity after login
                    val intent = Intent(this, MainActivity::class.java)
                    intent.putExtra("username", username)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                }
            }
        }

        // CREATE ACCOUNT link
        tvCreateAcct.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        // FORGOT PASSWORD link
        tvForgotPass.setOnClickListener {
            Toast.makeText(this, "Forgot password coming soon", Toast.LENGTH_SHORT).show()
            // TODO: Navigate to ForgotPasswordActivity
        }
    }
}