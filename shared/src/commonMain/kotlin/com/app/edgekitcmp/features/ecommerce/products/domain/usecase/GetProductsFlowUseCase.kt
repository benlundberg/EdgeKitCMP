package com.app.edgekitcmp.features.ecommerce.products.domain.usecase

import com.app.edgekitcmp.features.ecommerce.favorites.domain.FavoritesRepository
import com.app.edgekitcmp.features.ecommerce.products.domain.ProductsRepository
import kotlinx.coroutines.flow.combine

class GetProductsFlowUseCase(
    private val productsRepository: ProductsRepository,
    private val favoritesRepository: FavoritesRepository
) {
    operator fun invoke() = combine(productsRepository.products, favoritesRepository.favorites) { products, favorites ->
        products.map { product ->
            product.copy(isFavorite = favorites.contains(product))
        }
    }
}