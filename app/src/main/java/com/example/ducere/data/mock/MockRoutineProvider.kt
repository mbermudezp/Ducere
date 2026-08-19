package com.example.ducere.data.mock

import com.example.ducere.domain.model.MainRoutine
import com.example.ducere.domain.model.RoutineActivity
import com.example.ducere.domain.model.SecondaryRoutine

object MockRoutineProvider {
    
    private val morningActivities = listOf(
        RoutineActivity("m1", "Beber un vaso de agua", 30, "💧", "Asegúrate de que esté a temperatura ambiente.", "https://youtube.com/water-benefit", "Lun", true),
        RoutineActivity("m2", "10 min de meditación", 600, "🧘", "Enfoque en la respiración profunda.", "https://youtube.com/meditation-guide", "Lun", true),
        RoutineActivity("m3", "Desayuno saludable", 1200, "🍳", "Rico en proteínas y fibra.", "", "Mar", false),
        RoutineActivity("m4", "Ejercicio ligero", 900, "🏃", "", "https://youtube.com/light-workout", "Mié", false),
        RoutineActivity("m5", "Ducha e higiene", 900, "🚿", "", "", "Mié", false)
    )
    
    val secondaryRoutines = listOf(
        SecondaryRoutine(
            id = "sr1",
            name = "Rutina de Mañana",
            description = "Empieza el día con energía",
            category = "morning",
            tag = "Bienestar",
            duration = "15 min",
            frequency = "Días seleccionados",
            isGroupedByDays = true,
            selectedDays = listOf("Lun", "Mar", "Mié"),
            activities = morningActivities
        ),
        SecondaryRoutine(
            id = "sr2",
            name = "Rutina de Estudio",
            description = "Enfócate en aprender",
            category = "study",
            tag = "Aprendizaje",
            duration = "45 min",
            frequency = "Diaria",
            isGroupedByDays = false,
            activities = List(4) { RoutineActivity("s$it", "Estudio $it", 2700) }
        ),
        SecondaryRoutine(
            id = "sr3",
            name = "Rutina de Trabajo",
            description = "Máxima productividad",
            category = "work",
            tag = "Productividad",
            duration = "8 h",
            frequency = "Lun - Vie",
            isGroupedByDays = false,
            activities = List(6) { RoutineActivity("w$it", "Trabajo $it", 3600) }
        )
    )
    
    val mainRoutine = MainRoutine(
        id = "mr1",
        name = "Mi rutina",
        description = "Mi organización diaria",
        schedule = "06:30 - 22:30",
        days = "Lun - Vie",
        totalTime = "8 h 30 min",
        secondaryRoutines = secondaryRoutines
    )

    fun getSecondaryRoutineById(id: String): SecondaryRoutine? {
        return secondaryRoutines.find { it.id == id }
    }
}
