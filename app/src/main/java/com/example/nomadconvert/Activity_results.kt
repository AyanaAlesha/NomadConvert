package com.example.nomadconvert

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class Activity_results : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_results)

        val resultText = findViewById<TextView>(R.id.resultText)

        // Receive data from MainActivity
        val userInput = intent.getStringExtra("conversionInput")

        // Simple conversion logic
        val result = convertInput(userInput)

        resultText.text = result
    }

    // Function for conversions
    private fun convertInput(input: String?): String {

        if (input == null) {
            return "No input entered"
        }

        return when {

            input.contains("inches", ignoreCase = true) -> {

                val number =
                    input.substringBefore(" ").toDoubleOrNull()

                if (number != null) {
                    val centimeters = number * 2.54
                    "$number inches = $centimeters cm"
                } else {
                    "Invalid input"
                }
            }

            input.contains("pounds", ignoreCase = true) -> {

                val number =
                    input.substringBefore(" ").toDoubleOrNull()

                if (number != null) {
                    val kilograms = number * 0.453592
                    "$number pounds = $kilograms kg"
                } else {
                    "Invalid input"
                }
            }

            input.contains("celsius", ignoreCase = true) -> {

                val number =
                    input.substringBefore(" ").toDoubleOrNull()

                if (number != null) {
                    val fahrenheit = (number * 9/5) + 32
                    "$number Celsius = $fahrenheit Fahrenheit"
                } else {
                    "Invalid input"
                }
            }

            else -> {
                "Conversion not supported"
            }
        }
    }
}