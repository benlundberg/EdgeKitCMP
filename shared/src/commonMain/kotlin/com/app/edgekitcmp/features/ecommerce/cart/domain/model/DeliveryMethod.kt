package com.app.edgekitcmp.features.ecommerce.cart.domain.model

enum class DeliveryType { PICKUP, HOME }

data class DeliveryMethod(
    val type: DeliveryType,
    val name: String,
    val description: String?,
    val price: Float
)