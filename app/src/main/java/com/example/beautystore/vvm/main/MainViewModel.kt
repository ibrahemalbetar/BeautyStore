package com.example.beautystore.vvm.main

import android.content.Context
import android.content.Intent
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import com.example.beautystore.data.repositories.ProductsRepository

class MainViewModel(mainRepository: ProductsRepository) : ViewModel() {

    val productsList = mainRepository.getAllProducts().asLiveData()

    fun shareProduct(context: Context, productUrl: String) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, productUrl)
        }
        val chooser = Intent.createChooser(intent, "Share Product")
        context.startActivity(chooser)
    }
}