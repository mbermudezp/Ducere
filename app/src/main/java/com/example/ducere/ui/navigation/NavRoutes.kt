package com.example.ducere.ui.navigation

sealed class NavRoutes(val route: String) {
    object Home : NavRoutes("home")
    object Routines : NavRoutes("routines")
    object RoutineDetail : NavRoutes("routine_detail/{routineId}") {
        fun createRoute(routineId: String) = "routine_detail/$routineId"
    }
    object ManageRoutine : NavRoutes("manage_routine")
}
