package com.example.ducere.ui.routines

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.ducere.ui.routines.components.AddRoutineBottomSheet
import com.example.ducere.ui.routines.components.MainRoutineCard
import com.example.ducere.ui.routines.components.SecondaryRoutineCard

@Composable
fun RoutinesScreen(
    onNavigateToDetail: (String) -> Unit,
    onNavigateToManage: () -> Unit,
    viewModel: RoutinesViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    var showAddRoutineSheet by remember { mutableStateOf(false) }
    
    if (showAddRoutineSheet) {
        AddRoutineBottomSheet(
            onDismiss = { showAddRoutineSheet = false },
            onSave = { _, _, _ ->
                showAddRoutineSheet = false
            }
        )
    }

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddRoutineSheet = true },
                containerColor = Color(0xFFFFA000),
                contentColor = Color.White,
                modifier = Modifier.padding(bottom = 8.dp, end = 8.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar Rutina")
            }
        }
    ) { padding ->
        when (val currentState = state) {
            is RoutinesState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is RoutinesState.Success -> {
                val mainRoutine = currentState.mainRoutine
                
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .statusBarsPadding()
                        .padding(horizontal = 16.dp)
                ) {
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    MainRoutineCard(
                        mainRoutine = mainRoutine,
                        onClick = onNavigateToManage
                    )
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    Text(
                        text = "Rutinas Secundarias",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(bottom = 16.dp)
                    ) {
                        items(
                            items = mainRoutine.secondaryRoutines,
                            key = { it.id }
                        ) { routine ->
                            SecondaryRoutineCard(
                                routine = routine,
                                onClick = { onNavigateToDetail(routine.id) }
                            )
                        }
                    }
                }
            }
            is RoutinesState.Error -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = currentState.message, color = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}
