package com.example.tummyfoods.UI

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tummyfoods.R
import com.google.android.material.bottomnavigation.BottomNavigationView

class Home : AppCompatActivity() {
    
    private lateinit var rvFoodItems: RecyclerView
    private lateinit var foodAdapter: FoodAd
    private var selectedCategory = "All"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        initializeViews()
        setupFoodGrid()
        setupCategories()
        setupBottomNav(findViewById(R.id.bottomNav))
    }

    private fun initializeViews() {
        val etSearch = findViewById<EditText>(R.id.etSearch)
        val btnFilter = findViewById<ImageButton>(R.id.btnFilter)
        val ivProfile = findViewById<ImageView>(R.id.ivProfile)
        val tvSeeAll = findViewById<TextView>(R.id.tvSeeAll)

        etSearch.setOnClickListener {
            val intent = Intent(this, SearchActivity::class.java)
            startActivity(intent)
        }

        btnFilter.setOnClickListener {
            Toast.makeText(this, "Filter clicked", Toast.LENGTH_SHORT).show()
        }

        ivProfile.setOnClickListener {
            Toast.makeText(this, "Profile clicked", Toast.LENGTH_SHORT).show()
        }

        tvSeeAll.setOnClickListener {
            Toast.makeText(this, "See all clicked", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupFoodGrid() {
        rvFoodItems = findViewById(R.id.rvFoodItems)
        rvFoodItems.layoutManager = GridLayoutManager(this, 2)
        
        val foodItems = getFoodItems()
        foodAdapter = FoodAd(foodItems) { foodItem ->
            // Navigate to food detail page
            val intent = Intent(this, FoodDetailActivity::class.java).apply {
                putExtra("FOOD_ID", foodItem.id)
                putExtra("FOOD_NAME", foodItem.name)
                putExtra("RESTAURANT_NAME", foodItem.restaurantName)
                putExtra("FOOD_PRICE", foodItem.price)
                putExtra("FOOD_RATING", foodItem.rating)
                putExtra("FOOD_CATEGORY", foodItem.category)
                putExtra("FOOD_IMAGE_URL", foodItem.imageUrl)
                foodItem.imageRes?.let { putExtra("FOOD_IMAGE_RES", it) }
            }
            startActivity(intent)
        }
        rvFoodItems.adapter = foodAdapter
    }

    private fun setupCategories() {
        val categoryAll = findViewById<LinearLayout>(R.id.categoryAll)
        val categoryBurger = findViewById<LinearLayout>(R.id.categoryBurger)
        val categoryPizza = findViewById<LinearLayout>(R.id.categoryPizza)
        val categoryDrinks = findViewById<LinearLayout>(R.id.categoryDrinks)

        categoryAll.setOnClickListener {
            selectCategory("All", categoryAll)
            filterFoodItems("All")
        }

        categoryBurger.setOnClickListener {
            selectCategory("Burger", categoryBurger)
            filterFoodItems("Burger")
        }

        categoryPizza.setOnClickListener {
            selectCategory("Pizza", categoryPizza)
            filterFoodItems("Pizza")
        }

        categoryDrinks.setOnClickListener {
            selectCategory("Drinks", categoryDrinks)
            filterFoodItems("Drinks")
        }
    }

    private fun selectCategory(category: String, selectedView: LinearLayout) {
        selectedCategory = category

        findViewById<LinearLayout>(R.id.categoryAll).setBackgroundResource(R.drawable.category_unselected)
        findViewById<LinearLayout>(R.id.categoryBurger).setBackgroundResource(R.drawable.category_unselected)
        findViewById<LinearLayout>(R.id.categoryPizza).setBackgroundResource(R.drawable.category_unselected)
        findViewById<LinearLayout>(R.id.categoryDrinks).setBackgroundResource(R.drawable.category_unselected)

        selectedView.setBackgroundResource(R.drawable.category_selected)
    }

    private fun filterFoodItems(category: String) {
        val allFoodItems = getFoodItems()
        val filteredItems = if (category == "All") {
            allFoodItems
        } else {
            allFoodItems.filter { it.category == category }
        }
        foodAdapter.updateItems(filteredItems)
    }

    private fun getFoodItems(): List<FoodItem> {
        return listOf(
            FoodItem(
                id = 1,
                name = "Chicken Burger",
                restaurantName = "Tummy's Burger",
                price = "Rs. 1000",
                rating = 4.5f,
                category = "Burger",
                imageUrl = "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=500&h=400&fit=crop&crop=center"
            ),
            FoodItem(
                id = 2,
                name = "Submarine",
                restaurantName = "Prone Submarine",
                price = "Rs. 2000",
                rating = 4.2f,
                category = "Burger",
                imageUrl = "https://images.unsplash.com/photo-1555939594-58d7cb561ad1?w=500&h=400&fit=crop&crop=center"
            ),
            FoodItem(
                id = 3,
                name = "Double Decker",
                restaurantName = "Chicken Burger",
                price = "Rs. 4000",
                rating = 4.9f,
                category = "Burger",
                imageUrl = "https://images.unsplash.com/photo-1571091718767-18b5b1457add?w=500&h=400&fit=crop&crop=center"
            ),
            FoodItem(
                id = 4,
                name = "Margherita Pizza",
                restaurantName = "Sausage Pizza",
                price = "Rs. 3000",
                rating = 4.7f,
                category = "Pizza",
                imageUrl = "https://images.unsplash.com/photo-1574071318508-1cdbab80d002?w=500&h=400&fit=crop&crop=center"
            ),
            FoodItem(
                id = 5,
                name = "Cheese Pizza",
                restaurantName = "Pizza Hut",
                price = "Rs. 2500",
                rating = 4.3f,
                category = "Pizza",
                imageUrl = "https://images.unsplash.com/photo-1513104890138-7c749659a591?w=500&h=400&fit=crop&crop=center"
            ),
            FoodItem(
                id = 6,
                name = "Pepperoni Pizza",
                restaurantName = "Domino's",
                price = "Rs. 2800",
                rating = 4.6f,
                category = "Pizza",
                imageUrl = "https://images.unsplash.com/photo-1506354666786-959d6d497f1a?w=500&h=400&fit=crop&crop=center"
            ),
            FoodItem(
                id = 7,
                name = "Pepsi",
                restaurantName = "Beverages",
                price = "Rs. 300",
                rating = 4.1f,
                category = "Drinks",
                imageUrl = "https://images.unsplash.com/photo-1629203851122-3726ecdf080e?w=500&h=400&fit=crop&crop=center"
            ),
            FoodItem(
                id = 8,
                name = "Fresh Juice",
                restaurantName = "Natural Drinks",
                price = "Rs. 450",
                rating = 4.4f,
                category = "Drinks",
                imageUrl = "https://images.unsplash.com/photo-1622597467836-f3285f2131b8?w=500&h=400&fit=crop&crop=center"
            )
        )
    }

    private fun setupBottomNav(bottom: BottomNavigationView) {
        bottom.selectedItemId = R.id.nav_home
        bottom.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
                R.id.nav_search -> { 
                    val intent = Intent(this, SearchActivity::class.java)
                    startActivity(intent)
                    true 
                }
                R.id.nav_orders -> { 
                    val intent = Intent(this, OrdersActivity::class.java)
                    startActivity(intent)
                    true 
                }
                R.id.nav_profile -> { 
                    val intent = Intent(this, ProfileActivity::class.java)
                    startActivity(intent)
                    true 
                }
                else -> false
            }
        }
    }
}
