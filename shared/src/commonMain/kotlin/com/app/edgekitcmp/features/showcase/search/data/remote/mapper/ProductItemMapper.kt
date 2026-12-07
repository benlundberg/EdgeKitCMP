package com.app.edgekitcmp.features.showcase.search.data.remote.mapper

import com.app.edgekitcmp.features.showcase.search.data.remote.model.ProductDto
import com.app.edgekitcmp.features.showcase.search.domain.model.ProductItem

fun ProductDto.asDomainModel() = ProductItem(
    title = title,
    id = id,
    category = category,
    price = price
)