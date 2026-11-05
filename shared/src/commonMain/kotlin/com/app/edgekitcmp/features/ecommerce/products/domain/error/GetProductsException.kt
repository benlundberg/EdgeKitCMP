package com.app.edgekitcmp.features.ecommerce.products.domain.error

class GetProductsException(cause: Throwable?) : Exception(cause)

fun Exception.asGetProductsException() = GetProductsException(cause = this)