package com.app.edgekitcmp.features.ecommerce.products.domain.error

class GetProductException(cause: Throwable?) : Exception(cause)

fun Exception.asGetProductException() = GetProductException(cause = this)