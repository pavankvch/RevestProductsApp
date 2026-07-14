package com.revest.productsapp.feature.products.presentation.product_detail

import androidx.lifecycle.ViewModel
import com.revest.productsapp.domain.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class ProductDetailState(
    val product: Product? = null
)

class ProductDetailViewModel : ViewModel() {
    private val _state = MutableStateFlow(ProductDetailState())
    val state = _state.asStateFlow()

    fun setProduct(product: Product) {
        _state.update { it.copy(product = product) }
    }
}
