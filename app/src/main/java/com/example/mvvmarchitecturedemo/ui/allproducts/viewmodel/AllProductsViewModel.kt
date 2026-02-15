package com.example.mvvmarchitecturedemo.ui.allproducts.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mvvmarchitecturedemo.data.product.model.local.LocalProduct
import com.example.mvvmarchitecturedemo.data.product.model.remote.RemoteProduct
import com.example.mvvmarchitecturedemo.data.product.repo.ProductsRepository
import kotlinx.coroutines.launch

class AllProductsViewModel(private val repo: ProductsRepository) : ViewModel() {

    private val _products: MutableLiveData<List<RemoteProduct>> = MutableLiveData()
    val products: LiveData<List<RemoteProduct>> = _products

    private val _message: MutableLiveData<String> = MutableLiveData("")
    val message: LiveData<String> = _message


    init {
        getAllProducts()
    }

    fun getAllProducts() {
        viewModelScope.launch {
            try {
                _products.value = repo.getAllProducts()
            } catch (e: Exception) {
                _message.value = e.message ?: "Unknown error"
            }
        }
    }

    fun addProductToFavorites(remoteProduct: RemoteProduct) {
        viewModelScope.launch {
            val localProduct = LocalProduct(
                title = remoteProduct.title,
                price = remoteProduct.price,
                image = remoteProduct.image
            )
            repo.insertProduct(localProduct)
            _message.value = "${remoteProduct.title} added to favorites"
        }
    }
}