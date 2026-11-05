package com.app.edgekitcmp.features.ecommerce.products.ui.model

data class UiProductModel(
    val id: Int,
    val title: String,
    val price: Float,
    val image: String,
    val category: String,
    val isFavorite: Boolean
)