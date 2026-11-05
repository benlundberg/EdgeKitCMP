package com.app.edgekitcmp.features.ecommerce.products.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class ProductNetworkModel(
    val id: Int,
    val title: String,
    val price: Float,
    val description: String,
    val category: String,
    val image: String,
)