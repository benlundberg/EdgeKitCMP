package com.app.edgekitcmp.features.showcase.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.adamglin.phosphoricons.RegularGroup
import com.adamglin.phosphoricons.regular.CaretRight
import com.app.edgekitcmp.core.ui.component.scaffold.CustomScaffold
import com.app.edgekitcmp.core.ui.preview.BasePreview
import com.app.edgekitcmp.core.ui.theme.AppTheme
import com.app.edgekitcmp.features.showcase.ui.component.description
import com.app.edgekitcmp.features.showcase.ui.component.title
import com.app.edgekitcmp.features.showcase.ui.model.UiShowcaseScenarioType
import com.app.edgekitcmp.resources.Res
import com.app.edgekitcmp.resources.showcase_page_title
import org.jetbrains.compose.resources.stringResource

@Composable
fun ShowcaseScreen(
    onScenarioClicked: (UiShowcaseScenarioType) -> Unit
) =
    CustomScaffold(
        title = stringResource(Res.string.showcase_page_title),
    ) {
        ShowcaseContent(onScenarioClicked)
    }

@Composable
private fun ShowcaseContent(
    onScenarioClicked: (UiShowcaseScenarioType) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize(),
        contentPadding = PaddingValues(AppTheme.spacings.m),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
    ) {
        items(UiShowcaseScenarioType.entries) { item ->
            Row(
                modifier = Modifier
                    .clickable { onScenarioClicked(item) }
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceContainer)
                    .padding(AppTheme.spacings.m)
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.s)
                ) {
                    Text(
                        text = item.title(),
                        style = MaterialTheme.typography.titleLarge
                    )
                    Text(
                        text = item.description(),
                        style = MaterialTheme.typography.titleSmall
                    )
                }

                IconButton(
                    onClick = {

                    }
                ) {
                    Icon(
                        imageVector = RegularGroup.CaretRight,
                        contentDescription = null
                    )
                }
            }
        }
    }
}

@Composable
@Preview
private fun ShowcaseLightPreview() {
    BasePreview {
        ShowcaseContent(
            onScenarioClicked = {}
        )
    }
}

@Composable
@Preview
private fun ShowcaseDarkPreview() {
    BasePreview(darkTheme = true) {
        ShowcaseContent(
            onScenarioClicked = {}
        )
    }
}
