package com.app.edgekitcmp.features.showcase.notes.detail.ui

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.tooling.preview.Preview
import com.adamglin.phosphoricons.RegularGroup
import com.adamglin.phosphoricons.regular.DotsThreeVertical
import com.adamglin.phosphoricons.regular.TrashSimple
import com.app.edgekitcmp.core.ui.component.button.CustomButton
import com.app.edgekitcmp.core.ui.component.input.CustomTextField
import com.app.edgekitcmp.core.ui.component.loading.CustomLoading
import com.app.edgekitcmp.core.ui.component.scaffold.CustomScaffold
import com.app.edgekitcmp.core.ui.preview.BasePreview
import com.app.edgekitcmp.core.ui.theme.AppTheme
import com.app.edgekitcmp.features.showcase.notes.detail.ui.model.NoteDetailUiEvent
import com.app.edgekitcmp.features.showcase.notes.detail.ui.model.NoteDetailUiState
import com.app.edgekitcmp.resources.Res
import com.app.edgekitcmp.resources.gen_delete
import com.app.edgekitcmp.resources.gen_save
import com.app.edgekitcmp.resources.note_detail_title
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun NoteDetailScreen(
    viewModel: NoteDetailViewModel = koinViewModel(),
    onBack: () -> Unit
) {
    val state by viewModel.stateFlow.collectAsState()

    CustomScaffold(
        title = stringResource(Res.string.note_detail_title),
        onBack = {
            viewModel.onSave()
            onBack()
        },
        snackbarEventFlow = viewModel.eventsFlow,
        onEvent = { event ->
            if (event is NoteDetailUiEvent.NoteDeleted) onBack()
        },
        actions = {
            var isExpanded by remember { mutableStateOf(false) }

            Box {
                IconButton(
                    onClick = { isExpanded = true }
                ) {
                    Icon(
                        imageVector = RegularGroup.DotsThreeVertical,
                        contentDescription = "More options"
                    )
                }
                DropdownMenu(
                    expanded = isExpanded,
                    onDismissRequest = { isExpanded = false }
                ) {
                    DropdownMenuItem(
                        text = {
                            Text(
                                stringResource(Res.string.gen_delete),
                                style = MaterialTheme.typography.bodyLarge
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = RegularGroup.TrashSimple,
                                contentDescription = null
                            )
                        },
                        onClick = {
                            viewModel.onDelete()
                            isExpanded = false
                        }
                    )
                }
            }
        }
    ) {
        if (state.isLoading) CustomLoading()
        else {
            NoteDetailContent(
                state = state,
                onTitleChanged = viewModel::onTitleChanged,
                onNoteChanged = viewModel::onNoteChanged,
                onSave = {
                    viewModel.onSave()
                    onBack()
                }
            )
        }
    }
}

@Composable
private fun NoteDetailContent(
    state: NoteDetailUiState,
    onTitleChanged: (String) -> Unit,
    onNoteChanged: (String) -> Unit,
    onSave: () -> Unit
) {
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                detectTapGestures(onTap = {
                    focusManager.clearFocus()
                })
            }
            .padding(AppTheme.spacings.m),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.l)
    ) {
        CustomTextField(
            model = state.titleField,
            onValueChange = onTitleChanged
        )

        CustomTextField(
            model = state.noteField,
            onValueChange = onNoteChanged
        )

        CustomButton(
            label = stringResource(Res.string.gen_save),
            onClick = onSave,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun NoteDetailPreviewContent() {
    NoteDetailContent(
        state = NoteDetailUiState(),
        onTitleChanged = {},
        onNoteChanged = {},
        onSave = {}
    )
}

@Composable
@Preview
private fun NoteDetailLightPreview() {
    BasePreview {
        NoteDetailPreviewContent()
    }
}

@Composable
@Preview
private fun NoteDetailDarkPreview() {
    BasePreview(darkTheme = true) {
        NoteDetailPreviewContent()
    }
}