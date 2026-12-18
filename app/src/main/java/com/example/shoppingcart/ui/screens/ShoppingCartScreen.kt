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
fun ShoppingCartScreen(
    navController: NavController,
    coffeeCount: Int,
    milkCount: Int,
    totalPrice: Double,
    onTotalPriceChange: (Double) -> Unit,
    onCoffeeCountChange: (Int) -> Unit,
    onMilkCountChange: (Int) -> Unit,
    ) {

    var deliveryPrice by rememberSaveable {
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
            onCoffeeCountChange = onCoffeeCountChange)
        MilkItem(
            milkCount = milkCount,
            onMilkCountChange = onMilkCountChange
        )
        Text(
            text = "Subtotal: %.2f €".format(subtotal)
        )

        Button(
            onClick = {
                onCoffeeCountChange(0)
                onMilkCountChange(0)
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
                onTotalPriceChange(total)
            }
        )
        Text(
            text = "Total Price: %.2f €".format(totalPrice)
        )

        Button(
            onClick = {
                navController.navigate("cart")
            }
        ) {
            Text("View shopping cart")
        }

    }
}