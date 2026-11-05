package com.app.edgekitcmp.features.ecommerce.products.data.remote.mapper

import com.app.edgekitcmp.features.ecommerce.products.data.remote.model.ProductNetworkModel
import com.app.edgekitcmp.features.ecommerce.products.domain.model.ProductItem

fun ProductNetworkModel.asDomainModel() = ProductItem(
    id = id,
    title = title,
    price = price,
    description = description,
    category = category,
    image = image,
    isFavorite = false
)