package com.example.kotlindemoapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editTextTemp = findViewById<EditText>(R.id.editTextTemp)
        val buttonConvert = findViewById<Button>(R.id.buttonConvert)
        val textViewResult = findViewById<TextView>(R.id.textViewResult)

        buttonConvert.setOnClickListener {

            val input = editTextTemp.text.toString()

            if (input.isNotEmpty()) {
                val celsius = input.toDouble()
                val fahrenheit = (celsius * 9/5) + 32
                textViewResult.text = "Fahrenheit: $fahrenheit °F"
            } else {
                textViewResult.text = "Please enter a value"
            }
        }
    }
}