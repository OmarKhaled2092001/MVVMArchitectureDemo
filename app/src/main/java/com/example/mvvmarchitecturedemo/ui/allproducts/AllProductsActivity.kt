package com.example.mvvmarchitecturedemo.ui.allproducts

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.mvvmarchitecturedemo.data.product.datasource.local.ProductLocalDataSource
import com.example.mvvmarchitecturedemo.data.product.datasource.remote.ProductRemoteDataSource
import com.example.mvvmarchitecturedemo.data.product.repo.ProductsRepository
import com.example.mvvmarchitecturedemo.ui.allproducts.screen.AllProductsScreen
import com.example.mvvmarchitecturedemo.ui.allproducts.viewmodel.AllProductsViewModel
import com.example.mvvmarchitecturedemo.ui.allproducts.viewmodel.AllProductsViewModelFactory
import com.example.mvvmarchitecturedemo.ui.theme.MVVMArchitectureDemoTheme

class AllProductsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val factory = AllProductsViewModelFactory(
            ProductsRepository(
                ProductRemoteDataSource(),
                ProductLocalDataSource(this)
            )
        )

        val viewModel: AllProductsViewModel =
            ViewModelProvider(this, factory).get(AllProductsViewModel::class.java)

        setContent {
            MVVMArchitectureDemoTheme {
                AllProductsScreen(viewModel)
            }
        }
    }
}
