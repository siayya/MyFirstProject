package com.example.myfirstproject

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.myfirstproject.databinding.ActivityVerificationBinding

class VerificationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityVerificationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivityVerificationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val email=intent.getStringExtra("email")
        val password=intent.getStringExtra("password")

        binding.tvMail.text="Email:$email"
        binding.tvPass.text="Password:$password"

    }
}