package com.revest.productsapp.domain.usecase

import com.revest.productsapp.domain.model.Product
import com.revest.productsapp.domain.repository.ProductRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class GetProductsUseCaseTest {

    private lateinit var getProductsUseCase: GetProductsUseCase
    private val repository: ProductRepository = mock()

    @Before
    fun setUp() {
        getProductsUseCase = GetProductsUseCase(repository)
    }

    @Test
    fun `invoke should return success when repository returns products`() = runTest {
        // Given
        val products = listOf(
            Product(
                id = 1,
                title = "Product 1",
                description = "Description 1",
                price = 10.0,
                rating = 4.5,
                brand = "Brand 1",
                category = "Category 1",
                thumbnail = "thumb1",
                images = emptyList()
            )
        )
        whenever(repository.getProducts()).thenReturn(Result.success(products))

        // When
        val result = getProductsUseCase()

        // Then
        assertTrue(result.isSuccess)
        assertEquals(products, result.getOrNull())
    }

    @Test
    fun `invoke should return failure when repository returns error`() = runTest {
        // Given
        val exception = Exception("Network Error")
        whenever(repository.getProducts()).thenReturn(Result.failure(exception))

        // When
        val result = getProductsUseCase()

        // Then
        assertTrue(result.isFailure)
        assertEquals(exception, result.exceptionOrNull())
    }
}
