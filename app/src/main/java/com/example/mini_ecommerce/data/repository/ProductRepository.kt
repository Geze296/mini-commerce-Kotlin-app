package com.example.mini_ecommerce.data.repository

import com.example.mini_ecommerce.data.model.Product

class ProductRepository {

    fun getProducts(): List<Product>{
        return listOf(
            Product(1, "Product 1", 10.0, "Description 1"),
            Product(2, "Product 2", 20.0, "Description 2"),
            Product(3, "Product 3", 30.0, "Description 3"),
            Product(4, "Product 4", 40.0, "Description 4"),
        )
    }
}