package com.example.projetkotlin.Repository

import com.example.projetkotlin.R
import com.example.projetkotlin.model.Product
import kotlinx.coroutines.delay

class ProductRepositoryImpl : ProductRepository {

    private val products = listOf(
        Product(
            id = 1,
            title = "Dr. Elsey's Ultra Unscented Clumping Clay Cat Litter 18 lb Bag",
            titleCart = "Ultra litter",
            price = 150.0,
            image = R.drawable.ultra,
            recommend = "88% of customers recommend this",
            description = "Premium unscented litter offering strong clumping and ultra-effective odor control. Its 100% natural clay formula minimizes dust for a clean and healthy environment. Ideal for multi-cat households and for anyone looking for a high-performance, long-lasting, and easy-to-clean litter.",
        ),
        Product(
            id = 2,
            title = "Petstages Tower of Tracks Cat Toy",
            titleCart = "Cat toy",
            price = 80.0,
            image = R.drawable.toy,
            recommend = "69% of customers recommend this",
            description = "An interactive toy designed to stimulate your cat’s hunting instinct and keep them entertained for hours. The colorful balls spin quickly across three levels, capturing attention and encouraging physical activity. Perfect for energetic cats who enjoy playing alone or with their humans.",
        ),
        Product(
            id = 3,
            title = "Greenies Feline Adult Dental Cat Treats",
            titleCart = "Greenies",
            price = 250.0,
            image = R.drawable.green,
            recommend = "95% of customers recommend this",
            description = "Tasty dental treats that help reduce plaque and tartar thanks to their crunchy texture. Enriched with essential nutrients, they promote fresh breath and good daily oral hygiene. Ideal for adult cats of all breeds.",
        ),
        Product(
            id = 4,
            title = "Cat's Pride Lightweight Multi-Cat Clumping Litte",
            titleCart = "Cat litter",
            price = 212.0,
            image = R.drawable.milk,
            recommend = "78% of customers recommend this",
            description = "Ultra-light litter specially designed for multi-cat households. Its clumping formula forms solid, easy-to-remove clusters while effectively neutralizing odors. Convenient to carry, clean, and durable for everyday use.",
        ),
        Product(
            id = 5,
            title = "Cat Nail Clippers by Pet Republique",
            titleCart = "Cat nail",
            price = 100.0,
            image = R.drawable.nails,
            recommend = "99% of customers recommend this",
            description = "Professional nail clipper designed for precise and safe trimming. Its ergonomic grip and stainless steel blades ensure simple and comfortable grooming. Perfect for keeping your cat’s claws clean, short, and risk-free.",
        )
    )
    override suspend fun getProducts(): List<Product> {
        delay(500)
        return products
    }

    override suspend fun getProduct(id: Int): Product? {
        return products.find { it.id == id }
    }
}