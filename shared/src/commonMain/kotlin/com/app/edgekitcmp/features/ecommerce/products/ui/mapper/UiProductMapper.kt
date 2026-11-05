package com.app.edgekitcmp.features.ecommerce.products.ui.mapper

import com.app.edgekitcmp.features.ecommerce.products.domain.model.ProductItem
import com.app.edgekitcmp.features.ecommerce.products.ui.model.UiProductModel

fun ProductItem.asUiModel() = UiProductModel(
    id = id,
    title = title,
    price = price,
    image = image,
    category = category,
    isFavorite = isFavorite
)

