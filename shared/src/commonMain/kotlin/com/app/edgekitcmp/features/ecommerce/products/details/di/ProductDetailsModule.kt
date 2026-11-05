package com.app.edgekitcmp.features.ecommerce.products.details.di

import com.app.edgekitcmp.features.ecommerce.products.details.ui.ProductDetailsViewModel
import com.app.edgekitcmp.features.ecommerce.products.details.ui.error.ProductDetailsUiExceptionHandler
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val productDetailsModule = module {
    singleOf(::ProductDetailsUiExceptionHandler)
    viewModelOf(::ProductDetailsViewModel)
}