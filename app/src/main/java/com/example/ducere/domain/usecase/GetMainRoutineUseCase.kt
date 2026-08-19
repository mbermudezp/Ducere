package com.example.ducere.domain.usecase

import com.example.ducere.domain.model.MainRoutine
import com.example.ducere.domain.repository.RoutineRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMainRoutineUseCase @Inject constructor(
    private val repository: RoutineRepository
) {
    operator fun invoke(): Flow<MainRoutine> {
        return repository.getMainRoutine()
    }
}
