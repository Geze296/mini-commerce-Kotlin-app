package com.example.mini_ecommerce.ui.detail

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.mini_ecommerce.data.repository.ProductRepository

class ProductDetailActivity : app.AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_detail)

        val productId = intent.getIntExtra("PRODUCT_ID", -1)
        val product = ProductRepository().getProducts()
            .find { it.id == productId }

        findViewById<TextView>(R.id.detailName).text = product?.name
        findViewById<TextView>(R.id.detailPrice).text = "$${product?.price}"
        findViewById<TextView>(R.id.detailDescription).text = product?.description

        findViewById<Button>(R.id.addToCartButton).setOnClickListener {
            product?.let { CartManager.addToCart(it) }
            finish()
        }
    }
}