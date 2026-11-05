package com.app.edgekitcmp.features.ecommerce.products.data.local.source

import com.app.edgekitcmp.features.ecommerce.products.domain.model.ProductItem
import kotlinx.coroutines.flow.Flow

interface ProductsLocalDataSource {

    val products: Flow<List<ProductItem>>

    suspend fun addProducts(products: List<ProductItem>)
}