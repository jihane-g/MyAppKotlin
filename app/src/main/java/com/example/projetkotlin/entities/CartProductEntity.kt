package com.example.projetkotlin.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_products")
data class CartProductEntity(
    @PrimaryKey(autoGenerate = true) val pk: Long = 0,
    val productId: Int,
    val title: String,
    val price: Double,
    val imageUrl: String,
    val quantity: Int = 1,
    val addedAt: Long = System.currentTimeMillis()
)
