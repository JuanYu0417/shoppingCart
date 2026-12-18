package com.example.shoppingcart.viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class ShoppingCartViewModel : ViewModel() {

    var uiState by mutableStateOf(CartUiState())
        private set

    fun updateCoffeeCount(count: Int) {
        uiState = uiState.copy(
            coffeeCount = count.coerceAtLeast(0)
        )
    }

    fun updateMilkCount(count: Int) {
        uiState = uiState.copy(
            milkCount = count.coerceAtLeast(0)
        )
    }

    fun updateDeliveryMethod(method: String) {

        val price = when (method) {
            "Pickup" -> 0.00
            "Standard Delivery" -> 4.90
            "Express Delivery" -> 9.90
            else -> return
        }

        uiState = uiState.copy(
            deliveryMethod = method,
            deliveryPrice = price
        )
    }

    fun calculateTotal() {
        uiState = uiState.copy(
            totalPrice = uiState.subtotal + uiState.deliveryPrice
        )
    }

    fun clearCart() {
        uiState = uiState.copy(
            coffeeCount = 0,
            milkCount = 0
        )
    }
}
