package com.example.mvvmarchitecturedemo.data.product.model.remote

import com.google.gson.annotations.SerializedName

data class ProductResponse(

    @SerializedName("products")
    val products: List<RemoteProduct>
)