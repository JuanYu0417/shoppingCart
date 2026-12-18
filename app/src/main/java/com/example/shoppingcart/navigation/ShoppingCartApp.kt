package com.example.shoppingcart.navigation


import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.shoppingcart.ui.screens.CartScreen
import com.example.shoppingcart.ui.screens.ShoppingCartScreen

@Composable
fun ShoppingCartApp() {

    val navController = rememberNavController()
    var coffeeCount by rememberSaveable {
        mutableIntStateOf(0)
    }

    var milkCount by rememberSaveable {
        mutableIntStateOf(0)
    }
    var totalPrice by rememberSaveable {
        mutableDoubleStateOf(0.0)
    }

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable(route = "home") {
            ShoppingCartScreen(
                navController = navController,
                coffeeCount = coffeeCount,
                milkCount = milkCount,
                totalPrice = totalPrice,
                onTotalPriceChange = { totalPrice = it },
                onCoffeeCountChange = { coffeeCount = it.coerceAtLeast(0) },
                onMilkCountChange = { milkCount = it.coerceAtLeast(0) }
            )
        }
        composable(
            route = "cart"
        ) {
            CartScreen(
                navController = navController,
                coffeeCount = coffeeCount,
                milkCount = milkCount,
                onCoffeeCountChange = { coffeeCount = it.coerceAtLeast(0) },
                onMilkCountChange = { milkCount = it.coerceAtLeast(0) }
            )
        }
    }
}