package com.example.myfirstproject

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import com.example.myfirstproject.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize binding
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.getStartBtn.setOnClickListener {

            val email=binding.etMail.text.toString().trim()
            val password=binding.etPass.text.toString().trim()

            if (email.isNotEmpty()&&password.isNotEmpty()){
                binding.verifyBg.visibility = View.VISIBLE
                binding.infoLay.visibility=View.GONE
                binding.tvSign.visibility=View.INVISIBLE
                binding.tvAcc.visibility=View.GONE



            }
        }



    }




}

