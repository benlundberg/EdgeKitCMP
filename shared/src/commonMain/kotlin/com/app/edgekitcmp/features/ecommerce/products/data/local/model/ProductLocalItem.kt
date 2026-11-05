package com.app.edgekitcmp.features.ecommerce.products.data.local.model

import kotlinx.serialization.Serializable

@Serializable
data class ProductLocalItem(
    val id: Int,
    val title: String,
    val price: Float,
    val description: String,
    val category: String,
    val image: String,
    val isFavorite: Boolean
)