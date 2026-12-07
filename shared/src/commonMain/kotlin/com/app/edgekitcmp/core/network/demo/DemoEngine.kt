package com.app.edgekitcmp.core.network.demo

import com.app.edgekitcmp.features.showcase.search.data.remote.model.ProductDto
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.MockRequestHandleScope
import io.ktor.client.engine.mock.respond
import io.ktor.http.ContentType
import io.ktor.http.Headers
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import kotlinx.coroutines.delay
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlin.collections.emptyList
import kotlin.time.Duration.Companion.milliseconds

private object DemoData {
    val products = listOf(
        ProductDto(1, "Trail Running Shoes", "shoes", 89.0),
        ProductDto(2, "Road Running Shoes", "shoes", 99.0),
        ProductDto(3, "Waterproof Jacket", "clothing", 149.0),
        ProductDto(4, "Merino Base Layer", "clothing", 59.0),
        ProductDto(5, "Headlamp 400 lm", "gear", 39.0),
        ProductDto(6, "Hiking Backpack 30L", "gear", 119.0),
        ProductDto(7, "Insulated Water Bottle", "gear", 25.0),
        ProductDto(8, "Trekking Poles", "gear", 69.0),
    )
}

@Serializable
data class ProductsResponseDto(val products: List<ProductDto>)

internal fun demoEngine(json: Json): HttpClientEngine = MockEngine { request ->
    val jsonHeaders = headersOf(HttpHeaders.ContentType, ContentType.Application.Json.toString())

    when (request.url.encodedPath.trimEnd('/')) {
        "/products/search" -> {
            val query = request.url.parameters["q"].orEmpty().trim()

            when (query.lowercase()) {
                // Trigger words, so reviewers can see every UI state on demand
                "error" -> respond(
                    content = """{"message":"Demo server error"}""",
                    status = HttpStatusCode.InternalServerError,
                    headers = jsonHeaders,
                )
                "slow" -> {
                    delay(3_000.milliseconds)
                    respondProducts(json, DemoData.products, jsonHeaders)
                }
                "empty" -> respondProducts(json, emptyList(), jsonHeaders)
                else -> {
                    delay(400.milliseconds)   // feels like a real network, and makes the loading state visible
                    val hits = DemoData.products.filter {
                        it.title.contains(query, ignoreCase = true) ||
                                it.category.contains(query, ignoreCase = true)
                    }
                    respondProducts(json, hits, jsonHeaders)
                }
            }
        }
        else -> respond(
            content = """{"message":"Not found"}""",
            status = HttpStatusCode.NotFound,
            headers = jsonHeaders,
        )
    }
}

private fun MockRequestHandleScope.respondProducts(
    json: Json,
    items: List<ProductDto>,
    headers: Headers,
) = respond(
    content = json.encodeToString(ProductsResponseDto(items)),
    status = HttpStatusCode.OK,
    headers = headers,
)