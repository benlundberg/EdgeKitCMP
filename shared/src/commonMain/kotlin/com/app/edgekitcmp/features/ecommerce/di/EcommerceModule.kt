package com.app.edgekitcmp.features.ecommerce.di

import com.app.edgekitcmp.features.ecommerce.favorites.di.favoritesModule
import com.app.edgekitcmp.features.ecommerce.products.details.di.productDetailsModule
import com.app.edgekitcmp.features.ecommerce.products.di.productsModule
import org.koin.dsl.module

val ecommerceModule = module {
    includes(
        productsModule,
        productDetailsModule,
        favoritesModule
    )
}