package com.example.ducere.ui.routines

import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.ducere.domain.model.RoutineActivity
import com.example.ducere.domain.model.SecondaryRoutine
import com.example.ducere.ui.routines.components.AssignRoutinesBottomSheet

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ManageRoutineScreen(
    onNavigateBack: () -> Unit,
    viewModel: RoutinesViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    var selectedDay by remember { mutableStateOf("Lun") }
    var showAssignSheet by remember { mutableStateOf(false) }
    
    val daysOfWeek = listOf("Lun", "Mar", "Mié", "Jue", "Vie", "Sáb", "Dom")

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Planificador Semanal", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null)
                    }
                },
                actions = {
                    IconButton(onClick = { /* More */ }) {
                        Icon(Icons.Default.MoreVert, null)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { showAssignSheet = true },
                containerColor = Color(0xFFFFA000),
                contentColor = Color.White,
                icon = { Icon(Icons.Default.Add, null) },
                text = { Text("Asignar Rutina") },
                modifier = Modifier.navigationBarsPadding()
            )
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
                
                if (showAssignSheet) {
                    AssignRoutinesBottomSheet(
                        allRoutines = com.example.ducere.data.mock.MockRoutineProvider.secondaryRoutines,
                        assignedRoutineIds = mainRoutine.secondaryRoutines.map { it.id },
                        onDismiss = { showAssignSheet = false },
                        onSave = { _ -> showAssignSheet = false }
                    )
                }

                val routinesForDay = remember(mainRoutine.secondaryRoutines, selectedDay) {
                    mainRoutine.secondaryRoutines.filter { 
                        !it.isGroupedByDays || it.selectedDays.contains(selectedDay) 
                    }.toMutableStateList()
                }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .background(Color(0xFFFBFBFB))
                ) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color.White,
                        shadowElevation = 2.dp
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 12.dp, horizontal = 8.dp),
                            horizontalArrangement = Arrangement.SpaceAround
                        ) {
                            daysOfWeek.forEach { day ->
                                val isSelected = day == selectedDay
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .clickable { selectedDay = day }
                                        .padding(8.dp)
                                ) {
                                    Text(
                                        text = day,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (isSelected) Color(0xFFFFA000) else Color.Gray,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    if (isSelected) {
                                        Box(
                                            modifier = Modifier
                                                .size(6.dp)
                                                .background(Color(0xFFFFA000), CircleShape)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    if (routinesForDay.isEmpty()) {
                        Box(modifier = Modifier.fillMaxSize().weight(1f), contentAlignment = Alignment.Center) {
                            Text("No hay rutinas para este día", color = Color.Gray)
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize().weight(1f),
                            contentPadding = PaddingValues(bottom = 80.dp, start = 20.dp, end = 20.dp, top = 20.dp)
                        ) {
                            routinesForDay.forEachIndexed { index, routine ->
                                if (index == 1 && selectedDay == "Lun") {
                                    item { LiveIndicator() }
                                }

                                item(key = routine.id) {
                                    RoutineHeaderNode(
                                        routine = routine,
                                        isFirst = index == 0,
                                        isLast = index == routinesForDay.size - 1,
                                        onMoveUp = {
                                            if (index > 0) {
                                                val temp = routinesForDay[index]
                                                routinesForDay[index] = routinesForDay[index - 1]
                                                routinesForDay[index - 1] = temp
                                            }
                                        },
                                        onMoveDown = {
                                            if (index < routinesForDay.size - 1) {
                                                val temp = routinesForDay[index]
                                                routinesForDay[index] = routinesForDay[index + 1]
                                                routinesForDay[index + 1] = temp
                                            }
                                        }
                                    )
                                }
                                items(routine.activities, key = { it.id }) { activity ->
                                    ActivityNode(activity)
                                }
                                item {
                                    Spacer(modifier = Modifier.height(24.dp))
                                }
                            }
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

@Composable
private fun LiveIndicator() {
    val infiniteTransition = rememberInfiniteTransition(label = "live_pulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 2f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse_scale"
    )
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.6f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse_alpha"
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.width(40.dp),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .scale(scale)
                    .background(Color(0xFF4CAF50).copy(alpha = alpha), CircleShape)
            )
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(Color(0xFF4CAF50), CircleShape)
                    .border(1.dp, Color.White, CircleShape)
            )
        }
        
        Surface(
            color = Color(0xFFE8F5E9),
            shape = RoundedCornerShape(8.dp)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "AHORA",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2E7D32),
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "10:30 AM",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFF2E7D32)
                )
            }
        }
        
        Spacer(modifier = Modifier.width(8.dp))
        HorizontalDivider(
            modifier = Modifier.weight(1f),
            thickness = 1.dp,
            color = Color(0xFF4CAF50).copy(alpha = 0.3f)
        )
    }
}

