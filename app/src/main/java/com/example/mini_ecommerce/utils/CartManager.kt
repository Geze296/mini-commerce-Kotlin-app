package com.example.mini_ecommerce.utils

import com.example.mini_ecommerce.data.model.CartItem

object CartManager {

        val cartItems = mutableListOf<CartItem>()

        fun addToCart(product: Product) {
            val existing = cartItems.find { it.product.id == product.id }
            if (existing != null) {
                existing.quantity++
            } else {
                cartItems.add(CartItem(product, 1))
            }
        }

        fun getTotalPrice(): Double {
            return cartItems.sumOf { it.product.price * it.quantity }
        }

        fun clearCart() {
            cartItems.clear()
        }
    }
