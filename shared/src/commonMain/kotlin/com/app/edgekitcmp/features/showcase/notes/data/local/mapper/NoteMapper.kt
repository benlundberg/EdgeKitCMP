package com.app.edgekitcmp.features.showcase.notes.data.local.mapper

import com.app.edgekitcmp.db.NoteEntity
import com.app.edgekitcmp.features.showcase.notes.domain.model.NoteItem
import kotlin.time.Clock

fun NoteEntity.asDomainModel() = NoteItem(
    id = id.toInt(),
    title = title,
    content = content,
    createdAt = createdAt
)