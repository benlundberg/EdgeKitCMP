package com.app.edgekitcmp.features.ecommerce.products.data.remote.source

import com.app.edgekitcmp.features.ecommerce.products.data.remote.mapper.asDomainModel
import com.app.edgekitcmp.features.ecommerce.products.data.service.ProductsService
import com.app.edgekitcmp.features.ecommerce.products.domain.error.asGetProductException
import com.app.edgekitcmp.features.ecommerce.products.domain.error.asGetProductsException
import com.app.edgekitcmp.features.ecommerce.products.domain.model.ProductItem

class ProductsRemoteDataSourceImpl(
    private val productsService: ProductsService
) : ProductsRemoteDataSource {
    override suspend fun getProducts(): List<ProductItem> = try {
        productsService.getProducts().map { it.asDomainModel() }
    } catch (e: Exception) {
        throw e.asGetProductsException()
    }

    override suspend fun getProduct(id: Int): ProductItem = try {
        productsService.getProduct(id).asDomainModel()
    } catch (e: Exception) {
        throw e.asGetProductException()
    }
}