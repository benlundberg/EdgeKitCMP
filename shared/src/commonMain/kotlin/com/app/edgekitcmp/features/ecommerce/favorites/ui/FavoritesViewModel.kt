package com.app.edgekitcmp.features.ecommerce.favorites.ui

import com.app.edgekitcmp.core.ui.BaseViewModel
import com.app.edgekitcmp.features.ecommerce.favorites.domain.FavoritesRepository
import com.app.edgekitcmp.features.ecommerce.favorites.ui.error.FavoritesUiExceptionHandler
import com.app.edgekitcmp.features.ecommerce.favorites.ui.model.FavoritesUiState
import com.app.edgekitcmp.features.ecommerce.products.ui.mapper.asUiModel

class FavoritesViewModel(
    favoritesUiExceptionHandler: FavoritesUiExceptionHandler,
    private val favoritesRepository: FavoritesRepository
) : BaseViewModel<FavoritesUiState>(
    initialUiState = FavoritesUiState(isLoading = true),
    exceptionHandler = favoritesUiExceptionHandler
) {
    init {
        favoritesRepository.favorites.collectToState {
            copy(
                isLoading = false,
                items = it.map { item -> item.asUiModel() }
            )
        }
    }

    fun onRemoveClick(id: Int) {
        launch {
            favoritesRepository.removeFavorite(id)
        }
    }

    fun onAddToCart(id: Int) {
        
    }
}