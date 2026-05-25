package com.example.projetkotlin.Repository

import com.example.projetkotlin.model.Product

interface ProductRepository {
    suspend fun getProducts(): List<Product>
    suspend fun getProduct(id: Int): Product?
}


