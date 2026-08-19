package com.example.ducere.ui.routines

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.ducere.domain.model.SecondaryRoutine
import com.example.ducere.ui.routines.components.AddActivityBottomSheet
import com.example.ducere.ui.routines.components.DetailedActivityItem
import com.example.ducere.ui.routines.components.SelectDayBottomSheet

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RoutineDetailScreen(
    routineId: String,
    onNavigateBack: () -> Unit,
    viewModel: RoutineDetailViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    var showAddActivitySheet by remember { mutableStateOf(false) }
    var showDaySelectionSheet by remember { mutableStateOf(false) }
    
    LaunchedEffect(routineId) {
        viewModel.loadRoutineDetail(routineId)
    }
    
    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            CenterAlignedTopAppBar(
                title = { 
                    val title = (state as? RoutineDetailState.Success)?.routine?.name ?: ""
                    Text(title, fontWeight = FontWeight.Bold, fontSize = 20.sp) 
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                },
                actions = {
                    IconButton(onClick = { /* TODO: More options */ }) {
                        Icon(Icons.Default.MoreVert, contentDescription = "Opciones")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        bottomBar = {
            if (state is RoutineDetailState.Success) {
                val routine = (state as RoutineDetailState.Success).routine
                val hasAnyCompleted = routine.activities.any { it.isCompleted }
                val buttonText = if (hasAnyCompleted) "Continuar Rutina" else "Iniciar Rutina"
                
                Box(modifier = Modifier.padding(16.dp).navigationBarsPadding()) {
                    Button(
                        onClick = { 
                            if (routine.isGroupedByDays) {
                                showDaySelectionSheet = true
                            } else {
                                // Iniciar rutina directa
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFA000))
                    ) {
                        Icon(Icons.Default.PlayArrow, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (routine.isGroupedByDays && !hasAnyCompleted) 
                                "Seleccionar día e Iniciar" 
                            else buttonText, 
                            fontSize = 18.sp, 
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        },
        containerColor = Color(0xFFFBFBFB)
    ) { padding ->
        when (val currentState = state) {
            is RoutineDetailState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is RoutineDetailState.Success -> {
                val routine = currentState.routine
                DetailContent(
                    routine = routine, 
                    paddingValues = padding,
                    onAddActivityClick = { showAddActivitySheet = true },
                    onToggleActivity = { viewModel.toggleActivity(it) }
                )

                if (showAddActivitySheet) {
                    AddActivityBottomSheet(
                        routine = routine,
                        onDismiss = { showAddActivitySheet = false },
                        onSave = { _, _, _, _, _, _ ->
                            showAddActivitySheet = false
                        }
                    )
                }

                if (showDaySelectionSheet) {
                    SelectDayBottomSheet(
                        routine = routine,
                        onDismiss = { showDaySelectionSheet = false },
                        onDaySelected = { _ ->
                            showDaySelectionSheet = false
                        }
                    )
                }
            }
            is RoutineDetailState.Error -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = currentState.message, color = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}

@Composable
private fun DetailContent(
    routine: SecondaryRoutine, 
    paddingValues: PaddingValues,
    onAddActivityClick: () -> Unit,
    onToggleActivity: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(8.dp))
            
            Surface(
                color = Color(0xFFE8F5E9),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.LocalOffer, null, tint = Color(0xFF4CAF50), modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(routine.tag, color = Color(0xFF4CAF50), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
            }
            
            Spacer(modifier = Modifier.height(20.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                StatItem(Icons.Default.Timer, routine.duration, Color(0xFF9575CD))
                StatItem(Icons.AutoMirrored.Filled.Assignment, "${routine.activities.size} actividades", Color(0xFFFFAB91))
                StatItem(Icons.Default.Sync, routine.frequency, Color(0xFF64B5F6))
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            val completed = routine.activities.count { it.isCompleted }
            val total = routine.activities.size
            val progress = if (total > 0) completed.toFloat() / total else 0f
            
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9C4).copy(alpha = 0.5f)),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.WbSunny, null, tint = Color(0xFFFFA000), modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Text("Progreso de hoy", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF795548))
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier.fillMaxWidth().height(10.dp),
                        color = Color(0xFFFFA000),
                        trackColor = Color.White,
                        strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "$completed de $total completadas (${(progress * 100).toInt()}%)",
                        modifier = Modifier.align(Alignment.End),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "ACTIVIDADES", 
                    style = MaterialTheme.typography.labelLarge, 
                    fontWeight = FontWeight.Black,
                    color = Color.Gray,
                    letterSpacing = 1.sp
                )
                TextButton(onClick = onAddActivityClick) {
                    Icon(Icons.Default.Add, null, tint = Color(0xFFFFA000), modifier = Modifier.size(20.dp))
                    Text("Agregar", color = Color(0xFFFFA000), fontWeight = FontWeight.Bold)
                }
            }
        }
        
        if (routine.isGroupedByDays) {
            routine.selectedDays.forEach { day ->
                item(key = "header_$day") {
                    Surface(
                        color = Color(0xFFF0F0F0),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.padding(top = 8.dp)
                    ) {
                        Text(
                            text = day,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.DarkGray
                        )
                    }
                }
                
                val dayActivities = routine.activities.filter { it.day == day }
                if (dayActivities.isEmpty()) {
                    item {
                        Text(
                            "Sin actividades para este día",
                            modifier = Modifier.padding(start = 16.dp, top = 4.dp, bottom = 8.dp),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.LightGray
                        )
                    }
                } else {
                    items(dayActivities, key = { it.id }) { activity ->
                        DetailedActivityItem(
                            activity = activity, 
                            onToggle = { onToggleActivity(activity.id) },
                            onDelete = { /* TODO */ }
                        )
                    }
                }
            }
        } else {
            items(routine.activities, key = { it.id }) { activity ->
                DetailedActivityItem(
                    activity = activity, 
                    onToggle = { onToggleActivity(activity.id) },
                    onDelete = { /* TODO */ }
                )
            }
        }
        
        item {
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@Composable
private fun StatItem(icon: ImageVector, text: String, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = color, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(text, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = Color.DarkGray)
    }
}
