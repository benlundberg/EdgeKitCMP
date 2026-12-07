package com.app.edgekitcmp.features.showcase.search.data.remote.source

import com.app.edgekitcmp.features.showcase.search.data.remote.mapper.asDomainModel
import com.app.edgekitcmp.features.showcase.search.data.remote.service.ProductService
import com.app.edgekitcmp.features.showcase.search.domain.error.asSearchProductException
import com.app.edgekitcmp.features.showcase.search.domain.model.ProductItem

class ProductRemoteDataSourceImpl(private val productService: ProductService) : ProductRemoteDataSource {
    override suspend fun search(query: String): List<ProductItem> = try {
        productService.search(query).products.map {
            it.asDomainModel()
        }
    } catch (e: Exception) {
        throw e.asSearchProductException()
    }
}