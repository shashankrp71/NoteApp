package com.rick.notesapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "note")
data class NoteEntity (
    @PrimaryKey
    val id: Int,
    val title: String,
    val description: String,
    val synced: Boolean = false
)
