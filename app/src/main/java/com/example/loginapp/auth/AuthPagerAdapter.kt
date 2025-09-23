package com.example.loginapp.auth

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class AuthPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    
    companion object {
        const val REGISTER_PAGE = 0
        const val LOGIN_PAGE = 1
    }
    
    override fun getItemCount(): Int = 2

    override fun createFragment(position: Int): Fragment =
        when (position) {
            REGISTER_PAGE -> RegisterFragment()
            LOGIN_PAGE -> LoginFragment()
            else -> throw IllegalArgumentException("Invalid position $position")
        }
}