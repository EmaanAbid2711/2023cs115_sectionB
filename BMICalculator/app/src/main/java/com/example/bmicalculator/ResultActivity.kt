package com.example.bmicalculator

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result)

        // Note: Changed ID to main_result to match the XML
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_result)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvResult = findViewById<TextView>(R.id.tvResult)
        val btnBack = findViewById<Button>(R.id.btnBack)

        // 1. Get data from Intent
        val name = intent.getStringExtra("NAME") ?: "N/A"
        val age = intent.getStringExtra("AGE") ?: "N/A"
        val heightStr = intent.getStringExtra("HEIGHT") ?: "0"
        val weightStr = intent.getStringExtra("WEIGHT") ?: "0"

        // 2. Convert to numbers for math
        val heightCm = heightStr.toDoubleOrNull() ?: 0.0
        val weightKg = weightStr.toDoubleOrNull() ?: 0.0

        // 3. BMI Calculation Logic
        val heightM = heightCm / 100
        val bmi = if (heightM > 0) weightKg / (heightM * heightM) else 0.0

        // 4. Determine Category and Color based on your instructions
        val (category, color) = when {
            bmi < 18.5 -> "Underweight" to Color.BLUE
            bmi <= 24.9 -> "Normal" to Color.GREEN
            else -> "Overweight" to Color.RED
        }

        // 5. Build and set the display text
        val resultText = "Name: $name\nAge: $age\nBMI: ${"%.2f".format(bmi)}\nResult: $category"
        tvResult.text = resultText
        tvResult.setTextColor(color)

        // 6. Back button logic
        btnBack.setOnClickListener { finish() }
    }
}