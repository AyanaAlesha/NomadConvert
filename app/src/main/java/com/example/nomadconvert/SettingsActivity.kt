package com.example.nomadconvert

import android.os.Bundle
import android.widget.Switch
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_settings)

        val offlineSwitch =
            findViewById<Switch>(R.id.offlineModeSwitch)

        val cacheSwitch =
            findViewById<Switch>(R.id.cacheUpdateSwitch)

        offlineSwitch.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {
                Toast.makeText(
                    this,
                    "Offline Mode Enabled",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(
                    this,
                    "Offline Mode Disabled",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        cacheSwitch.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {
                Toast.makeText(
                    this,
                    "Auto Update Enabled",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(
                    this,
                    "Auto Update Disabled",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}