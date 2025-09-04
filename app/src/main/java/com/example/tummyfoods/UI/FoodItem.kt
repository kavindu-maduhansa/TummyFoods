package com.example.tummyfoods.UI

data class FoodItem(
    val id: Int,
    val name: String,
    val restaurantName: String,
    val price: String,
    val rating: Float,
    val category: String,
    val imageUrl: String? = null, // URL for online images
    val imageRes: Int? = null, // Resource ID for local images
    var isFavorite: Boolean = false
)
