package com.app.edgekitcmp.features.showcase.search.data.source

import com.app.edgekitcmp.features.showcase.search.data.remote.source.ProductRemoteDataSource
import com.app.edgekitcmp.features.showcase.search.domain.ProductRepository
import com.app.edgekitcmp.features.showcase.search.domain.model.ProductItem

class ProductRepositoryImpl(
    private val productRemoteDataSource: ProductRemoteDataSource
) : ProductRepository {
    override suspend fun search(query: String): List<ProductItem> = productRemoteDataSource.search(query)
}