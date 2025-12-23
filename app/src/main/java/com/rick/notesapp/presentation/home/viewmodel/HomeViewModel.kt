package com.rick.notesapp.presentation.home.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rick.notesapp.common.utils.Resource
import com.rick.notesapp.domain.model.Note
import com.rick.notesapp.domain.usecases.GetNotesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.transform
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    getNotesUseCase: GetNotesUseCase
): ViewModel() {

    private val _notesState = getNotesUseCase()
        .transform { resource ->
            when(resource){
                is Resource.Loading -> {

                }
                is Resource.Success ->{
                    emit(resource.data)
                }
                is Resource.Error -> {

                }
            }
        }
    val notesState: StateFlow<List<Note>> = _notesState.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
}