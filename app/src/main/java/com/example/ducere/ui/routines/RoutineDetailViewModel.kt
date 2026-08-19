package com.example.ducere.ui.routines

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ducere.domain.model.SecondaryRoutine
import com.example.ducere.domain.usecase.GetSecondaryRoutineUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RoutineDetailViewModel @Inject constructor(
    private val getSecondaryRoutineUseCase: GetSecondaryRoutineUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<RoutineDetailState>(RoutineDetailState.Loading)
    val state: StateFlow<RoutineDetailState> = _state.asStateFlow()

    fun loadRoutineDetail(id: String) {
        viewModelScope.launch {
            getSecondaryRoutineUseCase(id).collect { routine ->
                if (routine != null) {
                    _state.value = RoutineDetailState.Success(routine)
                } else {
                    _state.value = RoutineDetailState.Error("Rutina no encontrada")
                }
            }
        }
    }

    fun toggleActivity(activityId: String) {
        val currentState = _state.value
        if (currentState is RoutineDetailState.Success) {
            val updatedActivities = currentState.routine.activities.map {
                if (it.id == activityId) it.copy(isCompleted = !it.isCompleted) else it
            }
            _state.value = currentState.copy(
                routine = currentState.routine.copy(activities = updatedActivities)
            )
        }
    }
}

sealed class RoutineDetailState {
    object Loading : RoutineDetailState()
    data class Success(val routine: SecondaryRoutine) : RoutineDetailState()
    data class Error(val message: String) : RoutineDetailState()
}
