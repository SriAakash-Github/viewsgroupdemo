package com.example.viewsss

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ImageButton
import android.widget.RadioButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        
        // Set up window insets for edge-to-edge display
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Initialize UI components
        setupUIComponents()
    }

    private fun setupUIComponents() {
        // EditText functionality
        val editText = findViewById<EditText>(R.id.editText)
        editText.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) {
                Toast.makeText(this, "Text entered: ${editText.text}", Toast.LENGTH_SHORT).show()
            }
        }

        // CheckBox functionality
        val checkbox1 = findViewById<CheckBox>(R.id.checkbox1)
        val checkbox2 = findViewById<CheckBox>(R.id.checkbox2)
        
        checkbox1.setOnCheckedChangeListener { _, isChecked ->
            Toast.makeText(this, "Option1: ${if (isChecked) "Checked" else "Unchecked"}", Toast.LENGTH_SHORT).show()
        }
        
        checkbox2.setOnCheckedChangeListener { _, isChecked ->
            Toast.makeText(this, "Option2: ${if (isChecked) "Checked" else "Unchecked"}", Toast.LENGTH_SHORT).show()
        }

        // RadioButton functionality
        val radio1 = findViewById<RadioButton>(R.id.radio1)
        val radio2 = findViewById<RadioButton>(R.id.radio2)
        
        radio1.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                Toast.makeText(this, "Radio Option1 selected", Toast.LENGTH_SHORT).show()
            }
        }
        
        radio2.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                Toast.makeText(this, "Radio Option2 selected", Toast.LENGTH_SHORT).show()
            }
        }

        // ImageButton functionality
        val imageButton = findViewById<ImageButton>(R.id.imageButton)
        imageButton.setOnClickListener {
            Toast.makeText(this, "ImageButton clicked!", Toast.LENGTH_SHORT).show()
        }

        // Button functionality
        val button = findViewById<Button>(R.id.button)
        button.setOnClickListener {
            val selectedOptions = mutableListOf<String>()
            
            if (checkbox1.isChecked) selectedOptions.add("CheckBox Option1")
            if (checkbox2.isChecked) selectedOptions.add("CheckBox Option2")
            
            val radioSelection = when {
                radio1.isChecked -> "Radio Option1"
                radio2.isChecked -> "Radio Option2"
                else -> "No radio option selected"
            }
            
            val message = "Selected: ${selectedOptions.joinToString(", ")}\nRadio: $radioSelection\nText: ${editText.text}"
            Toast.makeText(this, message, Toast.LENGTH_LONG).show()
        }
    }
}