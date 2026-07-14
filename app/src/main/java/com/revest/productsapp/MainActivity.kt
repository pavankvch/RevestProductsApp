package com.revest.productsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.revest.productsapp.feature.products.presentation.product_detail.ProductDetailScreen
import com.revest.productsapp.feature.products.presentation.product_detail.ProductDetailViewModel
import com.revest.productsapp.feature.products.presentation.product_list.ProductListScreen
import com.revest.productsapp.ui.theme.RevestProductsAppTheme
import org.koin.androidx.compose.koinViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RevestProductsAppTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    // Sharing the detailViewModel instance between screens to easily pass the Product object
    val detailViewModel: ProductDetailViewModel = koinViewModel()

    NavHost(navController = navController, startDestination = "product_list") {
        composable("product_list") {
            ProductListScreen(
                onProductClick = { product ->
                    detailViewModel.setProduct(product)
                    navController.navigate("product_detail")
                }
            )
        }
        composable("product_detail") {
            ProductDetailScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                viewModel = detailViewModel
            )
        }
    }
}
