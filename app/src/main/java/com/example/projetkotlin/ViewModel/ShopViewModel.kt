package com.example.projetkotlin.ViewModel

import android.Manifest
import android.content.Context
import androidx.annotation.RequiresPermission
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetkotlin.Notification.NotificationHelper
import com.example.projetkotlin.Repository.ProductRepository
import com.example.projetkotlin.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ShopViewModel(
    private val repository: ProductRepository
) : ViewModel() {

    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products

    private val _cart = MutableStateFlow<List<Product>>(emptyList())
    val cart: StateFlow<List<Product>> = _cart

    init {
        loadProducts()
    }

    fun loadProducts() {
        viewModelScope.launch {
            _products.value = repository.getProducts()
        }
    }

    fun getProductById(id: Int): Product? {
        return _products.value.find { it.id == id }
    }

    fun addToCart(product: Product) {
        val currentList = _cart.value.toMutableList()
        currentList.add(product)
        _cart.value = currentList
    }

    fun removeFromCart(product: Product) {
        val currentList = _cart.value.toMutableList()
        currentList.remove(product)
        _cart.value = currentList
    }
    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    fun addToCart(product: Product, context: Context) {
        val currentList = _cart.value.toMutableList()
        currentList.add(product)
        _cart.value = currentList

        NotificationHelper.showNotification(
            context,
            "Produit ajouté",
            "${product.title} ajouté au panier"
        )
    }


}