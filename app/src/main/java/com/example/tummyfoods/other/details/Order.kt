package com.example.tummyfoods.other.details

data class Order(
    val id: String,
    val items: List<String>,
    val restaurantName: String,
    val totalAmount: String,
    val status: String,
    val orderDate: String,
    val deliveryAddress: String,
    val estimatedDelivery: String
)
