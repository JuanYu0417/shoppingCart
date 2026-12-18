package com.example.shoppingcart.viewmodel

data class CartUiState(
    val coffeeCount: Int = 0,
    val milkCount: Int = 0,
    val deliveryMethod: String = "Pickup",
    val deliveryPrice: Double = 0.0,
    val totalPrice: Double = 0.0
) {
    val subtotal: Double
        get() = coffeeCount * 5.00 + milkCount * 1.50
}