package com.example.loginapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.loginapp.auth.AuthPagerAdapter
import com.example.loginapp.auth.LoginFragment
import com.example.loginapp.auth.RegisterFragment
import com.example.loginapp.databinding.ActivityMainBinding
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set up the ViewPager with the auth adapter
        val pagerAdapter = AuthPagerAdapter(this)
        binding.viewPager.adapter = pagerAdapter

        // Connect the tabs to the ViewPager
        TabLayoutMediator(binding.tabs, binding.viewPager) { tab, position ->
            tab.text = when (position) {
                AuthPagerAdapter.REGISTER_PAGE -> getString(R.string.register)
                AuthPagerAdapter.LOGIN_PAGE -> getString(R.string.login)
                else -> ""
            }
        }.attach()
        
        // Set default tab to Register page
        binding.viewPager.currentItem = AuthPagerAdapter.REGISTER_PAGE
    }
    
    // Function to switch to Register tab
    fun switchToRegisterTab() {
        binding.viewPager.currentItem = AuthPagerAdapter.REGISTER_PAGE
    }
    
    // Function to switch to Login tab
    fun switchToLoginTab() {
        binding.viewPager.currentItem = AuthPagerAdapter.LOGIN_PAGE
    }
}