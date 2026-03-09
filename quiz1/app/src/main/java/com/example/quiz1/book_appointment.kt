package com.example.quiz1

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class book_appointment : AppCompatActivity() {

    var selectedDate = ""
    var selectedTime = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_appointment)

        val name = findViewById<EditText>(R.id.etName)
        val phone = findViewById<EditText>(R.id.etPhone)
        val email = findViewById<EditText>(R.id.etEmail)
        val spinner = findViewById<Spinner>(R.id.spinnerType)
        val terms = findViewById<CheckBox>(R.id.cbTerms)
        val genderGroup = findViewById<RadioGroup>(R.id.genderGroup)
        val btnDate = findViewById<Button>(R.id.btnDate)
        val btnTime = findViewById<Button>(R.id.btnTime)
        val btnConfirm = findViewById<Button>(R.id.btnConfirm)

        // Spinner options
        val types = arrayOf(
            "Doctor Consultation",
            "Dentist Appointment",
            "Eye Specialist",
            "Skin Specialist",
            "General Checkup"
        )
        spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, types)

        val calendar = Calendar.getInstance()

        btnDate.setOnClickListener {
            DatePickerDialog(this,
                { _, year, month, dayOfMonth ->
                    selectedDate = "$dayOfMonth/${month+1}/$year"
                    btnDate.text = selectedDate
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        btnTime.setOnClickListener {
            TimePickerDialog(this,
                { _, hourOfDay, minute ->
                    selectedTime = String.format("%02d:%02d", hourOfDay, minute)
                    btnTime.text = selectedTime
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                true
            ).show()
        }

        btnConfirm.setOnClickListener {

            // Validation
            if(name.text.toString().isEmpty()){
                name.error = "Enter Name"
                return@setOnClickListener
            }

            if(phone.text.toString().isEmpty()){
                phone.error = "Enter Phone"
                return@setOnClickListener
            }

            if(email.text.toString().isEmpty()){
                email.error = "Enter Email"
                return@setOnClickListener
            }

            if(genderGroup.checkedRadioButtonId == -1){
                Toast.makeText(this,"Select Gender",Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if(selectedDate.isEmpty()){
                Toast.makeText(this,"Select Date",Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if(selectedTime.isEmpty()){
                Toast.makeText(this,"Select Time",Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if(!terms.isChecked){
                Toast.makeText(this,"Accept Terms",Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val gender = findViewById<RadioButton>(genderGroup.checkedRadioButtonId)

            val intent = Intent(this, confirmation::class.java)
            intent.putExtra("name", name.text.toString())
            intent.putExtra("phone", phone.text.toString())
            intent.putExtra("email", email.text.toString())
            intent.putExtra("type", spinner.selectedItem.toString())
            intent.putExtra("date", selectedDate)
            intent.putExtra("time", selectedTime)
            intent.putExtra("gender", gender.text.toString())

            startActivity(intent)
        }
    }
}