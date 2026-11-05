package com.app.edgekitcmp.features.ecommerce.products.domain

import com.app.edgekitcmp.features.ecommerce.products.domain.model.ProductItem
import kotlinx.coroutines.flow.Flow

interface ProductsRepository {

    val products: Flow<List<ProductItem>>

    suspend fun syncProducts()

    suspend fun getProduct(id: Int): ProductItem
}