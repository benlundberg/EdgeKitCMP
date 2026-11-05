package com.app.edgekitcmp.features.ecommerce.favorites.data.local.source

import com.app.edgekitcmp.features.ecommerce.products.data.local.mapper.asDomainModel
import com.app.edgekitcmp.features.ecommerce.products.data.local.mapper.asLocalModel
import com.app.edgekitcmp.features.ecommerce.products.data.local.model.ProductLocalItem
import com.app.edgekitcmp.features.ecommerce.products.domain.model.ProductItem
import com.russhwolf.settings.Settings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.serialization.json.Json

class FavoritesLocalDataSourceImpl(
    private val settings: Settings = Settings(),
    private val json: Json = Json { ignoreUnknownKeys = true },
) : FavoritesLocalDataSource {

    private val mutex = Mutex()
    private val _favorites = MutableStateFlow(read())

    override val favorites: StateFlow<List<ProductItem>>
        get() = _favorites.asStateFlow()

    private fun read(): List<ProductItem> = settings.getStringOrNull(KEY_FAVORITES)
        ?.let { raw ->
            runCatching { json.decodeFromString<List<ProductLocalItem>>(raw) }
                .map { it.map { item -> item.asDomainModel() } }
                .getOrElse { error ->
                    // Corrupt data must never crash startup, but it should leave a trace.
                    // Replace println with your logger.
                    println("Favorites: failed to decode stored favorites, using defaults: $error")
                    emptyList()
                }
        } ?: emptyList()

    override suspend fun addFavorite(productItem: ProductItem) = mutex.withLock {
        if (_favorites.value.any { it.id == productItem.id }) return@withLock

        val updated = _favorites.value + productItem
        settings.putString(KEY_FAVORITES, json.encodeToString(updated.map { it.asLocalModel() }))
        _favorites.value = updated
    }

    override suspend fun removeFavorite(id: Int) = mutex.withLock {
        val updated = _favorites.value.filterNot { it.id == id }
        settings.putString(KEY_FAVORITES, json.encodeToString(updated.map { it.asLocalModel() }))
        _favorites.value = updated
    }

    companion object {
        const val KEY_FAVORITES = "favorites"
    }
}