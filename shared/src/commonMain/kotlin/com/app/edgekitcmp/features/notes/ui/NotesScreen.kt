package com.app.edgekitcmp.features.notes.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.adamglin.phosphoricons.RegularGroup
import com.adamglin.phosphoricons.regular.GridFour
import com.adamglin.phosphoricons.regular.MagnifyingGlass
import com.adamglin.phosphoricons.regular.Plus
import com.adamglin.phosphoricons.regular.TextT
import com.app.edgekitcmp.core.ui.component.loading.CustomLoading
import com.app.edgekitcmp.core.ui.component.scaffold.CustomScaffold
import com.app.edgekitcmp.core.ui.preview.BasePreview
import com.app.edgekitcmp.core.ui.theme.AppTheme
import com.app.edgekitcmp.core.ui.theme.bold
import com.app.edgekitcmp.features.notes.ui.model.UiNotesActions
import com.app.edgekitcmp.features.notes.ui.model.UiNotesItem
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun NotesScreen(
    viewModel: NotesViewModel = koinViewModel(),
    actions: UiNotesActions,
    onBack: () -> Unit
) {
    val state by viewModel.stateFlow.collectAsState()

    CustomScaffold(
        title = "Notes",
        snackbarEventFlow = viewModel.eventsFlow,
        onBack = onBack,
    ) {
        if (state.isLoading) CustomLoading()
        else {
            NotesContent(
                notes = state.notes,
                tags = state.tags,
                actions = actions
            )
        }
    }
}

@Composable
private fun NotesContent(
    notes: List<UiNotesItem>,
    tags: List<String>,
    actions: UiNotesActions
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(AppTheme.spacings.m),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.l)
    ) {
        item {
            Column(
                modifier = Modifier
                    .clickable { actions.onTextNoteClicked() }
                    .background(color = MaterialTheme.colorScheme.surfaceContainer)
                    .padding(AppTheme.spacings.m)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Icon(
                        imageVector = RegularGroup.TextT,
                        contentDescription = null,
                        modifier = Modifier
                            .background(
                                color = MaterialTheme.colorScheme.surfaceVariant
                            )
                            .padding(AppTheme.spacings.s)
                    )

                    Icon(
                        imageVector = RegularGroup.Plus,
                        contentDescription = null,
                        modifier = Modifier
                            .padding(AppTheme.spacings.s)
                    )
                }
                Spacer(modifier = Modifier.height(AppTheme.spacings.l))
                Text(
                    text = "Text Note",
                    style = MaterialTheme.typography.titleLarge.bold
                )
                Spacer(modifier = Modifier.height(AppTheme.spacings.xs))
                Text(
                    text = "Write down and save your thoughts",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }

        stickyHeader {
            Row(
                horizontalArrangement = Arrangement.spacedBy(AppTheme.spacings.s)
            ) {
                Text(
                    text = "Your notes",
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.weight(1f).align(Alignment.CenterVertically)
                )

                IconButton(
                    onClick = {

                    },
                    modifier = Modifier.background(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = CircleShape
                    )
                ) {
                    Icon(imageVector = RegularGroup.GridFour, contentDescription = null)
                }

                IconButton(
                    onClick = {

                    },
                    modifier = Modifier.background(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = CircleShape
                    )
                ) {
                    Icon(imageVector = RegularGroup.MagnifyingGlass, contentDescription = null)
                }
            }
        }

        if (tags.isNotEmpty()) {
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(AppTheme.spacings.s)
                ) {
                    items(tags) { tag ->
                        Text(
                            text = tag,
                            modifier = Modifier
                                .background(
                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                )
                                .padding(AppTheme.spacings.m)
                        )
                    }
                }
            }
        }
    }
}

@Composable
@Preview
private fun LightPreview() {
    BasePreview {
        NotesContent(
            notes = emptyList(),
            tags = listOf(
                "All",
                "Tag 2",
                "Tag 3",
                "Tag 4",
                "Tag 5",
                "Tag 6",
                "Tag 7",
                "Tag 8",
                "Tag 9",
                "Tag 10"
            ),
            actions = UiNotesActions(
                onNoteClicked = {

                },
                onTextNoteClicked = {

                },
                onSearchClicked = {

                }
            )
        )
    }
}

@Composable
@Preview
private fun DarkPreview() {
    BasePreview(darkTheme = true) {
        NotesContent(
            notes = emptyList(),
            tags = listOf(
                "Tag 1",
                "Tag 2",
                "Tag 3",
                "Tag 4",
                "Tag 5",
                "Tag 6",
                "Tag 7",
                "Tag 8",
                "Tag 9",
                "Tag 10"
            ),
            actions = UiNotesActions(
                onNoteClicked = {

                },
                onTextNoteClicked = {

                },
                onSearchClicked = {

                }
            )
        )
    }
}

