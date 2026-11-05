package com.app.edgekitcmp.features.ecommerce.cart.ui.model

import com.app.edgekitcmp.features.ecommerce.products.ui.model.UiProductModel

data class CartUiState(
    val isLoading: Boolean = false,
    val items: List<UiProductModel> = emptyList(),
)