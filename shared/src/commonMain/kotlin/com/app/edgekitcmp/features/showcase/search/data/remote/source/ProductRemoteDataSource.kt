package com.app.edgekitcmp.features.showcase.search.data.remote.source

import com.app.edgekitcmp.features.showcase.search.domain.model.ProductItem

interface ProductRemoteDataSource {
    suspend fun search(query: String): List<ProductItem>
}