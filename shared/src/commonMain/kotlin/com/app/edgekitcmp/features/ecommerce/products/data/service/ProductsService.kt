package com.app.edgekitcmp.features.ecommerce.products.data.service

import com.app.edgekitcmp.features.ecommerce.products.data.remote.model.ProductNetworkModel
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class ProductsService(private val client: HttpClient) {
    suspend fun getProducts(): List<ProductNetworkModel> = client.get("https://fakestoreapi.com/products").body()
    suspend fun getProduct(id: Int): ProductNetworkModel = client.get("https://fakestoreapi.com/products/$id").body()
}