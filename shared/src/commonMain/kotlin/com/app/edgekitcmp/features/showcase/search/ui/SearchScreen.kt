package com.app.edgekitcmp.features.showcase.search.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.adamglin.phosphoricons.RegularGroup
import com.adamglin.phosphoricons.regular.Empty
import com.app.edgekitcmp.core.ui.component.input.CustomTextField
import com.app.edgekitcmp.core.ui.component.loading.CustomLoading
import com.app.edgekitcmp.core.ui.component.scaffold.CustomScaffold
import com.app.edgekitcmp.core.ui.model.input.UiTextFieldModel
import com.app.edgekitcmp.core.ui.preview.BasePreview
import com.app.edgekitcmp.core.ui.theme.AppTheme
import com.app.edgekitcmp.core.ui.theme.bold
import com.app.edgekitcmp.features.showcase.search.ui.model.SearchUiState
import com.app.edgekitcmp.features.showcase.search.ui.model.UiProductItem
import com.app.edgekitcmp.resources.Res
import com.app.edgekitcmp.resources.gen_search
import com.app.edgekitcmp.resources.search_empty
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SearchScreen(
    viewModel: SearchViewModel = koinViewModel(),
    onBack: () -> Unit
) {
    val state by viewModel.stateFlow.collectAsState(initial = SearchUiState(isLoading = true))

    CustomScaffold(
        title = stringResource(Res.string.gen_search),
        onBack = onBack,
        snackbarEventFlow = viewModel.eventsFlow
    ) {
        SearchContent(
            searchField = state.searchField,
            onQueryChanged = viewModel::onQueryChanged,
            items = state.items,
            isLoading = state.isLoading
        )
    }
}

@Composable
private fun SearchContent(
    searchField: UiTextFieldModel,
    onQueryChanged: (String) -> Unit,
    items: List<UiProductItem>,
    isLoading: Boolean
) {
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(AppTheme.spacings.m)
            .imePadding()
            .pointerInput(Unit) {
                detectTapGestures(onTap = { focusManager.clearFocus() })
            },
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.l)
    ) {
        CustomTextField(
            model = searchField,
            onValueChange = onQueryChanged,
            onSubmit = { focusManager.clearFocus() }
        )

        if (isLoading) CustomLoading()
        else if (items.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(AppTheme.spacings.m),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.s)
                ) {
                    Icon(
                        imageVector = RegularGroup.Empty,
                        contentDescription = null,
                        modifier = Modifier.size(40.dp).align(Alignment.CenterHorizontally)
                    )
                    Text(
                        text = stringResource(Res.string.search_empty),
                        style = MaterialTheme.typography.titleMedium.bold,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.xs)
            ) {
                items(items) { item ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.surfaceContainer)
                            .padding(AppTheme.spacings.m)
                    ) {
                        Text(
                            text = item.category,
                            style = MaterialTheme.typography.titleSmall,
                            color = AppTheme.color.gray300
                        )
                        Spacer(modifier = Modifier.height(AppTheme.spacings.s))
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(modifier = Modifier.height(AppTheme.spacings.m))
                        Text(
                            text = "${item.price}£",
                            style = MaterialTheme.typography.titleLarge
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SearchPreviewContent(
    isLoading: Boolean = false,
    hasItems: Boolean = false
) {
    SearchContent(
        searchField = SearchUiState().searchField,
        onQueryChanged = {},
        items = if (hasItems) listOf(
            UiProductItem(
                id = 1,
                title = "Product 1",
                category = "Category 1",
                price = 10.0
            ),
            UiProductItem(
                id = 2,
                title = "Product 2",
                category = "Category 2",
                price = 11.0
            ),
            UiProductItem(
                id = 3,
                title = "Product 3",
                category = "Category 3",
                price = 13.0
            )
        ) else emptyList(),
        isLoading = isLoading
    )
}

@Composable
@Preview
private fun SearchLightPreview() {
    BasePreview {
        SearchPreviewContent(

        )
    }
}

@Composable
@Preview
private fun SearchingPreview() {
    BasePreview {
        SearchPreviewContent(
            isLoading = true
        )
    }
}

@Composable
@Preview
private fun SearchDarkPreview() {
    BasePreview(darkTheme = true) {
        SearchPreviewContent(
            hasItems = true
        )
    }
}