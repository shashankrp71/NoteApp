package com.rick.notesapp.domain.usecases

import com.rick.notesapp.common.utils.Resource
import com.rick.notesapp.domain.model.Note
import com.rick.notesapp.domain.repository.NotesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetNotesUseCase @Inject constructor(
    val repo: NotesRepository
){
    operator fun invoke(): Flow<Resource<List<Note>>> = repo.getAllNotes()
}