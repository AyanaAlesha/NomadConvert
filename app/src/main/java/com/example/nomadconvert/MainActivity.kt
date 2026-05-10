package com.example.nomadconvert


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

// Ayana Aiken
// Project - Nomad Conversion
// 5/9/2026

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // UI Elements
        val inputBar = findViewById<EditText>(R.id.inputBar)
        val favoritesBtn = findViewById<Button>(R.id.favoritesBtn)
        val settingsBtn = findViewById<Button>(R.id.settingsBtn)

        // Open Results Screen when user presses Enter
        inputBar.setOnEditorActionListener { _, _, _ ->

            val userInput = inputBar.text.toString()

            if (userInput.isEmpty()) {
                Toast.makeText(this, "Enter a conversion", Toast.LENGTH_SHORT).show()
            } else {

                val intent = Intent(this, Activity_results::class.java)

                // Send user input to ResultsActivity
                intent.putExtra("conversionInput", userInput)

                startActivity(intent)
            }

            true
        }

        // Favorites Button
        favoritesBtn.setOnClickListener {

            val intent = Intent(this, FavoriteActivity::class.java)
            startActivity(intent)
        }

        // Settings Button
        settingsBtn.setOnClickListener {

            val intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
        }
    }
}