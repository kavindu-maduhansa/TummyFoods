package com.example.tummyfoods.UI

import android.content.Intent
import android.graphics.PorterDuff
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tummyfoods.R
import com.example.tummyfoods.other.items.CategoryAdapter
import com.example.tummyfoods.other.details.Category
import com.google.android.material.bottomnavigation.BottomNavigationView

class SearchActivity : AppCompatActivity() {

    private lateinit var etSearch: EditText
    private lateinit var btnBack: ImageButton
    private lateinit var btnFilter: ImageButton
    private lateinit var tvClearAll: TextView
    private lateinit var tvResultsCount: TextView
    private lateinit var rvSearchResults: RecyclerView
    private lateinit var bottomNav: BottomNavigationView
    

    private lateinit var recentSearchSection: LinearLayout
    private lateinit var searchResultsSection: LinearLayout
    private lateinit var noResultsSection: LinearLayout
    
    private lateinit var foodAdapter: FoodAd
    private lateinit var categoryAdapter: CategoryAdapter
    private var allFoodItems = mutableListOf<FoodItem>()
    private var filteredFoodItems = mutableListOf<FoodItem>()
    private var selectedCategoryName = "All"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)

        initializeViews()
        setupRecyclerViews()
        setupCategoryListeners()
        setupClickListeners()
        setupSearchFunctionality()
        loadData()
    }

    private fun initializeViews() {
        etSearch = findViewById(R.id.etSearch)
        btnBack = findViewById(R.id.btnBack)
        btnFilter = findViewById(R.id.btnFilter)
        tvClearAll = findViewById(R.id.tvClearAll)
        tvResultsCount = findViewById(R.id.tvResultsCount)
        rvSearchResults = findViewById(R.id.rvSearchResults)
        bottomNav = findViewById(R.id.bottomNav)
        
        recentSearchSection = findViewById(R.id.recentSearchSection)
        searchResultsSection = findViewById(R.id.searchResultsSection)
        noResultsSection = findViewById(R.id.noResultsSection)
    }

    private fun setupRecyclerViews() {
        foodAdapter = FoodAd(filteredFoodItems) { foodItem ->

        }
        rvSearchResults.apply {
            layoutManager = GridLayoutManager(this@SearchActivity, 2)
            adapter = foodAdapter
        }
    }

    private fun setupCategoryListeners() {
        findViewById<LinearLayout>(R.id.categoryAll).setOnClickListener {
            selectCategory("All", it)
            performSearch("All")
        }
        
        findViewById<LinearLayout>(R.id.categoryBurger).setOnClickListener {
            selectCategory("Burger", it)
            performSearch("Burger")
        }
        
        findViewById<LinearLayout>(R.id.categoryPizza).setOnClickListener {
            selectCategory("Pizza", it)
            performSearch("Pizza")
        }
        
        findViewById<LinearLayout>(R.id.categoryDrinks).setOnClickListener {
            selectCategory("Drinks", it)
            performSearch("Drinks")
        }
        
        findViewById<LinearLayout>(R.id.categoryDessert).setOnClickListener {
            selectCategory("Dessert", it)
            performSearch("Dessert")
        }
        
        findViewById<LinearLayout>(R.id.categoryAsian).setOnClickListener {
            selectCategory("Asian", it)
            performSearch("Asian")
        }
    }

    private fun selectCategory(categoryName: String, selectedView: View) {
        val categories = listOf(
            R.id.categoryAll, R.id.categoryBurger, R.id.categoryPizza,
            R.id.categoryDrinks, R.id.categoryDessert, R.id.categoryAsian
        )
        
        categories.forEach { categoryId ->
            val categoryView = findViewById<LinearLayout>(categoryId)
            val imageView = categoryView.getChildAt(0) as ImageView
            val textView = categoryView.getChildAt(1) as TextView
            
            categoryView.setBackgroundResource(R.drawable.category_unselected_bg)
            imageView.setColorFilter(getColor(R.color.textSecondary), PorterDuff.Mode.SRC_IN)
            textView.setTextColor(getColor(R.color.textSecondary))
        }

        val selectedLayout = selectedView as LinearLayout
        val selectedImageView = selectedLayout.getChildAt(0) as ImageView
        val selectedTextView = selectedLayout.getChildAt(1) as TextView
        
        selectedLayout.setBackgroundResource(R.drawable.category_selected)
        selectedImageView.setColorFilter(getColor(R.color.white), PorterDuff.Mode.SRC_IN)
        selectedTextView.setTextColor(getColor(R.color.white))
        
        selectedCategoryName = categoryName
    }

    private fun setupClickListeners() {
        btnBack.setOnClickListener {
            finish()
        }

        btnFilter.setOnClickListener {
            showFilterDialog()
        }

        tvClearAll.setOnClickListener {
            clearRecentSearches()
        }

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    val intent = Intent(this, Home::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                    startActivity(intent)
                    finish()
                    true
                }
                R.id.nav_search -> {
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

        bottomNav.selectedItemId = R.id.nav_search
    }

    private fun setupSearchFunctionality() {
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString().trim()
                if (query.isNotEmpty()) {
                    performSearch(query)
                } else {
                    showDefaultState()
                }
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        etSearch.requestFocus()
    }

    private fun performSearch(query: String) {
        filteredFoodItems.clear()
        filteredFoodItems.addAll(
            allFoodItems.filter { foodItem ->
                foodItem.name.contains(query, ignoreCase = true) ||
                foodItem.restaurantName.contains(query, ignoreCase = true)
            }
        )

        if (filteredFoodItems.isNotEmpty()) {
            showSearchResults(filteredFoodItems.size)
        } else {
            showNoResults()
        }

        foodAdapter.notifyDataSetChanged()
        etSearch.setText(query)
        etSearch.setSelection(query.length)
    }

    private fun showDefaultState() {
        recentSearchSection.visibility = View.VISIBLE
        searchResultsSection.visibility = View.GONE
        noResultsSection.visibility = View.GONE
    }

    private fun showSearchResults(count: Int) {
        recentSearchSection.visibility = View.GONE
        searchResultsSection.visibility = View.VISIBLE
        noResultsSection.visibility = View.GONE
        
        tvResultsCount.text = "Found $count results"
    }

    private fun showNoResults() {
        recentSearchSection.visibility = View.GONE
        searchResultsSection.visibility = View.GONE
        noResultsSection.visibility = View.VISIBLE
    }

    private fun showFilterDialog() {
    }

    private fun clearRecentSearches() {
    }

    private fun loadData() {
        allFoodItems.addAll(getSampleFoodItems())
    }

    private fun getPopularCategories(): List<Category> {
        return listOf(
            Category("🍔", "Burgers"),
            Category("🍕", "Pizza"),
            Category("🍜", "Noodles"),
            Category("🥤", "Drinks"),
            Category("🍰", "Desserts"),
            Category("🌮", "Tacos"),
            Category("🍣", "Sushi"),
            Category("🍟", "Fries")
        )
    }

    private fun getSampleFoodItems(): List<FoodItem> {
        return listOf(
            FoodItem(
                id = 1,
                name = "Chicken Burger",
                restaurantName = "Tummy's Burger",
                price = "Rs. 1000",
                rating = 4.5f,
                category = "Burger",
                imageUrl = "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=400",
                isFavorite = false
            ),
            FoodItem(
                id = 2,
                name = "Pepperoni Pizza",
                restaurantName = "Pizza Palace",
                price = "Rs. 1500",
                rating = 4.7f,
                category = "Pizza",
                imageUrl = "https://images.unsplash.com/photo-1565299624946-b28f40a0ca4b?w=400",
                isFavorite = true
            ),
            FoodItem(
                id = 3,
                name = "Chicken Ramen",
                restaurantName = "Noodle House",
                price = "Rs. 800",
                rating = 4.3f,
                category = "Noodles",
                imageUrl = "https://images.unsplash.com/photo-1569718212165-3a8278d5f624?w=400",
                isFavorite = false
            ),
            FoodItem(
                id = 4,
                name = "Coca Cola",
                restaurantName = "Refreshments Co",
                price = "Rs. 250",
                rating = 4.0f,
                category = "Drinks",
                imageUrl = "https://images.unsplash.com/photo-1581636625402-29b2a704ef13?w=400",
                isFavorite = false
            ),
            FoodItem(
                id = 5,
                name = "Chocolate Cake",
                restaurantName = "Sweet Treats",
                price = "Rs. 600",
                rating = 4.8f,
                category = "Dessert",
                imageUrl = "https://images.unsplash.com/photo-1578985545062-69928b1d9587?w=400",
                isFavorite = true
            ),
            FoodItem(
                id = 6,
                name = "Fish Tacos",
                restaurantName = "Mexican Delight",
                price = "Rs. 900",
                rating = 4.4f,
                category = "Tacos",
                imageUrl = "https://images.unsplash.com/photo-1565299585323-38174c4a6f52?w=400",
                isFavorite = false
            ),
            FoodItem(
                id = 7,
                name = "Salmon Sushi",
                restaurantName = "Sushi Master",
                price = "Rs. 1200",
                rating = 4.9f,
                category = "Sushi",
                imageUrl = "https://images.unsplash.com/photo-1579584425555-c3ce17fd4351?w=400",
                isFavorite = true
            ),
            FoodItem(
                id = 8,
                name = "French Fries",
                restaurantName = "Crispy Corner",
                price = "Rs. 400",
                rating = 4.2f,
                category = "Fries",
                imageUrl = "https://images.unsplash.com/photo-1576107232684-1279f390859f?w=400",
                isFavorite = false
            ),
            FoodItem(
                id = 9,
                name = "Margherita Pizza",
                restaurantName = "Italian Bistro",
                price = "Rs. 1300",
                rating = 4.6f,
                category = "Pizza",
                imageUrl = "https://images.unsplash.com/photo-1604068549290-dea0e4a305ca?w=400",
                isFavorite = false
            ),
            FoodItem(
                id = 10,
                name = "Veggie Burger",
                restaurantName = "Green Eats",
                price = "Rs. 850",
                rating = 4.1f,
                category = "Burger",
                imageUrl = "https://images.unsplash.com/photo-1525059696034-4967a729002e?w=400",
                isFavorite = false
            )
        )
    }
}
