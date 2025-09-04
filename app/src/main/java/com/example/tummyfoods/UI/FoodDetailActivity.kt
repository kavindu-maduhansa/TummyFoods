package com.example.tummyfoods.UI

import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.example.tummyfoods.R
import com.google.android.material.button.MaterialButton
import com.google.android.material.floatingactionbutton.FloatingActionButton

class FoodDetailActivity : AppCompatActivity() {
    
    private var quantity = 1
    private var isFavorite = false
    private lateinit var foodItem: FoodItem

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_food_detail)

        getFoodItemFromIntent()
        initializeViews()
        setupClickListeners()
        updateUI()
    }

    private fun getFoodItemFromIntent() {
        val foodId = intent.getIntExtra("FOOD_ID", 1)
        val foodName = intent.getStringExtra("FOOD_NAME") ?: "Chicken Burger"
        val restaurantName = intent.getStringExtra("RESTAURANT_NAME") ?: "Tummy's Burger"
        val price = intent.getStringExtra("FOOD_PRICE") ?: "Rs. 1000"
        val rating = intent.getFloatExtra("FOOD_RATING", 4.0f)
        val category = intent.getStringExtra("FOOD_CATEGORY") ?: "Burger"
        val imageUrl = intent.getStringExtra("FOOD_IMAGE_URL")
        val imageRes = intent.getIntExtra("FOOD_IMAGE_RES", R.drawable.placeholder_food)

        foodItem = FoodItem(
            id = foodId,
            name = foodName,
            restaurantName = restaurantName,
            price = price,
            rating = rating,
            category = category,
            imageUrl = imageUrl,
            imageRes = if (imageRes != 0) imageRes else null
        )
    }

    private fun initializeViews() {

        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        val ivProfile = findViewById<ImageView>(R.id.ivProfile)
        val btnMinus = findViewById<ImageButton>(R.id.btnMinus)
        val btnPlus = findViewById<ImageButton>(R.id.btnPlus)
        val btnAddToCart = findViewById<MaterialButton>(R.id.btnAddToCart)
        val fabFavorite = findViewById<FloatingActionButton>(R.id.fabFavorite)

        val addOnCheese = findViewById<android.view.View>(R.id.addOnCheese)
        val addOnKetchup = findViewById<android.view.View>(R.id.addOnKetchup)
        val addOnSauce = findViewById<android.view.View>(R.id.addOnSauce)
    }

    private fun setupClickListeners() {
        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            finish()
        }

        findViewById<ImageView>(R.id.ivProfile).setOnClickListener {
            Toast.makeText(this, "Profile clicked", Toast.LENGTH_SHORT).show()
        }

        findViewById<ImageButton>(R.id.btnMinus).setOnClickListener {
            if (quantity > 1) {
                quantity--
                updateQuantity()
            }
        }

        findViewById<ImageButton>(R.id.btnPlus).setOnClickListener {
            quantity++
            updateQuantity()
        }

        findViewById<MaterialButton>(R.id.btnAddToCart).setOnClickListener {
            Toast.makeText(this, "${foodItem.name} x$quantity added to cart!", Toast.LENGTH_SHORT).show()
        }

        findViewById<FloatingActionButton>(R.id.fabFavorite).setOnClickListener {
            isFavorite = !isFavorite
            updateFavoriteIcon()
            val message = if (isFavorite) "Added to favorites" else "Removed from favorites"
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        }

        findViewById<android.view.View>(R.id.addOnCheese).setOnClickListener {
            Toast.makeText(this, "Cheese added", Toast.LENGTH_SHORT).show()
        }

        findViewById<android.view.View>(R.id.addOnKetchup).setOnClickListener {
            Toast.makeText(this, "Ketchup added", Toast.LENGTH_SHORT).show()
        }

        findViewById<android.view.View>(R.id.addOnSauce).setOnClickListener {
            Toast.makeText(this, "Sauce added", Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateUI() {
        val ivFoodImage = findViewById<ImageView>(R.id.ivFoodImage)
        val requestOptions = RequestOptions()
            .placeholder(R.drawable.placeholder_food)
            .error(R.drawable.placeholder_food)

        when {
            !foodItem.imageUrl.isNullOrEmpty() -> {
                Glide.with(this)
                    .load(foodItem.imageUrl)
                    .apply(requestOptions)
                    .into(ivFoodImage)
            }
            foodItem.imageRes != null -> {
                Glide.with(this)
                    .load(foodItem.imageRes)
                    .apply(requestOptions)
                    .into(ivFoodImage)
            }
            else -> {
                ivFoodImage.setImageResource(R.drawable.placeholder_food)
            }
        }

        findViewById<TextView>(R.id.tvFoodName).text = foodItem.name
        findViewById<TextView>(R.id.tvRestaurantName).text = foodItem.restaurantName
        findViewById<TextView>(R.id.tvPrice).text = foodItem.price
        findViewById<TextView>(R.id.tvRating).text = foodItem.rating.toString()

        updateQuantity()

        updateFavoriteIcon()
    }

    private fun updateQuantity() {
        findViewById<TextView>(R.id.tvQuantity).text = quantity.toString()
    }

    private fun updateFavoriteIcon() {
        val fabFavorite = findViewById<FloatingActionButton>(R.id.fabFavorite)
        if (isFavorite) {
            fabFavorite.setImageResource(R.drawable.ic_heart_filled)
        } else {
            fabFavorite.setImageResource(R.drawable.ic_heart_outline)
        }
    }
}
