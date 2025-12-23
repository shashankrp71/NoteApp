package com.rick.notesapp.di

import android.content.Context
import androidx.room.Room
import com.rick.notesapp.data.dao.NotesDao
import com.rick.notesapp.data.db.AppDataBase
import com.rick.notesapp.data.repository.NotesRepositoryImpl
import com.rick.notesapp.domain.repository.NotesRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class FeatureModule {

    @Provides
    @Singleton
    fun provideAppDataBase(@ApplicationContext context: Context): AppDataBase = Room.databaseBuilder(context,AppDataBase::class.java,"notes_db")
        .fallbackToDestructiveMigration()
        .build()

    @Provides
    @Singleton
    fun provideNotesRepository(dao: NotesDao): NotesRepository = NotesRepositoryImpl(dao)

    @Provides
    @Singleton
    fun provideNotesDao(appDataBase: AppDataBase): NotesDao = appDataBase.noteDao()
}