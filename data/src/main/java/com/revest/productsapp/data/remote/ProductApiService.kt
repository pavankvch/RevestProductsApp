package com.revest.productsapp.data.remote

import com.revest.productsapp.data.remote.dto.CategoryDto
import com.revest.productsapp.data.remote.dto.ProductResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class ProductApiService(private val client: HttpClient) {
    
    suspend fun getProducts(): ProductResponseDto {
        return client.get("https://dummyjson.com/products").body()
    }

    suspend fun searchProducts(query: String): ProductResponseDto {
        return client.get("https://dummyjson.com/products/search") {
            parameter("q", query)
        }.body()
    }

    suspend fun getCategories(): List<CategoryDto> {
        return client.get("https://dummyjson.com/products/categories").body()
    }

    suspend fun getProductsByCategory(category: String): ProductResponseDto {
        return client.get("https://dummyjson.com/products/category/$category").body()
    }
}
