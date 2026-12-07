package com.app.edgekitcmp.features.showcase.search.domain.error

fun Exception.asSearchProductException() = SearchProductException(cause)

class SearchProductException(cause: Throwable?) : Exception(cause)