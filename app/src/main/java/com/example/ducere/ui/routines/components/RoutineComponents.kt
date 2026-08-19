package com.example.ducere.ui.routines.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.filled.Notes
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ducere.domain.model.MainRoutine
import com.example.ducere.domain.model.RoutineActivity
import com.example.ducere.domain.model.SecondaryRoutine

@Composable
fun MainRoutineCard(
    mainRoutine: MainRoutine,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var isActive by remember { mutableStateOf(true) }

    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isActive) 
                MaterialTheme.colorScheme.primaryContainer 
            else 
                MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text(
                        text = mainRoutine.name,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (isActive) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = mainRoutine.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (isActive) MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f) else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                    )
                }
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = if (isActive) "Activa" else "Inactiva",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = if (isActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Switch(
                        checked = isActive,
                        onCheckedChange = { isActive = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = MaterialTheme.colorScheme.primary
                        )
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Grid de Información
            Row(modifier = Modifier.fillMaxWidth()) {
                InfoItem(
                    label = "Horario",
                    value = mainRoutine.schedule,
                    modifier = Modifier.weight(1f),
                    isActive = isActive
                )
                InfoItem(
                    label = "Días",
                    value = mainRoutine.days,
                    modifier = Modifier.weight(1f),
                    isActive = isActive
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(modifier = Modifier.fillMaxWidth()) {
                InfoItem(
                    label = "Rutinas",
                    value = "${mainRoutine.secondaryRoutines.size} rutinas",
                    modifier = Modifier.weight(1f),
                    isActive = isActive
                )
                InfoItem(
                    label = "Tiempo",
                    value = mainRoutine.totalTime,
                    modifier = Modifier.weight(1f),
                    isActive = isActive
                )
            }
        }
    }
}

@Composable
private fun InfoItem(
    label: String,
    value: String,
    isActive: Boolean,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = if (isActive) MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.6f) else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            color = if (isActive) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 15.sp
        )
    }
}

