package com.example.shoppingcart.navigation

import androidx.compose.runtime.Composable
import androidx.compose.material3.Text
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.shoppingcart.ui.screens.CartScreen
import com.example.shoppingcart.ui.screens.ShoppingCartScreen

@Composable
fun ShoppingCartApp() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable(route = "home") {
            ShoppingCartScreen( navController = navController)
        }
        composable(route = "cart/{totalPrice}") { backStackEntry ->

            val totalPrice = backStackEntry.arguments
                ?.getString("totalPrice")

            CartScreen(
                navController = navController,
                totalPrice = totalPrice
            )
        }
    }
}