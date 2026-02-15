package com.example.mvvmarchitecturedemo.network

import com.example.mvvmarchitecturedemo.data.product.datasource.remote.ProductService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object Network {

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://dummyjson.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val productService: ProductService =
        retrofit.create(ProductService::class.java)
}
