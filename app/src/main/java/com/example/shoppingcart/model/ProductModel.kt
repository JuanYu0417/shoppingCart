package com.example.shoppingcart.model

class ProductModel {

    suspend fun getProducts(): List<Product> {
        return RetrofitClient.api.getProducts()
    }
}