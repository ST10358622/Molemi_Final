package com.example.molemiapplication2.models

data class Order(
    val id: Int,
    val produceName: String,
    val quantity: Int,
    val buyerName: String,
    val status: String // e.g., "Pending", "Completed"
)
