package com.example.mvvmarchitecturedemo.ui.favproducts

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.mvvmarchitecturedemo.data.product.datasource.local.ProductLocalDataSource
import com.example.mvvmarchitecturedemo.data.product.datasource.remote.ProductRemoteDataSource
import com.example.mvvmarchitecturedemo.data.product.repo.ProductsRepository
import com.example.mvvmarchitecturedemo.ui.favproducts.screen.FavProductsScreen
import com.example.mvvmarchitecturedemo.ui.favproducts.viewmodel.FavProductsViewModel
import com.example.mvvmarchitecturedemo.ui.favproducts.viewmodel.FavProductsViewModelFactory
import com.example.mvvmarchitecturedemo.ui.theme.MVVMArchitectureDemoTheme

class FavProductsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val factory = FavProductsViewModelFactory(
            ProductsRepository(
                ProductRemoteDataSource(),
                ProductLocalDataSource(this)
            )
        )

        val viewModel: FavProductsViewModel =
            ViewModelProvider(this, factory).get(FavProductsViewModel::class.java)

        setContent {
            MVVMArchitectureDemoTheme {
                FavProductsScreen(viewModel)
            }
        }
    }
}
