package com.example.beautystore.data.repositories

import androidx.room.withTransaction
import com.example.beautystore.data.dao.ProductsDao
import com.example.beautystore.data.db.AppDatabase
import com.example.beautystore.data.services.ApiService
import com.example.beautystore.utils.dataSourceSelector

class ProductsRepository(
    private val apiServices: ApiService,
    private val database: AppDatabase,
    private val dao: ProductsDao
) {
    fun getAllProducts() = dataSourceSelector(
        query = {
            dao.getAllProducts()
        },
        fetch = {
            apiServices.getAllProducts()
        },
        saveFetchResult = { product ->
            database.withTransaction {
                dao.deleteAllProducts()
                product.let { dao.insertProducts(it) }
            }
        }
    )
}