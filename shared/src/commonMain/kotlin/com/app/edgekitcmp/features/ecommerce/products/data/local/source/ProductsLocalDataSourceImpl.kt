package com.app.edgekitcmp.features.ecommerce.products.data.local.source

import com.app.edgekitcmp.features.ecommerce.products.data.local.mapper.asDomainModel
import com.app.edgekitcmp.features.ecommerce.products.data.local.mapper.asLocalModel
import com.app.edgekitcmp.features.ecommerce.products.data.local.model.ProductLocalItem
import com.app.edgekitcmp.features.ecommerce.products.domain.model.ProductItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class ProductsLocalDataSourceImpl : ProductsLocalDataSource {

    private val mutex = Mutex()
    private val _products = MutableSharedFlow<List<ProductLocalItem>>(replay = 1)

    override val products: Flow<List<ProductItem>>
        get() = _products.map { products -> products.map { it.asDomainModel() } }

    override suspend fun addProducts(products: List<ProductItem>) = mutex.withLock {
        _products.emit(products.map { it.asLocalModel() })
    }
}