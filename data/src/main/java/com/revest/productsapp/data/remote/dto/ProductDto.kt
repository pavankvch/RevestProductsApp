package com.revest.productsapp.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class ProductResponseDto(
    val products: List<ProductDto>,
    val total: Int,
    val skip: Int,
    val limit: Int
)

@Serializable
data class ProductDto(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val rating: Double,
    val brand: String? = null,
    val category: String,
    val thumbnail: String,
    val images: List<String>
)

@Serializable
data class CategoryDto(
    val slug: String,
    val name: String,
    val url: String
)
