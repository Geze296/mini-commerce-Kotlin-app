package com.example.mini_ecommerce.ui.product

import android.view.ViewGroup
import android.view.inputmethod.InputBinding
import androidx.recyclerview.widget.RecyclerView
import com.example.mini_ecommerce.data.model.Product

class ProductAdapter (
    private val list: List<Product>,
    private val onClick: (Product) -> Unit
): RecyclerView.Adapter<ProductAdapter.ProductViewHolder>(){
    inner class ProductViewHolder(val binding: ItemProductBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int)
            : ProductViewHolder {
        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = list[position]
        holder.binding.productName.text = product.name
        holder.binding.productPrice.text = "$${product.price}"

        holder.itemView.setOnClickListener {
            onClick(product)
        }
    }
    override fun getItemCount() = list.size
}