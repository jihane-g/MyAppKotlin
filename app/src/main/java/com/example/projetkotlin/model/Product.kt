package com.example.projetkotlin.model

data class Product(
    val title: String,
    val titleCart: String,
    val price: Double,
    val image: Int,
    val recommend: String,
    val description: String,
    val id: Int
)