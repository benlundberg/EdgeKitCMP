package com.app.edgekitcmp.features.ecommerce.products.domain.model

data class ProductItem(
    val id: Int,
    val title: String,
    val price: Float,
    val description: String,
    val category: String,
    val image: String,
    val isFavorite: Boolean
)