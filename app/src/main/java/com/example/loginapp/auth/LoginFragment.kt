package com.example.loginapp.auth

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.loginapp.HomepageActivity
import com.example.loginapp.MainActivity
import com.example.loginapp.databinding.FragmentLoginBinding

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        // Cek apakah ada user yang sudah teregistrasi untuk pre-fill username field
        val sharedPref = requireActivity().getSharedPreferences("LoginAppPrefs", Context.MODE_PRIVATE)
        val registeredUsername = sharedPref.getString("registered_username", "")
        
        // Pre-fill username field jika ada
        if (registeredUsername?.isNotEmpty() == true) {
            binding.etUsername.setText(registeredUsername)
        }

        // Handle Login button click
        binding.btnLogin.setOnClickListener {
            val inputUsername = binding.etUsername.text.toString()
            val inputPassword = binding.etPassword.text.toString()

            if (inputUsername.isNotEmpty() && inputPassword.isNotEmpty()) {
                // Periksa kredensial dari SharedPreferences
                val sharedPref = requireActivity().getSharedPreferences("LoginAppPrefs", Context.MODE_PRIVATE)
                val registeredUsername = sharedPref.getString("registered_username", "")
                val registeredPassword = sharedPref.getString("registered_password", "")
                val registeredEmail = sharedPref.getString("registered_email", "")
                val registeredPhone = sharedPref.getString("registered_phone", "")
                
                // Validasi login
                if (registeredUsername?.isNotEmpty() == true && 
                    registeredUsername == inputUsername && 
                    registeredPassword == inputPassword) {
                    
                    // Login berhasil, arahkan ke halaman welcome
                    val intent = Intent(requireContext(), HomepageActivity::class.java)
                    intent.putExtra("username", registeredUsername)
                    intent.putExtra("email", registeredEmail)
                    intent.putExtra("phone", registeredPhone)
                    startActivity(intent)
                    requireActivity().finish()
                } else {
                    Toast.makeText(requireContext(), "Invalid username or password", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }

        // Handle Forgot password click
        binding.tvForgotPassword.setOnClickListener {
            Toast.makeText(requireContext(), "Forgot Password clicked", Toast.LENGTH_SHORT).show()
        }

        // Handle Register link click - switch to Register tab
        binding.tvRegister.setOnClickListener {
            // This line will now compile correctly
            (requireActivity() as MainActivity).switchToRegisterTab()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}