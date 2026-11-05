package com.app.edgekitcmp.features.ecommerce.favorites.data.local.source

import com.app.edgekitcmp.features.ecommerce.products.domain.model.ProductItem
import kotlinx.coroutines.flow.StateFlow

interface FavoritesLocalDataSource {

    val favorites: StateFlow<List<ProductItem>>

    suspend fun addFavorite(productItem: ProductItem)
    suspend fun removeFavorite(id: Int)
}