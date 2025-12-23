package com.rick.notesapp.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.rick.notesapp.data.dao.NotesDao
import com.rick.notesapp.data.model.NoteEntity

@Database(entities = [NoteEntity::class], exportSchema = false, version = 1)
abstract class AppDataBase : RoomDatabase(){
    abstract fun noteDao(): NotesDao
}