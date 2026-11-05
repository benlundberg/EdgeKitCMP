package com.app.edgekitcmp.features.ecommerce.products.details.ui.mapper

import com.app.edgekitcmp.features.ecommerce.products.details.ui.model.UiProductDetailsModel
import com.app.edgekitcmp.features.ecommerce.products.domain.model.ProductItem

fun ProductItem.asUiModel(isFavorite: Boolean) = UiProductDetailsModel(
    id = id,
    title = title,
    image = image,
    price = price,
    category = category,
    color = "Red",
    description = description,
    size = "L",
    isFavorite = isFavorite
)