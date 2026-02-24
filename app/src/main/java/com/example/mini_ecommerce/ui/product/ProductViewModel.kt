package com.example.mini_ecommerce.ui.product

import androidx.lifecycle.ViewModel
import com.example.mini_ecommerce.data.repository.ProductRepository

class ProductViewModel : ViewModel(){
    private val repository = ProductRepository()
    val products = repository.getProducts()


}