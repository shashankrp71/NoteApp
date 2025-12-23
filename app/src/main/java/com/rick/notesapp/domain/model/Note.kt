package com.rick.notesapp.domain.model

data class Note (
    val id: Int,
    val title: String,
    val description: String,
    val synced: Boolean
)