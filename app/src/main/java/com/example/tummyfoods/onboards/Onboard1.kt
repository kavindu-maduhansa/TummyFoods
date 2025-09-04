package com.example.tummyfoods.onboards

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.tummyfoods.R
import com.example.tummyfoods.logins.Signin

class Onboard1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboard1)

        findViewById<Button>(R.id.button).setOnClickListener {
            startActivity(Intent(this, Onboard2::class.java))
            finish()
        }

        findViewById<TextView>(R.id.skip_text).setOnClickListener {
            startActivity(Intent(this, Signin::class.java)) // Or main activity
            finish()
        }
    }
}