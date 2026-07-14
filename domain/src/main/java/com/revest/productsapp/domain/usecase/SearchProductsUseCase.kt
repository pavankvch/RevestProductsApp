package com.revest.productsapp.domain.usecase

import com.revest.productsapp.domain.model.Product
import com.revest.productsapp.domain.repository.ProductRepository

class SearchProductsUseCase(private val repository: ProductRepository) {
    suspend operator fun invoke(query: String): Result<List<Product>> = repository.searchProducts(query)
}
