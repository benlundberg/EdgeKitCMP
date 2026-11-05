package com.app.edgekitcmp.features.ecommerce.products.ui

import com.app.edgekitcmp.core.ui.BaseViewModel
import com.app.edgekitcmp.features.ecommerce.favorites.domain.usecase.UpdateFavoriteUseCase
import com.app.edgekitcmp.features.ecommerce.products.domain.ProductsRepository
import com.app.edgekitcmp.features.ecommerce.products.domain.model.ProductItem
import com.app.edgekitcmp.features.ecommerce.products.domain.usecase.GetProductsFlowUseCase
import com.app.edgekitcmp.features.ecommerce.products.ui.error.ProductsUiExceptionHandler
import com.app.edgekitcmp.features.ecommerce.products.ui.mapper.asUiModel
import com.app.edgekitcmp.features.ecommerce.products.ui.model.ProductsUiState
import com.app.edgekitcmp.features.ecommerce.products.ui.model.UiProductsEvent

class ProductsViewModel(
    productsUiExceptionHandler: ProductsUiExceptionHandler,
    private val getProductsFlowUseCase: GetProductsFlowUseCase,
    private val productsRepository: ProductsRepository,
    private val updateFavoriteUseCase: UpdateFavoriteUseCase
) : BaseViewModel<ProductsUiState>(
    initialUiState = ProductsUiState(),
    exceptionHandler = productsUiExceptionHandler
) {
    val allProducts = mutableListOf<ProductItem>()

    init {
        observeProducts()

        launch {
            setState { it.copy(isLoading = true) }
            productsRepository.syncProducts()
        }
    }

    private fun observeProducts() {
        getProductsFlowUseCase().collectToState { products ->

            allProducts.clear()
            allProducts.addAll(products)

            copy(
                isLoading = false,
                products = updateFilteredProducts(state.selectedCategory).map { it.asUiModel() },
                categories = products.map { it.category }.distinct()
            )
        }
    }

    private fun updateFilteredProducts(selectedCategory: String?): List<ProductItem> {
        return if (selectedCategory == null) {
            allProducts
        } else {
            allProducts.filter { it.category == selectedCategory }
        }
    }

    fun onCategorySelected(selectedCategory: String?) {
        setState { state ->
            state.copy(
                selectedCategory = selectedCategory,
                products = updateFilteredProducts(selectedCategory).map { it.asUiModel() }
            )
        }
    }

    fun onFavoriteClicked(id: Int) {
        launch {
            allProducts.find { it.id == id }?.let { updateFavoriteUseCase(productItem = it) }
        }
    }

    fun onProductSelected(id: Int) {
        sendEvent(UiProductsEvent.NavigateToProductDetails(id))
    }
}