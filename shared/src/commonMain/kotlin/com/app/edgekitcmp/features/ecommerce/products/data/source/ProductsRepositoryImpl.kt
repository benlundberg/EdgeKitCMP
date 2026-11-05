package com.app.edgekitcmp.features.ecommerce.products.data.source

import com.app.edgekitcmp.features.ecommerce.products.data.local.source.ProductsLocalDataSource
import com.app.edgekitcmp.features.ecommerce.products.data.remote.source.ProductsRemoteDataSource
import com.app.edgekitcmp.features.ecommerce.products.domain.ProductsRepository
import com.app.edgekitcmp.features.ecommerce.products.domain.model.ProductItem
import kotlinx.coroutines.flow.Flow

class ProductsRepositoryImpl(
    private val productsRemoteDataSource: ProductsRemoteDataSource,
    private val productsLocalDataSource: ProductsLocalDataSource
) : ProductsRepository {

    override val products: Flow<List<ProductItem>>
        get() = productsLocalDataSource.products

    override suspend fun syncProducts() {
        productsLocalDataSource.addProducts(productsRemoteDataSource.getProducts())
    }

    override suspend fun getProduct(id: Int) = productsRemoteDataSource.getProduct(id)
}