package com.example.ducere.ui.routines

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ducere.domain.model.MainRoutine
import com.example.ducere.domain.usecase.GetMainRoutineUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RoutinesViewModel @Inject constructor(
    private val getMainRoutineUseCase: GetMainRoutineUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<RoutinesState>(RoutinesState.Loading)
    val state: StateFlow<RoutinesState> = _state.asStateFlow()

    init {
        loadRoutines()
    }

    private fun loadRoutines() {
        viewModelScope.launch {
            getMainRoutineUseCase().collect { routine ->
                _state.value = RoutinesState.Success(routine)
            }
        }
    }
}

sealed class RoutinesState {
    object Loading : RoutinesState()
    data class Success(val mainRoutine: MainRoutine) : RoutinesState()
    data class Error(val message: String) : RoutinesState()
}
