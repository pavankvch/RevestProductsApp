package com.revest.productsapp.di

import com.revest.productsapp.data.remote.ProductApiService
import com.revest.productsapp.data.remote.repository.ProductRepositoryImpl
import com.revest.productsapp.domain.repository.ProductRepository
import com.revest.productsapp.domain.usecase.*
import com.revest.productsapp.feature.products.presentation.product_list.ProductListViewModel
import com.revest.productsapp.feature.products.presentation.product_detail.ProductDetailViewModel
import io.ktor.client.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val appModule = module {
    single {
        HttpClient {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    prettyPrint = true
                    isLenient = true
                })
            }
        }
    }

    singleOf(::ProductApiService)
    singleOf(::ProductRepositoryImpl) bind ProductRepository::class

    // Use Cases
    factoryOf(::GetProductsUseCase)
    factoryOf(::SearchProductsUseCase)
    factoryOf(::GetCategoriesUseCase)
    factoryOf(::GetProductsByCategoryUseCase)

    // ViewModels
    viewModelOf(::ProductListViewModel)
    viewModelOf(::ProductDetailViewModel)
}
