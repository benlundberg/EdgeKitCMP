package com.app.edgekitcmp.features.showcase.search.ui

import com.app.edgekitcmp.core.ui.BaseViewModel
import com.app.edgekitcmp.features.showcase.search.domain.model.ProductItem
import com.app.edgekitcmp.features.showcase.search.domain.usecase.SearchProductsUseCase
import com.app.edgekitcmp.features.showcase.search.ui.error.SearchUiExceptionHandler
import com.app.edgekitcmp.features.showcase.search.ui.mapper.asUiModel
import com.app.edgekitcmp.features.showcase.search.ui.model.SearchUiState
import io.ktor.utils.io.CancellationException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.flow.onEach
import kotlin.time.Duration.Companion.milliseconds

@OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
class SearchViewModel(
    private val searchUiExceptionHandler: SearchUiExceptionHandler,
    searchProductsUseCase: SearchProductsUseCase
) : BaseViewModel<SearchUiState>(
    initialUiState = SearchUiState(isLoading = true),
    exceptionHandler = searchUiExceptionHandler
) {
    private val query = MutableStateFlow("")

    fun onQueryChanged(text: String) {
        query.value = text
        setState { it.copy(searchField = it.searchField.withValue(text)) }   // typing stays instant
    }

    init {
        query
            .debounce(300.milliseconds)
            .distinctUntilChanged()
            .onEach { setState { it.copy(isLoading = true) } }
            .mapLatest { q ->
                try {
                    searchProductsUseCase(q)
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    searchUiExceptionHandler.handleException(e)?.let { event ->
                        sendEvent(event)
                    }
                    emptyList()
                }
            }
            .collectToState { result ->
                copy(
                    isLoading = false,
                    items = result.map { item -> item.asUiModel() }
                )
            }
    }
}