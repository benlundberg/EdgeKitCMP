package com.app.edgekitcmp.features.ecommerce.cart.domain.model

import com.app.edgekitcmp.features.ecommerce.products.domain.model.ProductItem

data class CartItem(
    val product: ProductItem,
    val quantity: Int
)