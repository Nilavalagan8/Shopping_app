package com.example.shoppingusingkmp.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.shoppingusingkmp.data.repository.ProductRepository

class ShopViewModelFactory(
    private val productRepository: ProductRepository
): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        println("Login-- shopviewfactory")
        return ShopViewModel(productRepository) as T
    }
}