package com.example.beautystore.data.services

import com.example.beautystore.data.model.ProductsResp
import retrofit2.http.GET

interface ApiService {
    @GET("api/v1/products.json")
    suspend fun getAllProducts(): ProductsResp
}