package com.app.edgekitcmp.features.ecommerce.products.data.local.mapper

import com.app.edgekitcmp.features.ecommerce.products.data.local.model.ProductLocalItem
import com.app.edgekitcmp.features.ecommerce.products.domain.model.ProductItem

fun ProductItem.asLocalModel() = ProductLocalItem(
    id = id,
    title = title,
    price = price,
    description = description,
    category = category,
    image = image,
    isFavorite = isFavorite
)

fun ProductLocalItem.asDomainModel() = ProductItem(
    id = id,
    title = title,
    price = price,
    description = description,
    category = category,
    image = image,
    isFavorite = isFavorite
)