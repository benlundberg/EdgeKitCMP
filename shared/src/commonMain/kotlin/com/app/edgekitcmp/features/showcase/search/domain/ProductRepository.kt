package com.app.edgekitcmp.features.showcase.search.domain

import com.app.edgekitcmp.features.showcase.search.domain.model.ProductItem

interface ProductRepository {
    suspend fun search(query: String): List<ProductItem>
}