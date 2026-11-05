package com.app.edgekitcmp.features.ecommerce.favorites.domain.usecase

import com.app.edgekitcmp.features.ecommerce.favorites.domain.FavoritesRepository
import com.app.edgekitcmp.features.ecommerce.products.domain.model.ProductItem

class UpdateFavoriteUseCase(
    private val favoritesRepository: FavoritesRepository
) {
    suspend operator fun invoke(productItem: ProductItem) {
        val isAlreadyFavorite = favoritesRepository.favorites.value.any { it.id == productItem.id }

        if (isAlreadyFavorite) {
            favoritesRepository.removeFavorite(productItem.id)
        } else {
            favoritesRepository.addFavorite(productItem)
        }
    }
}