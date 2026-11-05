package com.app.edgekitcmp.features.ecommerce.products.details.ui

import androidx.lifecycle.SavedStateHandle
import androidx.navigation.toRoute
import com.app.edgekitcmp.core.ui.BaseViewModel
import com.app.edgekitcmp.features.ecommerce.favorites.data.source.FavoritesRepositoryImpl
import com.app.edgekitcmp.features.ecommerce.favorites.domain.FavoritesRepository
import com.app.edgekitcmp.features.ecommerce.favorites.domain.usecase.UpdateFavoriteUseCase
import com.app.edgekitcmp.features.ecommerce.products.details.ui.error.ProductDetailsUiExceptionHandler
import com.app.edgekitcmp.features.ecommerce.products.details.ui.mapper.asUiModel
import com.app.edgekitcmp.features.ecommerce.products.details.ui.model.ProductDetailsUiState
import com.app.edgekitcmp.features.ecommerce.products.details.ui.nav.ProductDetailsRoute
import com.app.edgekitcmp.features.ecommerce.products.domain.ProductsRepository
import com.app.edgekitcmp.features.ecommerce.products.domain.model.ProductItem
import com.app.edgekitcmp.features.ecommerce.products.ui.mapper.asUiModel

class ProductDetailsViewModel(
    savedStateHandle: SavedStateHandle,
    productDetailsUiExceptionHandler: ProductDetailsUiExceptionHandler,
    private val productsRepository: ProductsRepository,
    private val favoritesRepository: FavoritesRepository,
    private val updateFavoriteUseCase: UpdateFavoriteUseCase
) : BaseViewModel<ProductDetailsUiState>(
    initialUiState = ProductDetailsUiState(isLoading = true),
    exceptionHandler = productDetailsUiExceptionHandler
) {
    private val route = savedStateHandle.toRoute<ProductDetailsRoute>()
    private val productId: Int = route.id
    private var productItem: ProductItem? = null

    init {
        launch(
            finished = {
                setState { it.copy(isLoading = false) }
                observeFavorites()
            }
        ) {
            productItem = productsRepository.getProduct(productId)
            val favorites = favoritesRepository.favorites.value
            val isFavorite = favorites.any { it.id == productId }
            setState { it.copy(product = productItem?.asUiModel(isFavorite)) }
        }
    }

    private fun observeFavorites() {
        favoritesRepository.favorites.collectToState {
            copy(
                product = state.product?.copy(isFavorite = it.any { it.id == productId })
            )
        }
    }

    fun onAddToCart(id: Int) {

    }

    fun onFavoriteClicked() {
        productItem?.let { item ->
            launch {
                updateFavoriteUseCase(productItem = item)
            }
        }
    }
}