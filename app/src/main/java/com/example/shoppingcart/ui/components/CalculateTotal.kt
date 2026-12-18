package com.example.shoppingcart.ui.components

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun CalculateTotal(
    subtotal: Double,
    deliveryPrice: Double,
    onTotalCalculated: (Double) -> Unit
) {
    Button(
        onClick = {
            val total = subtotal + deliveryPrice
            onTotalCalculated(total)
        }
    ) {
        Text("Calculate Total")
    }
}