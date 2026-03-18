package com.example.myapplication

import android.graphics.Color
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Initialize Discover Button
        val btnDiscover = findViewById<TextView>(R.id.btnDiscover)

        // 2. Initialize Tabs
        val tabActive = findViewById<TextView>(R.id.tabActive)
        val tabWithFriends = findViewById<TextView>(R.id.tabWithFriends)
        val tabByClubs = findViewById<TextView>(R.id.tabByClubs)

        // 3. Discover Button Click
        btnDiscover.setOnClickListener {
            Toast.makeText(this, "Searching for nearby games...", Toast.LENGTH_SHORT).show()
        }

        // 4. Tab Switching Logic
        val tabs = listOf(tabActive, tabWithFriends, tabByClubs)

        tabs.forEach { selectedTab ->
            selectedTab.setOnClickListener {
                // Reset all tabs to gray
                tabs.forEach {
                    it.setTextColor(Color.parseColor("#888888"))
                }
                // Set selected tab to White
                selectedTab.setTextColor(Color.WHITE)

                Toast.makeText(this, "Showing: ${selectedTab.text}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}