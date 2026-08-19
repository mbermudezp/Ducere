package com.example.ducere.domain.model

data class MainRoutine(
    val id: String,
    val name: String,
    val description: String = "",
    val schedule: String = "",
    val days: String = "",
    val totalTime: String = "",
    val secondaryRoutines: List<SecondaryRoutine> = emptyList()
)

data class SecondaryRoutine(
    val id: String,
    val name: String,
    val description: String,
    val category: String = "general",
    val tag: String = "",
    val duration: String = "",
    val frequency: String = "",
    val isGroupedByDays: Boolean = false,
    val selectedDays: List<String> = emptyList(),
    val isActive: Boolean = true,
    val activities: List<RoutineActivity> = emptyList()
)

data class RoutineActivity(
    val id: String,
    val name: String,
    val durationSeconds: Int = 0,
    val emoji: String = "✨",
    val description: String = "",
    val videoUrl: String = "",
    val day: String? = null,
    val isCompleted: Boolean = false
) {
    val durationFormatted: String
        get() {
            val h = durationSeconds / 3600
            val m = (durationSeconds % 3600) / 60
            val s = durationSeconds % 60
            return when {
                h > 0 -> "${h}h ${m}m"
                m > 0 && s > 0 -> "${m}m ${s}s"
                m > 0 -> "${m} min"
                else -> "${s} seg"
            }
        }
}
