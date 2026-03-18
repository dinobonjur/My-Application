package com.example.myapplication // Ensure this matches your package name at the top of your other files

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // This line connects the activity to your profilescreen.xml layout
        setContentView(R.layout.activity_profile)

        // Find the back button from your XML
        val btnBack: ImageView = findViewById(R.id.btnBack)

        // Make the back button close this screen and return to the previous one
        btnBack.setOnClickListener {
            finish()
        }
    }
}