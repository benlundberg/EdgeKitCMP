package com.app.edgekitcmp.features.ecommerce.products.ui.model

import com.app.edgekitcmp.core.ui.model.ViewState

data class ProductsUiState(
    val isLoading: Boolean = false,
    val products: List<UiProductModel> = emptyList(),
    val categories: List<String> = emptyList(),
    val selectedCategory: String? = null
) : ViewState