package com.app.edgekitcmp.features.showcase.search.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class ProductDto(
    val id: Int,
    val title: String,
    val category: String,
    val price: Double,
)

@Serializable
data class ProductsResponseDto(val products: List<ProductDto>)