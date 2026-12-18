package com.example.shoppingcart.viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.example.shoppingcart.model.ProductModel
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

class ShoppingCartViewModel : ViewModel() {
    private val productModel = ProductModel()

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

    fun loadProducts() {

        if (uiState.isLoading) return

        viewModelScope.launch {

            uiState = uiState.copy(
                isLoading = true,
                errorMessage = null
            )

            try {
                val products = productModel.getProducts()

                uiState = uiState.copy(
                    products = products
                )

            } catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {
                uiState = uiState.copy(
                    errorMessage = e.message ?: "Failed to load products"
                )

            } finally {
                uiState = uiState.copy(
                    isLoading = false
                )
            }
        }
    }


}
