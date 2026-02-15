package com.example.mvvmarchitecturedemo

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.mvvmarchitecturedemo.ui.allproducts.AllProductsActivity
import com.example.mvvmarchitecturedemo.ui.favproducts.FavProductsActivity
import com.example.mvvmarchitecturedemo.ui.home.MainScreen
import com.example.mvvmarchitecturedemo.ui.theme.MVVMArchitectureDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MVVMArchitectureDemoTheme {
                MainScreen(
                    onAllProductsClick = {
                        startActivity(Intent(this, AllProductsActivity::class.java))
                    },
                    onFavProductsClick = {
                        startActivity(Intent(this, FavProductsActivity::class.java))
                    },
                    onExitClick = {
                        finish()
                    }
                )
            }
        }
    }
}