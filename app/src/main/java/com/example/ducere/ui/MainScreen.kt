package com.example.ducere.ui

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.ducere.ui.home.HomeScreen
import com.example.ducere.ui.navigation.NavRoutes
import com.example.ducere.ui.routines.ManageRoutineScreen
import com.example.ducere.ui.routines.RoutineDetailScreen
import com.example.ducere.ui.routines.RoutinesScreen

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    
    val items = listOf(
        NavRoutes.Home,
        NavRoutes.Routines
    )

    // Solo mostramos el BottomBar en las pantallas principales
    val showBottomBar = currentDestination?.route in listOf(NavRoutes.Home.route, NavRoutes.Routines.route)

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = Color.White,
                    contentColor = MaterialTheme.colorScheme.primary
                ) {
                    items.forEach { screen ->
                        val isSelected = currentDestination?.hierarchy?.any { it.route == screen.route } == true
                        NavigationBarItem(
                            icon = {
                                Icon(
                                    imageVector = if (screen == NavRoutes.Home) Icons.Default.Home else Icons.AutoMirrored.Filled.List,
                                    contentDescription = null
                                )
                            },
                            label = { Text(if (screen == NavRoutes.Home) "Home" else "Rutinas") },
                            selected = isSelected,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Color(0xFFFFA000),
                                selectedTextColor = Color(0xFFFFA000),
                                unselectedIconColor = Color.Gray,
                                unselectedTextColor = Color.Gray,
                                indicatorColor = Color(0xFFFFF9C4).copy(alpha = 0.5f)
                            )
                        )
                    }
                }
            }
        },
        contentWindowInsets = WindowInsets(0, 0, 0, 0) // No aplicar insets aquí
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = NavRoutes.Home.route,
            modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding())
        ) {
            composable(NavRoutes.Home.route) {
                HomeScreen()
            }
            composable(NavRoutes.Routines.route) {
                RoutinesScreen(
                    onNavigateToDetail = { routineId ->
                        navController.navigate(NavRoutes.RoutineDetail.createRoute(routineId))
                    },
                    onNavigateToManage = {
                        navController.navigate(NavRoutes.ManageRoutine.route)
                    }
                )
            }
            composable(NavRoutes.ManageRoutine.route) {
                ManageRoutineScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(
                route = NavRoutes.RoutineDetail.route,
                arguments = listOf(navArgument("routineId") { type = NavType.StringType })
            ) { backStackEntry ->
                val routineId = backStackEntry.arguments?.getString("routineId") ?: ""
                RoutineDetailScreen(
                    routineId = routineId,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
    }
}
