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

class Signin : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)

        val etEmailUsername = findViewById<EditText>(R.id.etEmailUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnSignin = findViewById<MaterialButton>(R.id.btnSignin)
        val tvForgotPassword = findViewById<TextView>(R.id.tvForgotPassword)
        val btnGoogle = findViewById<ImageButton>(R.id.btnGoogle)
        val btnFacebook = findViewById<ImageButton>(R.id.btnFacebook)
        val btnTwitter = findViewById<ImageButton>(R.id.btnTwitter)
        val tvGoSignup = findViewById<TextView>(R.id.tvGoSignup)

        btnSignin.setOnClickListener {
            val email = etEmailUsername.text.toString()
            val password = etPassword.text.toString()
            
            // TODO: Implement actual login logic
            Toast.makeText(this, "Signed in (demo)", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, Home::class.java))
        }

        tvForgotPassword.setOnClickListener {
            // TODO: Implement forgot password
            Toast.makeText(this, "Forgot password clicked", Toast.LENGTH_SHORT).show()
        }

        btnGoogle.setOnClickListener {
            Toast.makeText(this, "Google login clicked", Toast.LENGTH_SHORT).show()
        }

        btnFacebook.setOnClickListener {
            Toast.makeText(this, "Facebook login clicked", Toast.LENGTH_SHORT).show()
        }

        btnTwitter.setOnClickListener {
            Toast.makeText(this, "Twitter login clicked", Toast.LENGTH_SHORT).show()
        }

        tvGoSignup.setOnClickListener {
            startActivity(Intent(this, Signup::class.java))
        }
    }
}
