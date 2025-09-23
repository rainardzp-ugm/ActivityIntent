package com.example.loginapp.auth

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.loginapp.databinding.FragmentRegisterBinding
import com.example.loginapp.MainActivity

class RegisterFragment : Fragment() {

    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRegisterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        // Handle Register button click
        binding.btnRegister.setOnClickListener {
            val username = binding.etUsername.text.toString()
            val email = binding.etEmail.text.toString()
            val phone = binding.etPhone.text.toString()
            val password = binding.etPassword.text.toString()

            if (username.isNotEmpty() && email.isNotEmpty() && phone.isNotEmpty() && password.isNotEmpty()) {
                if (binding.cbTerms.isChecked) {
                    // Simpan data pendaftaran di SharedPreferences
                    saveRegisteredUser(username, email, phone, password)
                    
                    // Tampilkan pesan sukses
                    Toast.makeText(requireContext(), "Registration successful! Please login", Toast.LENGTH_SHORT).show()
                    
                    // Redirect ke tab login
                    (requireActivity() as MainActivity).switchToLoginTab()
                } else {
                    Toast.makeText(requireContext(), "Please agree to terms and conditions", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }

        // Handle Terms and Conditions click
        binding.tvTerms.setOnClickListener {
            Toast.makeText(requireContext(), "Terms clicked", Toast.LENGTH_SHORT).show()
        }

        binding.tvConditions.setOnClickListener {
            Toast.makeText(requireContext(), "Conditions clicked", Toast.LENGTH_SHORT).show()
        }

        // Handle Login link click - switch to Login tab
        binding.tvLogin.setOnClickListener {
            (requireActivity() as MainActivity).switchToLoginTab()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
    
    // Fungsi untuk menyimpan data user yang telah teregistrasi
    private fun saveRegisteredUser(username: String, email: String, phone: String, password: String) {
        val sharedPref = requireActivity().getSharedPreferences("LoginAppPrefs", Context.MODE_PRIVATE)
        val editor = sharedPref.edit()
        
        // Simpan data user
        editor.putString("registered_username", username)
        editor.putString("registered_email", email)
        editor.putString("registered_phone", phone)
        editor.putString("registered_password", password)
        editor.apply()
    }
}