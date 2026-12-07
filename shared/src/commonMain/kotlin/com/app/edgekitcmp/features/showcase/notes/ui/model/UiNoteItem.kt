package com.app.edgekitcmp.features.showcase.notes.ui.model

import kotlinx.datetime.LocalDate

data class UiNoteItem(
    val id: Int?,
    val title: String,
    val content: String,
    val createdAt: LocalDate?,
    val isSelected: Boolean = false
)