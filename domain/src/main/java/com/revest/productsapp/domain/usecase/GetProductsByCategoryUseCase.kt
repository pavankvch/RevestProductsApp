package com.revest.productsapp.domain.usecase

import com.revest.productsapp.domain.model.Product
import com.revest.productsapp.domain.repository.ProductRepository

class GetProductsByCategoryUseCase(private val repository: ProductRepository) {
    suspend operator fun invoke(category: String): Result<List<Product>> = repository.getProductsByCategory(category)
}
