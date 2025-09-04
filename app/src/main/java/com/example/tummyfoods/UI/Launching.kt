package com.example.tummyfoods.UI

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.tummyfoods.R
import com.example.tummyfoods.onboards.Onboard1

class Launching : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_launching)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val gifView = findViewById<ImageView>(R.id.imageView)
        Glide.with(this)
            .asGif()
            .load(R.drawable.logo)
            .into(gifView)

        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this@Launching, Onboard1::class.java)
            startActivity(intent)
            finish()
        }, 5000)
    }
}