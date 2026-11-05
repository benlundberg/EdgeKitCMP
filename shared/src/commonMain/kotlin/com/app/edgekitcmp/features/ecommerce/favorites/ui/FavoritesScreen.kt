package com.app.edgekitcmp.features.ecommerce.favorites.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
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
import com.adamglin.phosphoricons.RegularGroup
import com.adamglin.phosphoricons.regular.ShoppingCartSimple
import com.adamglin.phosphoricons.regular.X
import com.app.edgekitcmp.core.ui.component.button.CustomButton
import com.app.edgekitcmp.core.ui.component.loading.CustomLoading
import com.app.edgekitcmp.core.ui.component.scaffold.CustomScaffold
import com.app.edgekitcmp.core.ui.preview.BasePreview
import com.app.edgekitcmp.core.ui.theme.AppTheme
import com.app.edgekitcmp.core.ui.theme.bold
import com.app.edgekitcmp.features.ecommerce.favorites.ui.model.FavoritesUiState
import com.app.edgekitcmp.features.ecommerce.products.ui.model.UiProductModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun FavoritesScreen(
    viewModel: FavoritesViewModel = koinViewModel(),
    onBack: () -> Unit,
    onProductClick: (Int) -> Unit
) {
    val state by viewModel.stateFlow.collectAsState(FavoritesUiState(isLoading = true))

    CustomScaffold(
        title = "Favorites",
        onBack = onBack,
        snackbarEventFlow = viewModel.eventsFlow
    ) {
        if (state.isLoading) CustomLoading()
        else {
            FavoritesContent(
                items = state.items,
                onItemClick = onProductClick,
                onRemoveClick = viewModel::onRemoveClick,
                onAddToCartClick = viewModel::onAddToCart
            )
        }
    }
}

@Composable
private fun FavoritesContent(
    items: List<UiProductModel>,
    onItemClick: (Int) -> Unit,
    onRemoveClick: (Int) -> Unit,
    onAddToCartClick: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            vertical = AppTheme.spacings.l,
            horizontal = AppTheme.spacings.m
        ),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
    ) {
        items(items) { item ->
            FavoriteItemContent(
                item = item,
                onItemClick = onItemClick,
                onRemoveClick = onRemoveClick,
                onAddToCartClick = onAddToCartClick
            )
        }
    }
}

@Composable
private fun FavoriteItemContent(
    item: UiProductModel,
    onItemClick: (Int) -> Unit,
    onRemoveClick: (Int) -> Unit,
    onAddToCartClick: (Int) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .clip(RoundedCornerShape(10.dp))
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .clickable { onItemClick(item.id) }
            .padding(AppTheme.spacings.m),
        horizontalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
    ) {
        val imageModifier = Modifier
            .weight(.40f)
            .fillMaxHeight()
            .clip(RoundedCornerShape(12.dp))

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
            modifier = Modifier.weight(.60f),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleMedium.bold,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 2,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(AppTheme.spacings.xs))
                    Text(
                        text = item.category.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = AppTheme.color.gray300
                    )
                    Spacer(modifier = Modifier.height(AppTheme.spacings.m))
                    Text(
                        text = "${item.price}€",
                        style = MaterialTheme.typography.titleLarge.bold
                    )
                }

                IconButton(
                    onClick = { onRemoveClick(item.id) },
                    modifier = Modifier.align(Alignment.Top)
                ) {
                    Icon(
                        imageVector = RegularGroup.X,
                        contentDescription = null,
                    )
                }
            }

            CustomButton(
                label = "Add to cart",
                onClick = {
                    onAddToCartClick(item.id)
                },
                leadingIcon = {
                    Icon(
                        imageVector = RegularGroup.ShoppingCartSimple,
                        contentDescription = null
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun FavoritesContentPreview() {
    FavoritesContent(
        items = listOf(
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
                id = 3,
                title = "Product 3",
                price = 30.0f,
                image = "",
                category = "Category 3",
                isFavorite = false
            )
        ),
        onItemClick = {},
        onAddToCartClick = {},
        onRemoveClick = {}
    )
}

@Composable
@Preview(showBackground = true)
private fun FavoritesLightPreview() {
    BasePreview {
        FavoritesContentPreview()
    }
}

@Composable
@Preview(showBackground = true)
private fun FavoritesDarkPreview() {
    BasePreview(darkTheme = true) {
        FavoritesContentPreview()
    }
}