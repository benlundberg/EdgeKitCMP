package com.app.edgekitcmp.features.showcase.search.domain.usecase

import com.app.edgekitcmp.features.showcase.search.domain.ProductRepository
import com.app.edgekitcmp.features.showcase.search.domain.model.ProductItem

class SearchProductsUseCase(private val productRepository: ProductRepository) {
    suspend operator fun invoke(query: String) : List<ProductItem> = productRepository.search(query)
}