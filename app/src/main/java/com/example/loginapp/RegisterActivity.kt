package com.example.loginapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RegisterActivity : AppCompatActivity() {

    private lateinit var etUsername: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPhone: EditText
    private lateinit var etPassword: EditText
    private lateinit var cbTerms: CheckBox
    private lateinit var btnRegister: Button
    private lateinit var tvLogin: TextView
    private lateinit var tvTerms: TextView
    private lateinit var tvConditions: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // Initialize views
        etUsername = findViewById(R.id.etUsername)
        etEmail = findViewById(R.id.etEmail)
        etPhone = findViewById(R.id.etPhone)
        etPassword = findViewById(R.id.etPassword)
        cbTerms = findViewById(R.id.cbTerms)
        btnRegister = findViewById(R.id.btnRegister)
        tvLogin = findViewById(R.id.tvLogin)
        tvTerms = findViewById(R.id.tvTerms)
        tvConditions = findViewById(R.id.tvConditions)

        // Register button click
        btnRegister.setOnClickListener {
            val username = etUsername.text.toString()
            val email = etEmail.text.toString()
            val phone = etPhone.text.toString()
            val password = etPassword.text.toString()

            if (username.isNotEmpty() && email.isNotEmpty() &&
                phone.isNotEmpty() && password.isNotEmpty()) {

                if (cbTerms.isChecked) {
                    // Navigate to Homepage with registration data
                    val intent = Intent(this, HomepageActivity::class.java)
                    intent.putExtra("username", username)
                    intent.putExtra("email", email)
                    intent.putExtra("phone", phone)
                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(this, "Please agree to terms and conditions", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }

        // Login click (go back to login)
        tvLogin.setOnClickListener {
            finish() // Go back to previous activity (MainActivity)
        }

        // Terms click (dummy)
        tvTerms.setOnClickListener {
            Toast.makeText(this, "Terms clicked", Toast.LENGTH_SHORT).show()
        }

        // Conditions click (dummy)
        tvConditions.setOnClickListener {
            Toast.makeText(this, "Conditions clicked", Toast.LENGTH_SHORT).show()
        }
    }
}