package com.example.shoppingcart.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import com.example.shoppingcart.model.Product
import com.example.shoppingcart.ui.components.CalculateTotal
import com.example.shoppingcart.ui.components.CoffeeItem
import com.example.shoppingcart.ui.components.DeliverySelector
import com.example.shoppingcart.ui.components.MilkItem
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import com.example.shoppingcart.ui.components.ProductCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShoppingCartScreen(
    navController: NavController,
    coffeeCount: Int,
    milkCount: Int,
    // Backend data
    products: List<Product>,
    isLoading: Boolean,
    errorMessage: String?,
    onLoadProducts: () -> Unit,
    totalPrice: Double,
    deliveryMethod: String,
    deliveryPrice: Double,
    onDeliveryChange: (String) -> Unit,
    onCalculateTotal: () -> Unit,
    onCoffeeCountChange: (Int) -> Unit,
    onMilkCountChange: (Int) -> Unit,
    ) {

    val subtotal = coffeeCount * 5.00 + milkCount * 1.50


    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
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
            selectedDelivery = deliveryMethod,
            onDeliveryChange = onDeliveryChange
        )
        Text(
            text = "Delivery Price: %.2f €".format(deliveryPrice)
        )

        CalculateTotal(
            subtotal = subtotal,
            deliveryPrice = deliveryPrice,
            onTotalCalculated = { total ->
                onCalculateTotal()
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
        // Backend Products

        Text("Online Products")

        Button(
            onClick = onLoadProducts,
            enabled = !isLoading
        ) {
            Text("Load Products")
        }

        Text("Products: ${products.size}")

// Show network errors
        if (errorMessage != null) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error
            )
        }

// Loading indicator for the first request
        if (isLoading && products.isEmpty()) {

            CircularProgressIndicator()

        } else {

            PullToRefreshBox(
                isRefreshing = isLoading,
                onRefresh = onLoadProducts,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            ) {

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    items(
                        items = products,
                        key = { product -> product.id }
                    ) { product ->

                        ProductCard(
                            product = product
                        )
                    }
                }
            }
        }

    }
}