package com.example.loginsystem

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var usernameEditText: EditText
    private lateinit var passwordEditText: EditText
    private lateinit var loginButton: Button
    private lateinit var textView: TextView
    private var counter = 3


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        usernameEditText = findViewById<EditText>(R.id.usernameId)
        passwordEditText = findViewById<EditText>(R.id.passwordId)
        loginButton = findViewById<Button>(R.id.loginButtonId)
        textView =findViewById<TextView>(R.id.textViewId)
        textView.setText("Number of attems remaining : 3")

        loginButton.setOnClickListener {
            val username = usernameEditText.text.toString().trim()
            val password = passwordEditText.text.toString().trim()

            if (username == "admin" && password == "1234") {
                startActivity(Intent(this, SecondActivity::class.java))
            } else {
                counter--
                // Set text with remaining attempts
                textView.text = "Number of attempts remaining: $counter"

                // Change color to RED if counter < 3
                if (counter < 3) {
                    textView.setTextColor(resources.getColor(android.R.color.holo_red_dark))
                }

                // Disable button if counter reaches 0
                if (counter == 0) {
                    loginButton.isEnabled = false
                }
            }
        }





        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}