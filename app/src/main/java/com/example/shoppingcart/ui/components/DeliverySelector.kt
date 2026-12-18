package com.example.shoppingcart.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun DeliverySelector(onDeliveryPriceChange: (Double) -> Unit) {

    var expanded by remember {
        mutableStateOf(false)
    }

    var selectedDelivery by remember {
        mutableStateOf("Pickup")
    }

    val deliveryOptions = listOf(
        "Pickup",
        "Standard Delivery",
        "Express Delivery"
    )

    Column {

        Text("Delivery Method")

        Button(
            onClick = {
                expanded = true
            }
        ) {
            Text(selectedDelivery)
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = {
                expanded = false
            }
        ) {

            deliveryOptions.forEach { option ->

                DropdownMenuItem(
                    text = {
                        Text(option)
                    },
                    onClick = {
                        selectedDelivery = option
                        expanded = false
                        val price = when (option) {
                            "Pickup" -> 0.00
                            "Standard Delivery" -> 4.90
                            "Express Delivery" -> 9.90
                            else -> 0.00
                        }

                        onDeliveryPriceChange(price)
                    }
                )
            }
        }
    }
}