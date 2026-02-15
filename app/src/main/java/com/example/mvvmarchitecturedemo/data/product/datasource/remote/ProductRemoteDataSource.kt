package com.example.mvvmarchitecturedemo.data.product.datasource.remote

import com.example.mvvmarchitecturedemo.data.product.model.remote.RemoteProduct
import com.example.mvvmarchitecturedemo.network.Network


class ProductRemoteDataSource {

    private val productService: ProductService =
        Network.productService

    suspend fun getAllProducts() : List<RemoteProduct> {
        val response = productService.getAllProducts()
        val products = response.products
        return products
    }
}