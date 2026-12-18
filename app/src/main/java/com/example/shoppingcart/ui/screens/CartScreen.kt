package com.example.shoppingcart.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.shoppingcart.ui.components.CoffeeItem
import com.example.shoppingcart.ui.components.MilkItem

@Composable
fun CartScreen(
    navController: NavController,
    coffeeCount: Int,
    milkCount: Int,
    onCoffeeCountChange: (Int) -> Unit,
    onMilkCountChange: (Int) -> Unit
) {
    val coffeeSubtotal = coffeeCount * 5.00
    val milkSubtotal = milkCount * 1.50

    val totalItems = coffeeCount + milkCount
    val productsSubtotal = coffeeSubtotal + milkSubtotal

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Shopping cart details")

        Text("Coffee Count: $coffeeCount")
        Text("Coffee Subtotal: %.2f €".format(coffeeSubtotal))

        Text("Milk Count: $milkCount")
        Text("Milk Subtotal: %.2f €".format(milkSubtotal))

        Text("Total Items: $totalItems")

        Text("Products Subtotal: %.2f €".format(productsSubtotal))


        Button(
            onClick = {
                navController.popBackStack()
            }
        ) {
            Text("Return to home")
        }
    }
}