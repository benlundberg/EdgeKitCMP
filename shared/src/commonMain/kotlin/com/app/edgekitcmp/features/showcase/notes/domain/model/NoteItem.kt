package com.app.edgekitcmp.features.showcase.notes.domain.model

data class NoteItem(
    val title: String = "",
    val content: String = "",
    val createdAt: Long? = null,
    val id: Int? = null,
)