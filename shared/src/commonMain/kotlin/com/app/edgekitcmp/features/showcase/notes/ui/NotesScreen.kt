package com.app.edgekitcmp.features.showcase.notes.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.adamglin.phosphoricons.RegularGroup
import com.adamglin.phosphoricons.regular.CheckCircle
import com.adamglin.phosphoricons.regular.NotePencil
import com.adamglin.phosphoricons.regular.TrashSimple
import com.app.edgekitcmp.core.ui.component.backhandler.PlatformBackHandler
import com.app.edgekitcmp.core.ui.component.loading.CustomLoading
import com.app.edgekitcmp.core.ui.component.scaffold.CustomScaffold
import com.app.edgekitcmp.core.ui.preview.BasePreview
import com.app.edgekitcmp.core.ui.theme.AppTheme
import com.app.edgekitcmp.features.showcase.notes.ui.model.UiNoteItem
import com.app.edgekitcmp.resources.Res
import com.app.edgekitcmp.resources.gen_cancel
import com.app.edgekitcmp.resources.gen_delete
import com.app.edgekitcmp.resources.notes_delete_dialog_text
import com.app.edgekitcmp.resources.notes_delete_dialog_title
import com.app.edgekitcmp.resources.notes_selected_count
import com.app.edgekitcmp.resources.notes_title
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun NotesScreen(
    viewModel: NotesViewModel = koinViewModel(),
    onBack: () -> Unit,
    onNoteClick: (Int?) -> Unit
) {
    val state by viewModel.stateFlow.collectAsState()
    val selectedCount = state.notes.count { it.isSelected }
    val isSelectionMode = selectedCount > 0
    var showDeleteDialog by remember { mutableStateOf(false) }

    PlatformBackHandler(enabled = isSelectionMode) { viewModel.onClearSelection() }

    CustomScaffold(
        title = if (isSelectionMode) stringResource(Res.string.notes_selected_count, selectedCount)
        else stringResource(Res.string.notes_title),
        onBack = if (isSelectionMode) viewModel::onClearSelection else onBack,
        snackbarEventFlow = viewModel.eventsFlow,
        floatingActionButton = {
            if (!isSelectionMode) {
                FloatingActionButton(onClick = { onNoteClick(null) }) {
                    Icon(RegularGroup.NotePencil, contentDescription = null)
                }
            }
        },
        actions = {
            if (isSelectionMode) {
                IconButton(onClick = { showDeleteDialog = true }) {
                    Icon(RegularGroup.TrashSimple, contentDescription = "Delete selected")
                }
            }
        }
    ) {
        if (state.isLoading) CustomLoading()
        else NotesContent(
            notes = state.notes,
            onNoteSelected = viewModel::onNoteSelected,
            onNoteClick = onNoteClick
        )
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text(stringResource(Res.string.notes_delete_dialog_title, selectedCount)) },
            text = { Text(stringResource(Res.string.notes_delete_dialog_text)) },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.onDeleteSelected()
                    showDeleteDialog = false
                }) { Text(stringResource(Res.string.gen_delete)) }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) { Text(stringResource(Res.string.gen_cancel)) }
            }
        )
    }
}

@Composable
private fun NotesContent(
    notes: List<UiNoteItem>,
    onNoteSelected: (Int) -> Unit,
    onNoteClick: (Int?) -> Unit
) {
    val haptics = LocalHapticFeedback.current
    val isSelectionMode = notes.any { it.isSelected }
    val shape = RoundedCornerShape(12.dp)

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(AppTheme.spacings.m),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m),
        horizontalArrangement = Arrangement.spacedBy(AppTheme.spacings.m),
    ) {
        items(notes, key = { it.id ?: it.hashCode() }) { note ->
            Box(
                modifier = Modifier
                    .clip(shape)
                    .background(
                        if (note.isSelected) MaterialTheme.colorScheme.surfaceVariant
                        else MaterialTheme.colorScheme.surfaceContainer
                    )
                    .border(
                        width = if (note.isSelected) 2.dp else 1.dp,
                        color = if (note.isSelected) AppTheme.color.primary
                        else MaterialTheme.colorScheme.surfaceContainer,
                        shape = shape
                    )
                    .combinedClickable(
                        onClick = {
                            val id = note.id ?: return@combinedClickable
                            if (isSelectionMode) onNoteSelected(id)   // toggle
                            else onNoteClick(id)                      // open
                        },
                        onLongClick = {
                            val id = note.id ?: return@combinedClickable
                            haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                            onNoteSelected(id)                        // start / toggle
                        }
                    )
            ) {
                Column(
                    modifier = Modifier.padding(AppTheme.spacings.m),
                    verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.s)
                ) {
                    Text(
                        text = note.title,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.fillMaxWidth(),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = note.content,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.fillMaxWidth(),
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                if (note.isSelected) {
                    Icon(
                        imageVector = RegularGroup.CheckCircle, // pick any check icon you have
                        contentDescription = "Selected",
                        tint = AppTheme.color.primary,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(6.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun NotesPreviewContent() {
    NotesContent(
        notes = listOf(
            UiNoteItem(
                id = 1,
                title = "Title",
                content = "Content",
                createdAt = null,
                isSelected = false
            ),
            UiNoteItem(
                id = 2,
                title = "Title",
                content = "Content",
                createdAt = null,
                isSelected = false
            ),
            UiNoteItem(
                id = 3,
                title = "Title",
                content = "Content",
                createdAt = null,
                isSelected = false
            ),
            UiNoteItem(
                id = 4,
                title = "Title",
                content = "Content",
                createdAt = null,
                isSelected = true
            ),
        ),
        onNoteClick = {},
        onNoteSelected = {}
    )
}

@Composable
@Preview
private fun NotesLightPreview() {
    BasePreview { NotesPreviewContent() }
}

@Composable
@Preview
private fun NotesDarkPreview() {
    BasePreview(darkTheme = true) { NotesPreviewContent() }
}