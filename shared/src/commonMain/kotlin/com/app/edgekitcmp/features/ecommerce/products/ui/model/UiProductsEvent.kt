package com.app.edgekitcmp.features.ecommerce.products.ui.model

import com.app.edgekitcmp.core.ui.model.event.OneTimeEvent

sealed class UiProductsEvent : OneTimeEvent {
    data class NavigateToProductDetails(val productId: Int) : UiProductsEvent()
}