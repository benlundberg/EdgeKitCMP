package com.app.edgekitcmp.features.ecommerce.products.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.adamglin.PhosphorIcons
import com.adamglin.phosphoricons.FillGroup
import com.adamglin.phosphoricons.Regular
import com.adamglin.phosphoricons.RegularGroup
import com.adamglin.phosphoricons.fill.Heart
import com.adamglin.phosphoricons.regular.Heart
import com.adamglin.phosphoricons.regular.ShoppingCartSimple
import com.app.edgekitcmp.core.ui.component.loading.CustomLoading
import com.app.edgekitcmp.core.ui.component.scaffold.CustomScaffold
import com.app.edgekitcmp.core.ui.preview.BasePreview
import com.app.edgekitcmp.core.ui.theme.AppTheme
import com.app.edgekitcmp.core.ui.theme.bold
import com.app.edgekitcmp.features.ecommerce.products.ui.model.ProductsUiState
import com.app.edgekitcmp.features.ecommerce.products.ui.model.UiProductModel
import com.app.edgekitcmp.features.ecommerce.products.ui.model.UiProductsEvent
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ProductsScreen(
    viewModel: ProductsViewModel = koinViewModel(),
    onProductSelected: (Int) -> Unit,
    onNavigateToCart: () -> Unit,
    onNavigateToFavorites: () -> Unit,
    onBack: () -> Unit
) {
    val state by viewModel.stateFlow.collectAsState(initial = ProductsUiState())

    CustomScaffold(
        title = "Products",
        onBack = onBack,
        snackbarEventFlow = viewModel.eventsFlow,
        onEvent = { event ->
            when (event) {
                is UiProductsEvent.NavigateToProductDetails -> onProductSelected(event.productId)
            }
        },
        actions = {
            IconButton(
                onClick = onNavigateToFavorites
            ) {
                Icon(
                    imageVector = PhosphorIcons.Regular.Heart,
                    contentDescription = "Favorites"
                )
            }
            IconButton(
                onClick = onNavigateToCart
            ) {
                Icon(
                    imageVector = PhosphorIcons.Regular.ShoppingCartSimple,
                    contentDescription = "Cart"
                )
            }
        }
    ) {
        if (state.isLoading) CustomLoading()
        else {
            ProductsContent(
                state.products,
                state.categories,
                state.selectedCategory,
                viewModel::onProductSelected,
                viewModel::onCategorySelected,
                viewModel::onFavoriteClicked
            )
        }
    }
}

@Composable
private fun ProductsContent(
    products: List<UiProductModel>,
    categories: List<String>,
    selectedCategory: String?,
    onProductSelected: (Int) -> Unit,
    onCategorySelected: (String?) -> Unit,
    onFavoriteClicked: (Int) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        CategoryList(categories, selectedCategory, onCategorySelected)

        ProductsList(products, onProductSelected, onFavoriteClicked)
    }
}

@Composable
private fun ProductsList(
    products: List<UiProductModel>,
    onClick: (Int) -> Unit,
    onFavoriteClicked: (Int) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(AppTheme.spacings.m),
        horizontalArrangement = Arrangement.spacedBy(AppTheme.spacings.m),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
    ) {
        items(products) { item ->
            ProductItemContent(
                item = item,
                onClick = onClick,
                onFavoriteClicked = onFavoriteClicked
            )
        }
    }
}

@Composable
private fun ProductItemContent(
    item: UiProductModel,
    onClick: (Int) -> Unit,
    onFavoriteClicked: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceContainer, RoundedCornerShape(10.dp))
            .padding(AppTheme.spacings.sm)
            .clickable {
                onClick(item.id)
            },
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
    ) {
        val imageModifier = Modifier
            .aspectRatio(.8f)
            .clip(
                RoundedCornerShape(12.dp)
            )

        if (LocalInspectionMode.current) {
            Box(
                modifier = imageModifier.background(AppTheme.color.primary)
            )
        } else {
            AsyncImage(
                model = item.image,
                contentDescription = item.title,
                modifier = imageModifier.background(AppTheme.color.gray50),
                contentScale = ContentScale.Fit
            )
        }


        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Text(
                text = item.title,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(AppTheme.spacings.xs))
            Text(
                text = item.category.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = AppTheme.color.gray300
            )
            Spacer(modifier = Modifier.height(AppTheme.spacings.m))

            Row(
                horizontalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
            ) {
                Text(
                    text = "${item.price}€",
                    style = MaterialTheme.typography.titleLarge.bold,
                    modifier = Modifier.weight(1f).align(Alignment.CenterVertically),
                )

                IconButton(
                    onClick = { onFavoriteClicked(item.id) },
                ) {
                    Icon(
                        imageVector = if (item.isFavorite) FillGroup.Heart else RegularGroup.Heart,
                        contentDescription = null
                    )
                }
            }
        }
    }
}

@Composable
private fun CategoryList(
    categories: List<String>,
    selectedCategory: String?,
    onSelect: (String?) -> Unit
) {
    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(AppTheme.spacings.m),
        contentPadding = PaddingValues(AppTheme.spacings.m)
    ) {
        items(categories) { item ->
            Box(
                modifier = Modifier
                    .clickable {
                        onSelect(if (item == selectedCategory) null else item)
                    }
                    .background(
                        color = if (item == selectedCategory) AppTheme.color.primary else MaterialTheme.colorScheme.surfaceVariant,
                        shape = AppTheme.shape.buttonShape
                    )
                    .padding(AppTheme.spacings.m)
            ) {
                Text(
                    text = item.uppercase(),
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (item == selectedCategory) AppTheme.color.white else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun PreviewContent() {
    ProductsContent(
        products = listOf(
            UiProductModel(
                id = 1,
                title = "Product 1",
                price = 10.0f,
                image = "",
                category = "Category 1",
                isFavorite = false
            ),
            UiProductModel(
                id = 2,
                title = "Product 2",
                price = 20.0f,
                image = "",
                category = "Category 2",
                isFavorite = true
            ),
            UiProductModel(
                id = 2,
                title = "Product 2",
                price = 20.0f,
                image = "",
                category = "Category 2",
                isFavorite = true
            ),
            UiProductModel(
                id = 2,
                title = "Product 2",
                price = 20.0f,
                image = "",
                category = "Category 2",
                isFavorite = true
            ),
        ),
        selectedCategory = "Category 1",
        categories = listOf("Category 1", "Category 2"),
        onProductSelected = {},
        onCategorySelected = {},
        onFavoriteClicked = {}
    )
}

@Composable
@Preview(showBackground = true)
private fun ProductsLightPreview() {
    BasePreview {
        PreviewContent()
    }
}

@Composable
@Preview(showBackground = true)
private fun ProductsDarkPreview() {
    BasePreview(darkTheme = true) {
        PreviewContent()
    }
}

