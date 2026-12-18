package com.example.shoppingcart.navigation


import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.shoppingcart.ui.screens.CartScreen
import com.example.shoppingcart.ui.screens.ShoppingCartScreen
import com.example.shoppingcart.viewmodel.ShoppingCartViewModel

@Composable
fun ShoppingCartApp() {

    val navController = rememberNavController()
    val cartViewModel: ShoppingCartViewModel = viewModel()
    val uiState = cartViewModel.uiState

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable(route = "home") {
            ShoppingCartScreen(
                navController = navController,
                coffeeCount = uiState.coffeeCount,
                milkCount = uiState.milkCount,
                // Backend data
                products = uiState.products,
                isLoading = uiState.isLoading,
                errorMessage = uiState.errorMessage,
                onLoadProducts = { cartViewModel.loadProducts() },
                onCoffeeCountChange = { cartViewModel.updateCoffeeCount(it) },
                onMilkCountChange = { cartViewModel.updateMilkCount(it) },
                totalPrice = uiState.totalPrice,
                deliveryMethod = uiState.deliveryMethod,
                deliveryPrice = uiState.deliveryPrice,
                onDeliveryChange = { cartViewModel.updateDeliveryMethod(it) },
                onCalculateTotal = { cartViewModel.calculateTotal() }
            )
        }
        composable(
            route = "cart"
        ) {
            CartScreen(
                navController = navController,
                coffeeCount = uiState.coffeeCount,
                milkCount = uiState.milkCount,
                onCoffeeCountChange = { cartViewModel.updateCoffeeCount(it) },
                onMilkCountChange = { cartViewModel.updateMilkCount(it) }
            )
        }
    }
}