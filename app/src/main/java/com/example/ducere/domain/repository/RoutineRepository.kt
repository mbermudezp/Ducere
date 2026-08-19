package com.example.ducere.domain.repository

import com.example.ducere.domain.model.MainRoutine
import com.example.ducere.domain.model.SecondaryRoutine
import kotlinx.coroutines.flow.Flow

interface RoutineRepository {
    fun getMainRoutine(): Flow<MainRoutine>
    fun getSecondaryRoutineById(id: String): Flow<SecondaryRoutine?>
}
