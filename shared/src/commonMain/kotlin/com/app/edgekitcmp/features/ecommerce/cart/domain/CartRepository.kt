package com.app.edgekitcmp.features.ecommerce.cart.domain

import com.app.edgekitcmp.features.ecommerce.products.domain.model.ProductItem

interface CartRepository {
    fun addToCart(product: ProductItem)
    fun removeFromCart(product: ProductItem)
    fun clearCart()
    fun getCartItems(): List<ProductItem>
}