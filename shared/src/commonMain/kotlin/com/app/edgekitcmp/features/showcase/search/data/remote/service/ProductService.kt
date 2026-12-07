package com.app.edgekitcmp.features.showcase.search.data.remote.service

import com.app.edgekitcmp.features.showcase.search.data.remote.model.ProductsResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class ProductService(private val client: HttpClient) {
    suspend fun search(query: String): ProductsResponseDto = client.get("products/search") {
        parameter("q", query)
    }.body()
}