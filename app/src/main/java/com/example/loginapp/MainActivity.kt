package com.example.loginapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var Username: EditText
    private lateinit var Password: EditText
    private lateinit var btnLogin: Button
    private lateinit var ForgotPassword: TextView
    private lateinit var Register: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        Username = findViewById(R.id.etUsername)
        Password = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        ForgotPassword = findViewById(R.id.tvForgotPassword)
        Register = findViewById(R.id.tvRegister)

        // Login button click
        btnLogin.setOnClickListener {
            val username = Username.text.toString()
            val password = Password.text.toString()

            if (username.isNotEmpty() && password.isNotEmpty()) {
                // Navigate to Homepage
                val intent = Intent(this, HomepageActivity::class.java)
                intent.putExtra("username", username)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }

        // Forgot password click (dummy)
        ForgotPassword.setOnClickListener {
            Toast.makeText(this, "Forgot Password clicked", Toast.LENGTH_SHORT).show()
        }

        // Register click
        Register.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}