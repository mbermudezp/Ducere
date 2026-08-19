package com.example.ducere.data.repository

import com.example.ducere.data.mock.MockRoutineProvider
import com.example.ducere.domain.model.MainRoutine
import com.example.ducere.domain.model.SecondaryRoutine
import com.example.ducere.domain.repository.RoutineRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class RoutineRepositoryImpl @Inject constructor() : RoutineRepository {
    
    override fun getMainRoutine(): Flow<MainRoutine> = flow {
        emit(MockRoutineProvider.mainRoutine)
    }

    override fun getSecondaryRoutineById(id: String): Flow<SecondaryRoutine?> = flow {
        emit(MockRoutineProvider.getSecondaryRoutineById(id))
    }
}
