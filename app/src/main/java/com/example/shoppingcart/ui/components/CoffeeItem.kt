package com.example.shoppingcart.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp

@Composable
fun CoffeeItem(
    coffeeCount:Int,
    onCoffeeCountChange: (Int) -> Unit
) {

    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        Text("Coffee - 5.00 €")

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Button(
                onClick = {
                    if (coffeeCount > 0) {
                        onCoffeeCountChange( coffeeCount-1)
                    }
                }
            ) {
                Text("-")
            }

            Text("$coffeeCount")

            Button(
                onClick = {
                    onCoffeeCountChange( coffeeCount+1)
                }
            ) {
                Text("+")
            }
        }
    }
}