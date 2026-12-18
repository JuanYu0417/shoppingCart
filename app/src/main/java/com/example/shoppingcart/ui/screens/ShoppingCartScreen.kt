package com.example.shoppingcart.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.shoppingcart.ui.components.CalculateTotal
import com.example.shoppingcart.ui.components.CoffeeItem
import com.example.shoppingcart.ui.components.DeliverySelector
import com.example.shoppingcart.ui.components.MilkItem

@Composable
fun ShoppingCartScreen(navController: NavController) {
    var coffeeCount by rememberSaveable {
        mutableIntStateOf(0)
    }

    var milkCount by rememberSaveable {
        mutableIntStateOf(0)
    }

    var deliveryPrice by rememberSaveable {
        mutableDoubleStateOf(0.00)
    }

    var totalPrice by rememberSaveable {
        mutableDoubleStateOf(0.00)
    }

    val subtotal = coffeeCount * 5.00 + milkCount * 1.50


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text("Shopping Cart")

        CoffeeItem(
            coffeeCount = coffeeCount,
            onCoffeeCountChange = { newCount ->
                coffeeCount = newCount
            } )
        MilkItem(
            milkCount = milkCount,
            onMilkCountChange = { newCount ->
                milkCount = newCount
            }
        )
        Text(
            text = "Subtotal: %.2f €".format(subtotal)
        )

        Button(
            onClick = {
                coffeeCount = 0
                milkCount = 0
            }
        ) {
            Text("Clear Cart")
        }

        DeliverySelector(
            onDeliveryPriceChange = { price ->
                deliveryPrice = price
            }
        )
        Text(
            text = "Delivery Price: %.2f €".format(deliveryPrice)
        )

        CalculateTotal(
            subtotal = subtotal,
            deliveryPrice = deliveryPrice,
            onTotalCalculated = { total ->
                totalPrice = total
            }
        )
        Text(
            text = "Total Price: %.2f €".format(totalPrice)
        )

        Button(
            onClick = {
                navController.navigate("cart/$totalPrice")
            }
        ) {
            Text("View shopping cart")
        }

    }
}