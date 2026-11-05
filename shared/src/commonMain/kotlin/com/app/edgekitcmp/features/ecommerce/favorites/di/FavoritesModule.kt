package com.app.edgekitcmp.features.ecommerce.favorites.di

import com.app.edgekitcmp.features.ecommerce.favorites.data.local.source.FavoritesLocalDataSource
import com.app.edgekitcmp.features.ecommerce.favorites.data.local.source.FavoritesLocalDataSourceImpl
import com.app.edgekitcmp.features.ecommerce.favorites.data.source.FavoritesRepositoryImpl
import com.app.edgekitcmp.features.ecommerce.favorites.domain.FavoritesRepository
import com.app.edgekitcmp.features.ecommerce.favorites.domain.usecase.UpdateFavoriteUseCase
import com.app.edgekitcmp.features.ecommerce.favorites.ui.FavoritesViewModel
import com.app.edgekitcmp.features.ecommerce.favorites.ui.error.FavoritesUiExceptionHandler
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val favoritesModule = module {
    single<FavoritesLocalDataSource> { FavoritesLocalDataSourceImpl(settings = get()) }
    single<FavoritesRepository> { FavoritesRepositoryImpl(favoritesLocalDataSource = get()) }
    singleOf(::UpdateFavoriteUseCase)
    singleOf(::FavoritesUiExceptionHandler)
    viewModelOf(::FavoritesViewModel)
}