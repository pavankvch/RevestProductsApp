package com.revest.productsapp.domain.usecase

import com.revest.productsapp.domain.model.Product
import com.revest.productsapp.domain.repository.ProductRepository

class GetProductsUseCase(private val repository: ProductRepository) {
    suspend operator fun invoke(): Result<List<Product>> = repository.getProducts()
}
