package com.app.edgekitcmp.features.ecommerce.cart.domain.model

enum class PaymentType { CARD, INVOICE }

data class PaymentOption(
    val type: PaymentType,
    val name: String
)