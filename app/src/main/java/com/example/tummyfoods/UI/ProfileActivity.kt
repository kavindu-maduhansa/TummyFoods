package com.example.tummyfoods.UI

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.tummyfoods.R
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton

class ProfileActivity : AppCompatActivity() {

    private lateinit var btnSettings: ImageButton
    private lateinit var ivProfilePicture: ImageView
    private lateinit var tvUserName: TextView
    private lateinit var tvUserEmail: TextView
    private lateinit var tvUserPhone: TextView
    private lateinit var btnEditProfile: MaterialButton
    private lateinit var bottomNav: BottomNavigationView

    private lateinit var btnFavoriteFoods: LinearLayout
    private lateinit var btnAddresses: LinearLayout
    private lateinit var btnPaymentMethods: LinearLayout
    private lateinit var btnNotifications: LinearLayout

    private lateinit var menuOrderHistory: LinearLayout
    private lateinit var menuHelp: LinearLayout
    private lateinit var menuAbout: LinearLayout
    private lateinit var menuLogout: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        initializeViews()
        setupClickListeners()
        loadUserData()
    }

    private fun initializeViews() {
        btnSettings = findViewById(R.id.btnSettings)
        ivProfilePicture = findViewById(R.id.ivProfilePicture)
        tvUserName = findViewById(R.id.tvUserName)
        tvUserEmail = findViewById(R.id.tvUserEmail)
        tvUserPhone = findViewById(R.id.tvUserPhone)
        btnEditProfile = findViewById(R.id.btnEditProfile)
        bottomNav = findViewById(R.id.bottomNav)

        btnFavoriteFoods = findViewById(R.id.btnFavoriteFoods)
        btnAddresses = findViewById(R.id.btnAddresses)
        btnPaymentMethods = findViewById(R.id.btnPaymentMethods)
        btnNotifications = findViewById(R.id.btnNotifications)

        menuOrderHistory = findViewById(R.id.menuOrderHistory)
        menuHelp = findViewById(R.id.menuHelp)
        menuAbout = findViewById(R.id.menuAbout)
        menuLogout = findViewById(R.id.menuLogout)
    }

    private fun setupClickListeners() {
        btnSettings.setOnClickListener {
        }

        btnEditProfile.setOnClickListener {
        }

        ivProfilePicture.setOnClickListener {
        }

        btnFavoriteFoods.setOnClickListener {
        }

        btnAddresses.setOnClickListener {
        }

        btnPaymentMethods.setOnClickListener {
        }

        btnNotifications.setOnClickListener {
        }

        menuOrderHistory.setOnClickListener {
            startActivity(Intent(this, OrdersActivity::class.java))
        }

        menuHelp.setOnClickListener {
        }

        menuAbout.setOnClickListener {
        }

        menuLogout.setOnClickListener {
            showLogoutDialog()
        }

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, Home::class.java))
                    finish()
                    true
                }
                R.id.nav_search -> {
                    startActivity(Intent(this, SearchActivity::class.java))
                    true
                }
                R.id.nav_orders -> {
                    startActivity(Intent(this, OrdersActivity::class.java))
                    true
                }
                R.id.nav_profile -> {
                    true
                }
                else -> false
            }
        }

        bottomNav.selectedItemId = R.id.nav_profile
    }

    private fun loadUserData() {
        tvUserName.text = "Alex Peter"
        tvUserEmail.text = "alex.doe@email.com"
        tvUserPhone.text = "+1 (555) 123-4567"

    }

    private fun showLogoutDialog() {
        android.app.AlertDialog.Builder(this)
            .setTitle("Logout")
            .setMessage("Are you sure you want to logout?")
            .setPositiveButton("Logout") { _, _ ->
                logout()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun logout() {
        android.widget.Toast.makeText(this, "Logged out successfully", android.widget.Toast.LENGTH_SHORT).show()
    }
}
