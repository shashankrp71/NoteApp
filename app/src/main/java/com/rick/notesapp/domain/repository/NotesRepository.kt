package com.rick.notesapp.domain.repository

import com.rick.notesapp.common.utils.Resource
import com.rick.notesapp.domain.model.Note
import kotlinx.coroutines.flow.Flow

interface NotesRepository {
    fun getAllNotes(): Flow<Resource<List<Note>>>
}