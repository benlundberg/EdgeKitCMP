package com.app.edgekitcmp.features.showcase.search.ui.mapper

import com.app.edgekitcmp.features.showcase.search.domain.model.ProductItem
import com.app.edgekitcmp.features.showcase.search.ui.model.UiProductItem

fun ProductItem.asUiModel() = UiProductItem(
    id = id,
    title = title,
    category = category,
    price = price
)