package com.app.edgekitcmp.features.showcase.notes.ui.mapper

import com.app.edgekitcmp.features.showcase.notes.domain.model.NoteItem
import com.app.edgekitcmp.features.showcase.notes.ui.model.UiNoteItem
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Instant

fun NoteItem.asUiModel() = UiNoteItem(
    id = id,
    title = title,
    content = content,
    createdAt = createdAt?.let { Instant.fromEpochMilliseconds(it).toLocalDateTime(TimeZone.currentSystemDefault()).date }
)