@Composable
private fun RoutineHeaderNode(
    routine: SecondaryRoutine,
    isFirst: Boolean,
    isLast: Boolean,
    onMoveUp: () -> Unit,
    onMoveDown: () -> Unit
) {
    val isCompleted = routine.activities.all { it.isCompleted } && routine.activities.isNotEmpty()
    val themeColor = if (isCompleted) Color(0xFF4CAF50) else Color(0xFF9575CD)

    Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min), verticalAlignment = Alignment.CenterVertically) {
        Column(
            modifier = Modifier.width(40.dp).fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                modifier = Modifier.size(24.dp),
                shape = CircleShape,
                color = themeColor,
                border = BorderStroke(2.dp, Color.White)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    if (isCompleted) {
                        Icon(Icons.Default.Check, null, tint = Color.White, modifier = Modifier.size(14.dp))
                    } else {
                        Icon(Icons.Default.Add, null, tint = Color.White, modifier = Modifier.size(12.dp))
                    }
                }
            }
            Box(
                modifier = Modifier
                    .width(2.dp)
                    .fillMaxHeight()
                    .background(themeColor.copy(alpha = 0.3f))
            )
        }
        
        Column(modifier = Modifier.weight(1f).padding(bottom = 12.dp)) {
            Text(
                text = routine.name.uppercase(),
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Black,
                color = themeColor,
                letterSpacing = 1.sp
            )
            Text(
                text = if (isCompleted) "Completada" else routine.duration,
                style = MaterialTheme.typography.bodySmall,
                color = if (isCompleted) themeColor else Color.Gray
            )
        }

        Row(modifier = Modifier.padding(bottom = 12.dp)) {
            if (!isFirst) {
                IconButton(onClick = onMoveUp, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Default.ArrowUpward, null, modifier = Modifier.size(18.dp), tint = Color.LightGray)
                }
            }
            if (!isLast) {
                IconButton(onClick = onMoveDown, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Default.ArrowDownward, null, modifier = Modifier.size(18.dp), tint = Color.LightGray)
                }
            }
        }
    }
}

@Composable
private fun ActivityNode(activity: RoutineActivity) {
    val themeColor = if (activity.isCompleted) Color(0xFF4CAF50) else Color(0xFFFFA000)
    val lineColor = Color(0xFF9575CD).copy(alpha = 0.3f)

    Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
        Column(
            modifier = Modifier.width(40.dp).fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .width(2.dp)
                    .fillMaxHeight()
                    .background(lineColor)
            )
        }
        
        Card(
            modifier = Modifier
                .padding(bottom = 8.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (activity.isCompleted) Color(0xFFF1F8E9) else Color.White
            ),
            border = BorderStroke(1.dp, if (activity.isCompleted) Color(0xFFC8E6C9) else Color(0xFFF0F0F0))
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .background(themeColor, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    if (activity.isCompleted) {
                        Icon(Icons.Default.Check, null, tint = Color.White, modifier = Modifier.size(8.dp))
                    }
                }
                
                Spacer(modifier = Modifier.width(12.dp))
                
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${activity.emoji} ${activity.name}",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = if (activity.isCompleted) Color.Gray else Color.Black
                    )
                }
                
                Surface(
                    color = if (activity.isCompleted) Color(0xFFE8F5E9) else Color(0xFFF5F5F5),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = activity.durationFormatted,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (activity.isCompleted) Color(0xFF2E7D32) else Color.DarkGray
                    )
                }
            }
        }
    }
}
