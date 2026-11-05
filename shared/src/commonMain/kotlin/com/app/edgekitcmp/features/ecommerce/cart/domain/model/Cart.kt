package com.app.edgekitcmp.features.ecommerce.cart.domain.model

data class Cart(
    val items: List<CartItem>,
    val entries: List<CartEntry>,
    val delivery: DeliveryMethod,
    val paymentOption: PaymentOption
)