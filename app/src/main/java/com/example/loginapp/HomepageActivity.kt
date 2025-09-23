package com.example.loginapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.loginapp.databinding.ActivityHomepageBinding

class HomepageActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomepageBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomepageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mengambil data from intent
        val username = intent.getStringExtra("username") ?: "User"
        val email = intent.getStringExtra("email")
        val phone = intent.getStringExtra("phone")

        // Set up welcome message
        binding.tvWelcome.text = "Welcome $username"

        // Set status messages based on available data
        if (email != null) {
            binding.tvEmailStatus.text = " has been activated"
        } else {
            binding.tvEmailStatus.text = " needs activation"
        }

        if (phone != null) {
            binding.tvPhoneStatus.text = " has been registered"
        } else {
            binding.tvPhoneStatus.text = " needs registration"
        }

        // Logout button
        binding.btnLogout.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
        
        // Exit button - close app
        binding.btnExit.setOnClickListener {
            finishAffinity() // Close all activities and exit app
        }
    }
}
