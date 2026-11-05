package com.app.edgekitcmp.features.ecommerce.products.data.remote.source

import com.app.edgekitcmp.features.ecommerce.products.domain.model.ProductItem

interface ProductsRemoteDataSource {
    suspend fun getProducts(): List<ProductItem>
    suspend fun getProduct(id: Int): ProductItem
}