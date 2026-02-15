package com.example.mvvmarchitecturedemo.ui.favproducts.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mvvmarchitecturedemo.data.product.model.local.LocalProduct
import com.example.mvvmarchitecturedemo.data.product.repo.ProductsRepository
import kotlinx.coroutines.launch

class FavProductsViewModel(private val repo: ProductsRepository) : ViewModel() {

    val favProducts: LiveData<List<LocalProduct>> = repo.getFavProducts()

    private val _message: MutableLiveData<String> = MutableLiveData("")
    val message: LiveData<String> = _message

    fun deleteProduct(localProduct: LocalProduct) {
        viewModelScope.launch {
            repo.deleteProduct(localProduct)
            _message.value = "${localProduct.title} removed from favorites"
        }
    }
}
