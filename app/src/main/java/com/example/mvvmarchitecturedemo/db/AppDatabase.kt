package com.example.mvvmarchitecturedemo.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.mvvmarchitecturedemo.data.product.datasource.local.ProductDAO
import com.example.mvvmarchitecturedemo.data.product.model.local.LocalProduct

@Database(entities = [LocalProduct::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    abstract fun productDAO(): ProductDAO

    companion object {

        @Volatile
        private var instance: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return instance ?: synchronized(this) {
                val tempInstance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "products_db"
                ).build()
                instance = tempInstance
                tempInstance
            }
        }
    }
}
