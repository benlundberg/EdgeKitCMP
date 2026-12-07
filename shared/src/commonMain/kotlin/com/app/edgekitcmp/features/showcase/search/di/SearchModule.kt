package com.app.edgekitcmp.features.showcase.search.di

import com.app.edgekitcmp.features.showcase.search.data.remote.service.ProductService
import com.app.edgekitcmp.features.showcase.search.data.remote.source.ProductRemoteDataSource
import com.app.edgekitcmp.features.showcase.search.data.remote.source.ProductRemoteDataSourceImpl
import com.app.edgekitcmp.features.showcase.search.data.source.ProductRepositoryImpl
import com.app.edgekitcmp.features.showcase.search.domain.ProductRepository
import com.app.edgekitcmp.features.showcase.search.domain.usecase.SearchProductsUseCase
import com.app.edgekitcmp.features.showcase.search.ui.SearchViewModel
import com.app.edgekitcmp.features.showcase.search.ui.error.SearchUiExceptionHandler
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val searchModule = module {
    singleOf(::ProductService)
    singleOf(::ProductRemoteDataSourceImpl) bind ProductRemoteDataSource::class
    singleOf(::ProductRepositoryImpl) bind ProductRepository::class
    viewModelOf(::SearchViewModel)
    singleOf(::SearchUiExceptionHandler)
    singleOf(::SearchProductsUseCase)
}