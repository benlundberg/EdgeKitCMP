package com.app.edgekitcmp.features.ecommerce.favorites.ui.model

import com.app.edgekitcmp.core.ui.model.ViewState
import com.app.edgekitcmp.features.ecommerce.products.ui.model.UiProductModel

data class FavoritesUiState(
    val isLoading: Boolean = false,
    val items: List<UiProductModel> = emptyList()
) : ViewState