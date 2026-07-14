package com.revest.productsapp.domain.usecase

import com.revest.productsapp.domain.repository.ProductRepository

class GetCategoriesUseCase(private val repository: ProductRepository) {
    suspend operator fun invoke(): Result<List<String>> = repository.getCategories()
}
