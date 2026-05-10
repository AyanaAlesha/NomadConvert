package com.example.nomadconvert

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class FavoriteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_favorite)

        val favoritesList = findViewById<ListView>(R.id.favoritesList)

        // Sample favorite conversions
        val favorites = arrayOf(
            "10 inches",
            "25 pounds",
            "30 celsius",
            "100 inches"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            favorites
        )

        favoritesList.adapter = adapter
    }
}