package com.example.projetkotlin.Retrofit

import retrofit2.http.GET
import retrofit2.http.Path


interface FakeStoreApi {
    @GET("products")
    suspend fun getProducts(): List<RemoteProduct>

    @GET("products/{id}")
    suspend fun getProductById(@Path("id") id: Int): RemoteProduct
}
