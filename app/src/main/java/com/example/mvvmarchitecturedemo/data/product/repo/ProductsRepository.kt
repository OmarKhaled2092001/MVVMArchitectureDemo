package com.example.mvvmarchitecturedemo.data.product.repo

import androidx.lifecycle.LiveData
import com.example.mvvmarchitecturedemo.data.product.datasource.local.ProductLocalDataSource
import com.example.mvvmarchitecturedemo.data.product.datasource.remote.ProductRemoteDataSource
import com.example.mvvmarchitecturedemo.data.product.model.local.LocalProduct
import com.example.mvvmarchitecturedemo.data.product.model.remote.RemoteProduct

class ProductsRepository(
    private val remoteDataSource: ProductRemoteDataSource,
    private val localDataSource: ProductLocalDataSource
) {

    suspend fun getAllProducts(): List<RemoteProduct> {
        return remoteDataSource.getAllProducts()
    }

    suspend fun insertProduct(localProduct: LocalProduct) {
        localDataSource.insertProduct(localProduct)
    }

    fun getFavProducts(): LiveData<List<LocalProduct>> {
        return localDataSource.getFavProducts()
    }

    suspend fun deleteProduct(localProduct: LocalProduct) {
        localDataSource.deleteProduct(localProduct)
    }
}
