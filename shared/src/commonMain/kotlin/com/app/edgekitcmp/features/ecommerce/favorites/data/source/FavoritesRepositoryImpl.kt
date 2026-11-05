package com.app.edgekitcmp.features.ecommerce.favorites.data.source

import com.app.edgekitcmp.features.ecommerce.favorites.data.local.source.FavoritesLocalDataSource
import com.app.edgekitcmp.features.ecommerce.favorites.domain.FavoritesRepository
import com.app.edgekitcmp.features.ecommerce.products.domain.model.ProductItem
import kotlinx.coroutines.flow.StateFlow

class FavoritesRepositoryImpl(
    private val favoritesLocalDataSource: FavoritesLocalDataSource
) : FavoritesRepository {

    override val favorites: StateFlow<List<ProductItem>>
        get() = favoritesLocalDataSource.favorites

    override suspend fun addFavorite(productItem: ProductItem) = favoritesLocalDataSource.addFavorite(productItem)

    override suspend fun removeFavorite(id: Int) = favoritesLocalDataSource.removeFavorite(id)
}