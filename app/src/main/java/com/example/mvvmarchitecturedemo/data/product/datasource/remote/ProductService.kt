package com.example.mvvmarchitecturedemo.data.product.datasource.remote

import com.example.mvvmarchitecturedemo.data.product.model.remote.ProductResponse
import retrofit2.http.GET

interface ProductService {

    @GET("products")
    suspend fun getAllProducts(): ProductResponse
}