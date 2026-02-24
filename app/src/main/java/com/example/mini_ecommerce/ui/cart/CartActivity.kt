package com.example.mini_ecommerce.ui.cart

import android.os.Bundle
import com.example.mini_ecommerce.utils.CartManager

class CartActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        val totalText = findViewById<TextView>(R.id.totalText)

        totalText.text = "Total: $${CartManager.getTotalPrice()}"
    }
}