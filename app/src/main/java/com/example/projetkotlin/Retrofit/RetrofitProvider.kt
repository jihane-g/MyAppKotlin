package com.example.projetkotlin.Retrofit

import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

object RetrofitProvider {
    private const val BASE = "https://fakestoreapi.com/"

    val api: FakeStoreApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE)
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
            .create(FakeStoreApi::class.java)
    }

}