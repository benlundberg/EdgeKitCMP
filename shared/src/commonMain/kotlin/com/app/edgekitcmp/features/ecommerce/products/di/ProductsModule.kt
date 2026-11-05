package com.app.edgekitcmp.features.ecommerce.products.di

import com.app.edgekitcmp.features.ecommerce.products.data.local.source.ProductsLocalDataSource
import com.app.edgekitcmp.features.ecommerce.products.data.local.source.ProductsLocalDataSourceImpl
import com.app.edgekitcmp.features.ecommerce.products.data.remote.source.ProductsRemoteDataSource
import com.app.edgekitcmp.features.ecommerce.products.data.remote.source.ProductsRemoteDataSourceImpl
import com.app.edgekitcmp.features.ecommerce.products.data.service.ProductsService
import com.app.edgekitcmp.features.ecommerce.products.data.source.ProductsRepositoryImpl
import com.app.edgekitcmp.features.ecommerce.products.domain.ProductsRepository
import com.app.edgekitcmp.features.ecommerce.products.domain.usecase.GetProductsFlowUseCase
import com.app.edgekitcmp.features.ecommerce.products.ui.ProductsViewModel
import com.app.edgekitcmp.features.ecommerce.products.ui.error.ProductsUiExceptionHandler
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val productsModule = module {
    singleOf(::ProductsService)
    single<ProductsRemoteDataSource> { ProductsRemoteDataSourceImpl(get()) }
    single<ProductsLocalDataSource> { ProductsLocalDataSourceImpl() }
    single<ProductsRepository> { ProductsRepositoryImpl(get(),get()) }
    singleOf(::GetProductsFlowUseCase)
    singleOf(::ProductsUiExceptionHandler)
    viewModelOf(::ProductsViewModel)
}