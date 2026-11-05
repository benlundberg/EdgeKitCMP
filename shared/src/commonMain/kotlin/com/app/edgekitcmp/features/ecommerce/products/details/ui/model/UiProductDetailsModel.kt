package com.app.edgekitcmp.features.ecommerce.products.details.ui.model

data class UiProductDetailsModel(
    val id: Int,
    val title: String,
    val price: Float,
    val image: String,
    val category: String,
    val isFavorite: Boolean,
    val color: String,
    val description: String,
    val size: String
)