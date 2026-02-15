package com.example.mvvmarchitecturedemo.data.product.model.remote

import com.google.gson.annotations.SerializedName

data class RemoteProduct(

    val title: String,
    val price: Double,

    @SerializedName("thumbnail")
    val image: String
)