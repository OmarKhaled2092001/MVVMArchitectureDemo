package com.example.mvvmarchitecturedemo.data.product.datasource.local

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.mvvmarchitecturedemo.data.product.model.local.LocalProduct

@Dao
interface ProductDAO {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertProduct(localProduct: LocalProduct)

    @Query("SELECT * FROM products")
    fun getFavProducts(): LiveData<List<LocalProduct>>

    @Delete
    suspend fun deleteProduct(localProduct: LocalProduct)
}