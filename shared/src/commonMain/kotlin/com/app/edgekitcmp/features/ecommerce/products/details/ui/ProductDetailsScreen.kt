package com.app.edgekitcmp.features.ecommerce.products.details.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.adamglin.PhosphorIcons
import com.adamglin.phosphoricons.BoldGroup
import com.adamglin.phosphoricons.FillGroup
import com.adamglin.phosphoricons.Regular
import com.adamglin.phosphoricons.RegularGroup
import com.adamglin.phosphoricons.fill.Heart
import com.adamglin.phosphoricons.regular.Heart
import com.adamglin.phosphoricons.regular.ShoppingCartSimple
import com.app.edgekitcmp.core.ui.component.button.CustomButton
import com.app.edgekitcmp.core.ui.component.loading.CustomLoading
import com.app.edgekitcmp.core.ui.component.scaffold.CustomScaffold
import com.app.edgekitcmp.core.ui.preview.BasePreview
import com.app.edgekitcmp.core.ui.theme.AppTheme
import com.app.edgekitcmp.core.ui.theme.bold
import com.app.edgekitcmp.features.ecommerce.products.details.ui.model.ProductDetailsUiState
import com.app.edgekitcmp.features.ecommerce.products.details.ui.model.UiProductDetailsModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ProductDetailsScreen(
    onBack: () -> Unit,
    onNavigateToCart: () -> Unit,
    viewModel: ProductDetailsViewModel = koinViewModel()
) {
    val state by viewModel.stateFlow.collectAsState(initial = ProductDetailsUiState(isLoading = true))

    CustomScaffold(
        title = "Product Details",
        onBack = onBack,
        snackbarEventFlow = viewModel.eventsFlow,
        actions = {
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
            state.product?.let { product ->
                ProductDetailsContent(
                    product = product,
                    onAddToCart = viewModel::onAddToCart,
                    onFavoriteClicked = viewModel::onFavoriteClicked
                )
            }
        }
    }
}

@Composable
private fun ProductDetailsContent(
    product: UiProductDetailsModel,
    onAddToCart: (Int) -> Unit,
    onFavoriteClicked: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(bottom = AppTheme.spacings.m),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
    ) {
        val imageModifier = Modifier
            .fillMaxHeight(.5f)
            .fillMaxWidth()

        if (LocalInspectionMode.current) {
            Box(modifier = imageModifier.background(AppTheme.color.primary))
        } else {
            AsyncImage(
                model = product.image,
                contentDescription = product.title,
                modifier = imageModifier,
                contentScale = ContentScale.Fit
            )
        }

        Column(
            modifier = Modifier
                .padding(horizontal = AppTheme.spacings.m)
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = product.title,
                        style = MaterialTheme.typography.titleLarge
                    )
                    Spacer(modifier = Modifier.height(AppTheme.spacings.xs))
                    Text(
                        text = product.category.uppercase(),
                        style = MaterialTheme.typography.titleSmall,
                        color = AppTheme.color.gray300
                    )
                    Spacer(modifier = Modifier.height(AppTheme.spacings.m))
                    Text(
                        text = "${product.price}€",
                        style = MaterialTheme.typography.headlineMedium.bold
                    )
                }

                IconButton(
                    onClick = {
                        onFavoriteClicked()
                    },
                    modifier = Modifier
                        .background(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = CircleShape
                        )
                ) {
                    Icon(
                        imageVector = if (product.isFavorite) FillGroup.Heart else RegularGroup.Heart,
                        contentDescription = null
                    )
                }
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.s)
            ) {
                Text(
                    text = "Sizes",
                    style = MaterialTheme.typography.labelMedium
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
                ) {
                    listOf("S", "M", "L").forEach { size ->
                        val isSelected = product.size == size
                        Text(
                            text = size,
                            style = MaterialTheme.typography.bodyMedium,
                            color = if (isSelected) AppTheme.color.white else AppTheme.color.black,
                            modifier = Modifier
                                .background(
                                    if (isSelected) AppTheme.color.primary else MaterialTheme.colorScheme.surfaceVariant,
                                ).padding(
                                    horizontal = AppTheme.spacings.m,
                                    vertical = AppTheme.spacings.sm,
                                )
                        )
                    }
                }
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.s)
            ) {
                Text(
                    text = "Color",
                    style = MaterialTheme.typography.labelMedium
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
                ) {
                    listOf(
                        ("Red" to AppTheme.color.red),
                        ("Green" to AppTheme.color.green),
                        ("Blue" to AppTheme.color.secondary),
                        ("Yellow" to AppTheme.color.orange)
                    ).forEach { color ->
                        val isSelected = product.color == color.first
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(
                                    color = color.second,
                                    CircleShape
                                ).border(
                                    2.dp,
                                    if (isSelected) AppTheme.color.primary else AppTheme.color.gray300,
                                    CircleShape
                                )
                        )
                    }
                }
            }

            Text(
                text = product.description,
                style = MaterialTheme.typography.labelMedium,
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            )
        }

        CustomButton(
            label = "Add to cart",
            onClick = {
                onAddToCart(product.id)
            },
            leadingIcon = {
                Icon(
                    imageVector = RegularGroup.ShoppingCartSimple,
                    contentDescription = null
                )
            },
            modifier = Modifier
                .padding(horizontal = AppTheme.spacings.m)
                .fillMaxWidth()
        )
    }
}

@Composable
private fun ProductDetailsPreviewContent() {
    ProductDetailsContent(
        product = UiProductDetailsModel(
            id = 1,
            title = "Product 1",
            price = 10.0f,
            description = "Description",
            category = "Category",
            image = "",
            isFavorite = false,
            color = "Red",
            size = "M"
        ),
        onAddToCart = {},
        onFavoriteClicked = {}
    )
}

@Composable
@Preview(showBackground = true)
private fun DetailsLightPreview() {
    BasePreview {
        ProductDetailsPreviewContent()
    }
}

@Composable
@Preview(showBackground = true)
private fun DetailsDarkPreview() {
    BasePreview(darkTheme = true) {
        ProductDetailsPreviewContent()
    }
}