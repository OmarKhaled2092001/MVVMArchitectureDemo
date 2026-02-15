package com.example.mvvmarchitecturedemo.data.product.datasource.local

import android.content.Context
import androidx.lifecycle.LiveData
import com.example.mvvmarchitecturedemo.data.product.model.local.LocalProduct
import com.example.mvvmarchitecturedemo.db.AppDatabase

class ProductLocalDataSource(context: Context) {

    private val productDAO: ProductDAO =
        AppDatabase.getInstance(context).productDAO()

    suspend fun insertProduct(localProduct: LocalProduct) {
        productDAO.insertProduct(localProduct)
    }

    fun getFavProducts(): LiveData<List<LocalProduct>> {
        return productDAO.getFavProducts()
    }

    suspend fun deleteProduct(localProduct: LocalProduct) {
        productDAO.deleteProduct(localProduct)
    }
}