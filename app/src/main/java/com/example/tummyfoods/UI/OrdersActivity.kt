package com.example.tummyfoods.UI

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tummyfoods.R
import com.example.tummyfoods.other.items.OrderAdapter
import com.example.tummyfoods.other.details.Order
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton

class OrdersActivity : AppCompatActivity() {

    private lateinit var btnNotifications: ImageButton
    private lateinit var tabOngoing: TextView
    private lateinit var tabCompleted: TextView
    private lateinit var tabCancelled: TextView
    private lateinit var rvRecentOrders: RecyclerView
    private lateinit var bottomNav: BottomNavigationView
    private lateinit var btnTrackOrder: MaterialButton
    private lateinit var btnCancelOrder: MaterialButton
    private lateinit var btnStartShopping: MaterialButton

    private lateinit var activeOrderSection: LinearLayout
    private lateinit var emptyOrdersSection: LinearLayout
    
    private lateinit var orderAdapter: OrderAdapter
    private var currentTab = "ongoing"
    private var allOrders = mutableListOf<Order>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_orders)

        initializeViews()
        setupRecyclerView()
        setupClickListeners()
        loadOrderData()
    }

    private fun initializeViews() {
        btnNotifications = findViewById(R.id.btnNotifications)
        tabOngoing = findViewById(R.id.tabOngoing)
        tabCompleted = findViewById(R.id.tabCompleted)
        tabCancelled = findViewById(R.id.tabCancelled)
        rvRecentOrders = findViewById(R.id.rvRecentOrders)
        bottomNav = findViewById(R.id.bottomNav)
        btnTrackOrder = findViewById(R.id.btnTrackOrder)
        btnCancelOrder = findViewById(R.id.btnCancelOrder)
        btnStartShopping = findViewById(R.id.btnStartShopping)
        
        activeOrderSection = findViewById(R.id.activeOrderSection)
        emptyOrdersSection = findViewById(R.id.emptyOrdersSection)
    }

    private fun setupRecyclerView() {
        orderAdapter = OrderAdapter(getFilteredOrders()) { order ->
            // Handle order click - show order details
            showOrderDetails(order)
        }
        rvRecentOrders.apply {
            layoutManager = LinearLayoutManager(this@OrdersActivity)
            adapter = orderAdapter
        }
    }

    private fun setupClickListeners() {
        btnNotifications.setOnClickListener {
        }

        tabOngoing.setOnClickListener {
            selectTab("ongoing")
        }

        tabCompleted.setOnClickListener {
            selectTab("completed")
        }

        tabCancelled.setOnClickListener {
            selectTab("cancelled")
        }


        btnTrackOrder.setOnClickListener {
        }

        btnCancelOrder.setOnClickListener {
        }

        btnStartShopping.setOnClickListener {
            finish()
        }

        // Bottom Navigation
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
                    true
                }
                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                else -> false
            }
        }

        bottomNav.selectedItemId = R.id.nav_orders
    }

    private fun selectTab(tab: String) {
        currentTab = tab

        resetTabs()
        when (tab) {
            "ongoing" -> {
                tabOngoing.setBackgroundResource(R.drawable.tab_selected)
                tabOngoing.setTextColor(getColor(R.color.white))
            }
            "completed" -> {
                tabCompleted.setBackgroundResource(R.drawable.tab_selected)
                tabCompleted.setTextColor(getColor(R.color.white))
            }
            "cancelled" -> {
                tabCancelled.setBackgroundResource(R.drawable.tab_selected)
                tabCancelled.setTextColor(getColor(R.color.white))
            }
        }

        val filteredOrders = getFilteredOrders()
        orderAdapter.updateOrders(filteredOrders)

        activeOrderSection.visibility = if (tab == "ongoing" && hasActiveOrder()) {
            android.view.View.VISIBLE
        } else {
            android.view.View.GONE
        }

        emptyOrdersSection.visibility = if (filteredOrders.isEmpty()) {
            android.view.View.VISIBLE
        } else {
            android.view.View.GONE
        }
    }

    private fun resetTabs() {
        tabOngoing.setBackgroundResource(R.drawable.tab_unselected)
        tabOngoing.setTextColor(getColor(R.color.white_50))
        
        tabCompleted.setBackgroundResource(R.drawable.tab_unselected)
        tabCompleted.setTextColor(getColor(R.color.white_50))
        
        tabCancelled.setBackgroundResource(R.drawable.tab_unselected)
        tabCancelled.setTextColor(getColor(R.color.white_50))
    }

    private fun getFilteredOrders(): List<Order> {
        return allOrders.filter { order ->
            when (currentTab) {
                "ongoing" -> order.status in listOf("preparing", "on_the_way")
                "completed" -> order.status == "delivered"
                "cancelled" -> order.status == "cancelled"
                else -> false
            }
        }
    }

    private fun hasActiveOrder(): Boolean {
        return allOrders.any { it.status in listOf("preparing", "on_the_way") }
    }

    private fun showOrderDetails(order: Order) {
    }

    private fun loadOrderData() {
        allOrders.addAll(getSampleOrders())
        selectTab("ongoing")
    }

    private fun getSampleOrders(): List<Order> {
        return listOf(
            Order(
                id = "TB001234",
                items = listOf("Chicken Burger", "French Fries", "Coca Cola"),
                restaurantName = "Tummy's Burger",
                totalAmount = "Rs. 2,250",
                status = "preparing",
                orderDate = "Today, 2:30 PM",
                deliveryAddress = "123 Main Street, City",
                estimatedDelivery = "30-40 mins"
            ),
            Order(
                id = "TB001233",
                items = listOf("Pepperoni Pizza", "Garlic Bread"),
                restaurantName = "Pizza Palace",
                totalAmount = "Rs. 1,800",
                status = "delivered",
                orderDate = "Yesterday, 7:15 PM",
                deliveryAddress = "123 Main Street, City",
                estimatedDelivery = "Delivered"
            ),
            Order(
                id = "TB001232",
                items = listOf("Chicken Ramen", "Gyoza"),
                restaurantName = "Noodle House",
                totalAmount = "Rs. 1,200",
                status = "delivered",
                orderDate = "Dec 26, 6:45 PM",
                deliveryAddress = "123 Main Street, City",
                estimatedDelivery = "Delivered"
            ),
            Order(
                id = "TB001231",
                items = listOf("Fish Tacos", "Nachos"),
                restaurantName = "Mexican Delight",
                totalAmount = "Rs. 1,400",
                status = "cancelled",
                orderDate = "Dec 25, 8:20 PM",
                deliveryAddress = "123 Main Street, City",
                estimatedDelivery = "Cancelled"
            ),
            Order(
                id = "TB001230",
                items = listOf("Salmon Sushi", "Miso Soup"),
                restaurantName = "Sushi Master",
                totalAmount = "Rs. 1,650",
                status = "delivered",
                orderDate = "Dec 24, 12:30 PM",
                deliveryAddress = "123 Main Street, City",
                estimatedDelivery = "Delivered"
            )
        )
    }
}
