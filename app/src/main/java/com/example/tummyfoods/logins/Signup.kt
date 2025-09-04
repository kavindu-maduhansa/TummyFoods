package com.example.tummyfoods.logins

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.tummyfoods.R
import com.example.tummyfoods.UI.Home
import com.google.android.material.button.MaterialButton

class Signup : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)

        val etName = findViewById<EditText>(R.id.etName)
        val etEmailUsername = findViewById<EditText>(R.id.etEmailUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etConfirmPassword = findViewById<EditText>(R.id.etConfirmPassword)
        val btnCreate = findViewById<MaterialButton>(R.id.btnCreate)
        val btnGoogle = findViewById<ImageButton>(R.id.btnGoogle)
        val btnFacebook = findViewById<ImageButton>(R.id.btnFacebook)
        val btnTwitter = findViewById<ImageButton>(R.id.btnTwitter)
        val tvGoSignin = findViewById<TextView>(R.id.tvGoSignin)

        btnCreate.setOnClickListener {
            val name = etName.text.toString()
            val email = etEmailUsername.text.toString()
            val password = etPassword.text.toString()
            val confirmPassword = etConfirmPassword.text.toString()
            
            if (password.isNotEmpty() && confirmPassword.isNotEmpty() && password != confirmPassword) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
            } else {
                // TODO: Implement actual signup logic
                Toast.makeText(this, "Account created successfully!", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, Home::class.java))
                finish() // Close signup activity
            }
        }

        btnGoogle.setOnClickListener {
            // TODO: Implement Google signup
            Toast.makeText(this, "Google signup clicked", Toast.LENGTH_SHORT).show()
        }

        btnFacebook.setOnClickListener {
            // TODO: Implement Facebook signup
            Toast.makeText(this, "Facebook signup clicked", Toast.LENGTH_SHORT).show()
        }

        btnTwitter.setOnClickListener {
            // TODO: Implement Twitter signup
            Toast.makeText(this, "Twitter signup clicked", Toast.LENGTH_SHORT).show()
        }

        tvGoSignin.setOnClickListener {
            startActivity(Intent(this, Signin::class.java))
            finish() // Close signup activity
        }
    }
}
