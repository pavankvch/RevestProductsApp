package com.revest.productsapp.domain.usecase

import com.revest.productsapp.domain.repository.ProductRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class GetCategoriesUseCaseTest {

    private lateinit var getCategoriesUseCase: GetCategoriesUseCase
    private val repository: ProductRepository = mock()

    @Before
    fun setUp() {
        getCategoriesUseCase = GetCategoriesUseCase(repository)
    }

    @Test
    fun `invoke should return success when repository returns categories`() = runTest {
        // Given
        val categories = listOf("electronics", "jewelery")
        whenever(repository.getCategories()).thenReturn(Result.success(categories))

        // When
        val result = getCategoriesUseCase()

        // Then
        assertTrue(result.isSuccess)
        assertEquals(categories, result.getOrNull())
    }

    @Test
    fun `invoke should return failure when repository returns error`() = runTest {
        // Given
        val exception = Exception("Network Error")
        whenever(repository.getCategories()).thenReturn(Result.failure(exception))

        // When
        val result = getCategoriesUseCase()

        // Then
        assertTrue(result.isFailure)
        assertEquals(exception, result.exceptionOrNull())
    }
}
