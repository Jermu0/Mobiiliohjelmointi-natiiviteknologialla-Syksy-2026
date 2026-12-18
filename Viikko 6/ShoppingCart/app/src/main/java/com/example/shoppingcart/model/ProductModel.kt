package com.example.shoppingcart.model

import kotlinx.coroutines.delay

class ProductModel {
    suspend fun getProduct(): List<Product> {
        delay(3000)
        return  RetrofitClient.api.getProducts()
        //listOf(
           // Product(1,"Coffee", 3.50),
           // Product(2, "Milk", 1.80))
    }
}