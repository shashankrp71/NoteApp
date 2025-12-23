package com.rick.notesapp.data.dao

import androidx.room.Dao
import androidx.room.Query
import com.rick.notesapp.data.model.NoteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface NotesDao {
    @Query("Select * from note")
    fun getAllNotes(): Flow<List<NoteEntity>>
}