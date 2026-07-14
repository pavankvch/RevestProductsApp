package com.revest.productsapp.feature.products.presentation.product_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.revest.productsapp.domain.model.Product
import com.revest.productsapp.domain.usecase.GetCategoriesUseCase
import com.revest.productsapp.domain.usecase.GetProductsByCategoryUseCase
import com.revest.productsapp.domain.usecase.GetProductsUseCase
import com.revest.productsapp.domain.usecase.SearchProductsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ProductListState(
    val products: List<Product> = emptyList(),
    val categories: List<String> = emptyList(),
    val selectedCategory: String? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val searchQuery: String = ""
)

class ProductListViewModel(
    private val getProductsUseCase: GetProductsUseCase,
    private val searchProductsUseCase: SearchProductsUseCase,
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val getProductsByCategoryUseCase: GetProductsByCategoryUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(ProductListState())
    val state = _state.asStateFlow()

    init {
        loadProducts()
        loadCategories()
    }

    fun loadProducts() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            getProductsUseCase()
                .onSuccess { products ->
                    _state.update { it.copy(products = products, isLoading = false) }
                }
                .onFailure { error ->
                    _state.update { it.copy(error = error.message, isLoading = false) }
                }
        }
    }

    fun loadCategories() {
        viewModelScope.launch {
            getCategoriesUseCase()
                .onSuccess { categories ->
                    _state.update { it.copy(categories = listOf("All") + categories) }
                }
        }
    }

    fun onSearchQueryChange(query: String) {
        _state.update { it.copy(searchQuery = query) }
        if (query.isBlank()) {
            loadProducts()
            return
        }
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            searchProductsUseCase(query)
                .onSuccess { products ->
                    _state.update { it.copy(products = products, isLoading = false) }
                }
                .onFailure { error ->
                    _state.update { it.copy(error = error.message, isLoading = false) }
                }
        }
    }

    fun onCategorySelect(category: String) {
        _state.update { it.copy(selectedCategory = if (category == "All") null else category) }
        if (category == "All") {
            loadProducts()
        } else {
            viewModelScope.launch {
                _state.update { it.copy(isLoading = true) }
                getProductsByCategoryUseCase(category)
                    .onSuccess { products ->
                        _state.update { it.copy(products = products, isLoading = false) }
                    }
                    .onFailure { error ->
                        _state.update { it.copy(error = error.message, isLoading = false) }
                    }
            }
        }
    }
}
