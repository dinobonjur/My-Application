package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton // Import MaterialButton

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // Find the Register button
        val btnSignUp = findViewById<MaterialButton>(R.id.btnRegister)

        // Find the "Back to Login" text
        val tvBackToLogin = findViewById<TextView>(R.id.tvBackToLogin)

        // When user clicks Register, go to MainActivity
        btnSignUp.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Logic for clicking "Already have an account? Login"
        tvBackToLogin.setOnClickListener {
            // This would usually take them back to LoginActivity
            // For now, let's just finish this activity
            finish()
        }
    }
}