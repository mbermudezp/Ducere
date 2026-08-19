package com.example.ducere.domain.usecase

import com.example.ducere.domain.model.SecondaryRoutine
import com.example.ducere.domain.repository.RoutineRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetSecondaryRoutineUseCase @Inject constructor(
    private val repository: RoutineRepository
) {
    operator fun invoke(id: String): Flow<SecondaryRoutine?> {
        return repository.getSecondaryRoutineById(id)
    }
}
