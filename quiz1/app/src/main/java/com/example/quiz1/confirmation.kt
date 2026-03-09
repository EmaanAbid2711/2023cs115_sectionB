package com.example.quiz1

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class confirmation : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmation)

        val text = findViewById<TextView>(R.id.result)

        val name = intent.getStringExtra("name")
        val phone = intent.getStringExtra("phone")
        val email = intent.getStringExtra("email")
        val type = intent.getStringExtra("type")
        val date = intent.getStringExtra("date")
        val time = intent.getStringExtra("time")
        val gender = intent.getStringExtra("gender")

        text.text = """
Name: $name
Phone: $phone
Email: $email
Appointment Type: $type
Date: $date
Time: $time
Gender: $gender
        """.trimIndent()
    }
}