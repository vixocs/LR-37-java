package com.example.a32_rpmy

data class Drink(
    val id: Long,
    val name: String,
    val description: String,
    val imageUrl: String,
    val price: Double,
)

data class Dish(
    val id: Long,
    val name: String,
    val description: String,
    val imageUrl: String,
    val price: Double,
)

data class Establishment(
    val id: Long,
    val name: String,
    val description: String,
    val imageUrl: String,
    val address: String,
    val timeWork: String
)