package com.rick.notesapp.data.repository

import com.rick.notesapp.common.utils.Resource
import com.rick.notesapp.data.dao.NotesDao
import com.rick.notesapp.data.model.NoteEntity
import com.rick.notesapp.domain.model.Note
import com.rick.notesapp.domain.repository.NotesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class NotesRepositoryImpl @Inject constructor(
    private val dao: NotesDao
): NotesRepository {

    override fun getAllNotes(): Flow<Resource<List<Note>>> =
        dao.getAllNotes()
        .map {
            items -> items.map { it.toDomain() }
        }.map {
            Resource.Success(it)
        }

}

private fun NoteEntity.toDomain(): Note = Note(id,title,description,synced)