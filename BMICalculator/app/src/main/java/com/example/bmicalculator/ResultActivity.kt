package com.example.bmicalculator

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result)

        val root = findViewById<ConstraintLayout>(R.id.main_result)
        ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvStatus = findViewById<TextView>(R.id.tvStatus)
        val tvScore = findViewById<TextView>(R.id.tvBMIScore)
        val tvDetails = findViewById<TextView>(R.id.tvDetails)
        val btnBack = findViewById<Button>(R.id.btnBack)

        val name = intent.getStringExtra("NAME") ?: ""
        val age = intent.getStringExtra("AGE") ?: ""
        val h = intent.getStringExtra("HEIGHT")?.toDoubleOrNull() ?: 0.0
        val w = intent.getStringExtra("WEIGHT")?.toDoubleOrNull() ?: 0.0

        val bmi = if (h > 0) w / ((h / 100) * (h / 100)) else 0.0

        // Determine Status and dynamic color
        val (status, color, bg) = when {
            bmi < 18.5 -> Triple("UNDERWEIGHT", Color.parseColor("#2196F3"), "#E3F2FD")
            bmi <= 24.9 -> Triple("NORMAL", Color.parseColor("#4CAF50"), "#E8F5E9")
            else -> Triple("OVERWEIGHT", Color.parseColor("#F44336"), "#FFEBEE")
        }

        // Apply visual updates
        tvStatus.text = status
        tvStatus.setTextColor(color)
        tvScore.text = "%.1f".format(bmi)
        tvDetails.text = "Hello $name ($age yrs),\nyour BMI indicates you are in the $status category."
        root.setBackgroundColor(Color.parseColor(bg))

        btnBack.setOnClickListener { finish() }
    }
}