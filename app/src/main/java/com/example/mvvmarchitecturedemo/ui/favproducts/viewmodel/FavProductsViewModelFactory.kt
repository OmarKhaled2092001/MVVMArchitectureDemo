package com.example.mvvmarchitecturedemo.ui.favproducts.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.mvvmarchitecturedemo.data.product.repo.ProductsRepository

class FavProductsViewModelFactory(private val repo: ProductsRepository) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(FavProductsViewModel::class.java)) {
            FavProductsViewModel(repo) as T
        } else {
            throw IllegalArgumentException("ViewModel Class not found")
        }
    }
}