@Composable
fun SecondaryRoutineCard(
    routine: SecondaryRoutine,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val (icon, color) = remember(routine.category) {
        when (routine.category) {
            "morning" -> Icons.Default.WbSunny to Color(0xFFFFE082)
            "study" -> Icons.AutoMirrored.Filled.MenuBook to Color(0xFFBBDEFB)
            "work" -> Icons.Default.Work to Color(0xFFFFCCBC)
            "exercise" -> Icons.Default.FitnessCenter to Color(0xFFB2DFDB)
            "night" -> Icons.Default.NightsStay to Color(0xFFD1C4E9)
            else -> Icons.AutoMirrored.Filled.List to Color(0xFFF5F5F5)
        }
    }

    val iconTint = remember(color) { color.darken(0.5f) }
    val backgroundColor = remember(color) { color.copy(alpha = 0.3f) }

    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(56.dp),
                shape = RoundedCornerShape(12.dp),
                color = backgroundColor
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = iconTint,
                        modifier = Modifier.size(30.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = routine.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${routine.activities.size} actividades",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
            
            IconButton(onClick = onClick) {
                Icon(
                    imageVector = Icons.Default.PlayArrow,
                    contentDescription = "Iniciar",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}

@Composable
fun DetailedActivityItem(
    activity: RoutineActivity,
    onToggle: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (activity.isCompleted) Color(0xFFF9F9F9) else Color.White
        ),
        border = if (!activity.isCompleted) BorderStroke(1.dp, Color(0xFFEEEEEE)) else null,
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Checkbox/Status Icon
            Surface(
                modifier = Modifier
                    .size(28.dp)
                    .clickable { onToggle() },
                shape = RoundedCornerShape(8.dp),
                color = if (activity.isCompleted) Color(0xFF81C784) else Color.White,
                border = if (!activity.isCompleted) BorderStroke(2.dp, Color(0xFFDDDDDD)) else null
            ) {
                if (activity.isCompleted) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.padding(4.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            // Emoji + Title + Time
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable { onToggle() }
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = activity.emoji,
                        fontSize = 18.sp,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text(
                        text = activity.name,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium,
                        color = if (activity.isCompleted) Color.LightGray else Color.Black,
                        textDecoration = if (activity.isCompleted) TextDecoration.LineThrough else null
                    )
                    
                    // Indicators for description and video
                    if (activity.description.isNotEmpty()) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(Icons.AutoMirrored.Filled.Notes, null, tint = Color.LightGray, modifier = Modifier.size(14.dp))
                    }
                    if (activity.videoUrl.isNotEmpty()) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(Icons.Default.PlayCircleOutline, null, tint = Color.LightGray, modifier = Modifier.size(14.dp))
                    }
                }
                Text(
                    text = activity.durationFormatted,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
            
            // Delete Icon
            IconButton(onClick = onDelete, modifier = Modifier.size(24.dp)) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Eliminar",
                    tint = Color.LightGray,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddRoutineBottomSheet(
    onDismiss: () -> Unit,
    onSave: (name: String, category: String, days: List<String>) -> Unit
) {
    var routineName by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("study") }
    var isGroupingEnabled by remember { mutableStateOf(true) }
    val selectedDays = remember { mutableStateListOf("Lun", "Mar", "Mié", "Jue", "Vie") }
    
    val daysOfWeek = listOf("Lun", "Mar", "Mié", "Jue", "Vie", "Sáb", "Dom")
    val categories = listOf(
        Triple("morning", "Mañana", Icons.Default.WbSunny),
        Triple("study", "Estudio", Icons.AutoMirrored.Filled.MenuBook),
        Triple("work", "Trabajo", Icons.Default.Work),
        Triple("exercise", "Ejercicio", Icons.Default.FitnessCenter),
        Triple("night", "Noche", Icons.Default.NightsStay)
    )

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = Color.White,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 32.dp)
        ) {
            // Title
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = null,
                    tint = Color(0xFF9575CD),
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Nueva Rutina Secundaria",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF212121)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Name Input
            Text("Nombre de la rutina", style = MaterialTheme.typography.labelLarge, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = routineName,
                onValueChange = { routineName = it },
                placeholder = { Text("Ej: Rutina de Ejercicio", color = Color.LightGray) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color(0xFFEEEEEE),
                    focusedBorderColor = Color(0xFFFFA000)
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Icon Selector
            Text("Ícono", style = MaterialTheme.typography.labelLarge, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))
            var expanded by remember { mutableStateOf(false) }
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = categories.find { it.first == selectedCategory }?.second ?: "",
                    onValueChange = {},
                    readOnly = true,
                    leadingIcon = {
                        Icon(
                            imageVector = categories.find { it.first == selectedCategory }?.third ?: Icons.AutoMirrored.Filled.List,
                            contentDescription = null,
                            tint = Color.Gray,
                            modifier = Modifier.size(20.dp)
                        )
                    },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier.menuAnchor(ExposedDropdownMenuAnchorType.PrimaryEditable, true).fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = Color(0xFFEEEEEE),
                        focusedBorderColor = Color(0xFFFFA000)
                    )
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false },
                    modifier = Modifier.background(Color.White)
                ) {
                    categories.forEach { category ->
                        DropdownMenuItem(
                            text = { Text(category.second) },
                            onClick = {
                                selectedCategory = category.first
                                expanded = false
                            },
                            leadingIcon = { Icon(category.third, null, modifier = Modifier.size(20.dp)) }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Toggle Section
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFFF9F9F9),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.CalendarMonth, null, tint = Color(0xFF9575CD), modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Agrupar por días",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.weight(1f)
                    )
                    Text("(opcional)", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                    Spacer(modifier = Modifier.width(8.dp))
                    Switch(
                        checked = isGroupingEnabled,
                        onCheckedChange = { isGroupingEnabled = it },
                        colors = SwitchDefaults.colors(checkedTrackColor = Color(0xFFFFA000))
                    )
                }
            }

            if (isGroupingEnabled) {
                Spacer(modifier = Modifier.height(20.dp))
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color(0xFFF9F9F9),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Selecciona los días que aplican:", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            daysOfWeek.take(4).forEach { day ->
                                DayChip(
                                    day = day,
                                    isSelected = selectedDays.contains(day),
                                    onSelectedChange = {
                                        if (it) selectedDays.add(day) else selectedDays.remove(day)
                                    },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            daysOfWeek.drop(4).forEach { day ->
                                DayChip(
                                    day = day,
                                    isSelected = selectedDays.contains(day),
                                    onSelectedChange = {
                                        if (it) selectedDays.add(day) else selectedDays.remove(day)
                                    },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            Spacer(modifier = Modifier.weight(1f)) // Alignment
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Buttons
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(
                    onClick = onDismiss,
                    modifier = Modifier.height(48.dp).weight(1f),
                    colors = ButtonDefaults.textButtonColors(contentColor = Color.Gray)
                ) {
                    Text("Cancelar", fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Button(
                    onClick = { onSave(routineName, selectedCategory, selectedDays.toList()) },
                    modifier = Modifier.height(48.dp).weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFA000))
                ) {
                    Text("Guardar", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun DayChip(
    day: String,
    isSelected: Boolean,
    onSelectedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .toggleable(
                value = isSelected,
                onValueChange = onSelectedChange,
                role = Role.Checkbox
            ),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, if (isSelected) Color(0xFFFFA000) else Color(0xFFEEEEEE)),
        color = if (isSelected) Color(0xFFFFF9C4).copy(alpha = 0.3f) else Color.White
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 4.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = if (isSelected) Icons.Default.CheckBox else Icons.Default.CheckBoxOutlineBlank,
                contentDescription = null,
                tint = if (isSelected) Color(0xFFFFA000) else Color.LightGray,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(2.dp))
            Text(
                text = day,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                color = if (isSelected) Color(0xFF795548) else Color.DarkGray
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddActivityBottomSheet(
    routine: SecondaryRoutine,
    onDismiss: () -> Unit,
    onSave: (name: String, emoji: String, durationSeconds: Int, description: String, videoUrl: String, day: String?) -> Unit
) {
    var activityName by remember { mutableStateOf("") }
    var selectedEmoji by remember { mutableStateOf("✨") }
    var durationSeconds by remember { mutableStateOf(0) }
    var description by remember { mutableStateOf("") }
    var videoUrl by remember { mutableStateOf("") }
    var selectedDay by remember { mutableStateOf(if (routine.isGroupedByDays) routine.selectedDays.firstOrNull() else null) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 32.dp)
        ) {
            Text(
                text = "Nueva Actividad",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text("Nombre de la actividad", style = MaterialTheme.typography.labelLarge, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = activityName,
                onValueChange = { activityName = it },
                placeholder = { Text("Ej: Beber agua") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // New Duration Picker (Wheel style for seconds/minutes)
            Text("Duración de la tarea", style = MaterialTheme.typography.labelLarge, color = Color.Gray)
            Spacer(modifier = Modifier.height(12.dp))
            
            DurationPicker(onDurationChange = { durationSeconds = it })

            Spacer(modifier = Modifier.height(24.dp))

            Text("Descripción", style = MaterialTheme.typography.labelLarge, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                placeholder = { Text("Añade detalles adicionales...") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                maxLines = 2
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text("Enlace de video (opcional)", style = MaterialTheme.typography.labelLarge, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = videoUrl,
                onValueChange = { videoUrl = it },
                placeholder = { Text("https://youtube.com/...") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                leadingIcon = { Icon(Icons.Default.Link, null, modifier = Modifier.size(18.dp)) }
            )

            if (routine.isGroupedByDays) {
                Spacer(modifier = Modifier.height(16.dp))
                Text("Asignar a un día", style = MaterialTheme.typography.labelLarge, color = Color.Gray)
                Spacer(modifier = Modifier.height(8.dp))
                
                var expanded by remember { mutableStateOf(false) }
                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { expanded = !expanded }
                ) {
                    OutlinedTextField(
                        value = selectedDay ?: "",
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                        modifier = Modifier.menuAnchor(ExposedDropdownMenuAnchorType.PrimaryEditable, true).fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        routine.selectedDays.forEach { day ->
                            DropdownMenuItem(
                                text = { Text(day) },
                                onClick = {
                                    selectedDay = day
                                    expanded = false
                                }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Row(modifier = Modifier.fillMaxWidth()) {
                TextButton(onClick = onDismiss, modifier = Modifier.weight(1f)) {
                    Text("Cancelar")
                }
                Button(
                    onClick = { onSave(activityName, selectedEmoji, durationSeconds, description, videoUrl, selectedDay) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFA000))
                ) {
                    Text("Guardar")
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectDayBottomSheet(
    routine: SecondaryRoutine,
    onDismiss: () -> Unit,
    onDaySelected: (String) -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 32.dp)
        ) {
            Text(
                text = "Seleccionar día para iniciar",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Elige el bloque de actividades que deseas realizar ahora.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(24.dp))

            routine.selectedDays.forEach { day ->
                Surface(
                    onClick = { onDaySelected(day) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFF9F9F9),
                    border = BorderStroke(1.dp, Color(0xFFEEEEEE))
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            modifier = Modifier.size(40.dp),
                            shape = RoundedCornerShape(10.dp),
                            color = Color(0xFFFFF9C4)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(day.take(1), fontWeight = FontWeight.Bold, color = Color(0xFFFFA000))
                            }
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            text = "Actividades de $day",
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(Icons.Default.PlayArrow, null, tint = Color(0xFFFFA000))
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AssignRoutinesBottomSheet(
    allRoutines: List<SecondaryRoutine>,
    assignedRoutineIds: List<String>,
    onDismiss: () -> Unit,
    onSave: (List<String>) -> Unit
) {
    val currentSelection = remember { mutableStateListOf<String>().apply { addAll(assignedRoutineIds) } }
    
    val selectedRoutines = allRoutines.filter { currentSelection.contains(it.id) }
    val unselectedRoutines = allRoutines.filter { !currentSelection.contains(it.id) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        dragHandle = { BottomSheetDefaults.DragHandle() }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 32.dp)
        ) {
            Text(
                text = "Gestionar mi rutina",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Organiza tu plan seleccionando tus bloques diarios.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(24.dp))

            LazyColumn(
                modifier = Modifier.fillMaxWidth().heightIn(max = 450.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // SECCIÓN SELECCIONADAS
                if (selectedRoutines.isNotEmpty()) {
                    item {
                        Text(
                            text = "SELECCIONADAS",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Black,
                            color = Color(0xFFFFA000),
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                    }
                    items(selectedRoutines, key = { "sel_${it.id}" }) { routine ->
                        RoutineSelectionItem(
                            routine = routine,
                            isSelected = true,
                            onToggle = { currentSelection.remove(routine.id) }
                        )
                    }
                }

                // SECCIÓN NO SELECCIONADAS
                if (unselectedRoutines.isNotEmpty()) {
                    item {
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "DISPONIBLES",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Black,
                            color = Color.Gray,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                    }
                    items(unselectedRoutines, key = { "unsel_${it.id}" }) { routine ->
                        RoutineSelectionItem(
                            routine = routine,
                            isSelected = false,
                            onToggle = { currentSelection.add(routine.id) }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { onSave(currentSelection.toList()) },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFA000))
            ) {
                Text("Guardar cambios", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun RoutineSelectionItem(
    routine: SecondaryRoutine,
    isSelected: Boolean,
    onToggle: () -> Unit
) {
    Surface(
        onClick = onToggle,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = if (isSelected) Color(0xFFFFF9C4).copy(alpha = 0.2f) else Color(0xFFF9F9F9),
        border = BorderStroke(1.dp, if (isSelected) Color(0xFFFFA000) else Color(0xFFEEEEEE))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = isSelected,
                onCheckedChange = null,
                colors = CheckboxDefaults.colors(checkedColor = Color(0xFFFFA000))
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(routine.name, fontWeight = FontWeight.SemiBold)
                Text("${routine.activities.size} actividades", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }
        }
    }
}

fun Color.darken(factor: Float): Color {
    return Color(
        red = this.red * (1 - factor),
        green = this.green * (1 - factor),
        blue = this.blue * (1 - factor),
        alpha = this.alpha
    )
}
