package com.example.ducere.ui.routines.components

import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map

@Composable
fun DurationPicker(
    onDurationChange: (Int) -> Unit
) {
    var minutes by remember { mutableStateOf(0) }
    var seconds by remember { mutableStateOf(0) }

    LaunchedEffect(minutes, seconds) {
        onDurationChange((minutes * 60) + seconds)
    }

    Row(
        modifier = Modifier.fillMaxWidth().height(150.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        WheelPicker(
            count = 60,
            label = "min",
            onValueChange = { minutes = it }
        )
        Spacer(modifier = Modifier.width(32.dp))
        WheelPicker(
            count = 60,
            label = "seg",
            onValueChange = { seconds = it }
        )
    }
}

@Composable
private fun WheelPicker(
    count: Int,
    label: String,
    onValueChange: (Int) -> Unit
) {
    val itemHeight = 40.dp
    val listState = rememberLazyListState(initialFirstVisibleItemIndex = 0)
    val flingBehavior = rememberSnapFlingBehavior(lazyListState = listState)

    LaunchedEffect(listState) {
        snapshotFlow { listState.firstVisibleItemIndex }
            .distinctUntilChanged()
            .collect { onValueChange(it) }
    }

    Box(modifier = Modifier.height(itemHeight * 3).width(80.dp), contentAlignment = Alignment.Center) {
        // Selection indicator (subtle background can be added here)
        
        LazyColumn(
            state = listState,
            flingBehavior = flingBehavior,
            contentPadding = PaddingValues(vertical = itemHeight),
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            items(count) { index ->
                Box(
                    modifier = Modifier.height(itemHeight),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = index.toString().padStart(2, '0'),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = if (listState.firstVisibleItemIndex == index) Color(0xFFFFA000) else Color.LightGray,
                        fontSize = if (listState.firstVisibleItemIndex == index) 24.sp else 18.sp
                    )
                }
            }
        }
        
        Text(
            text = label,
            modifier = Modifier.align(Alignment.CenterEnd).padding(start = 60.dp),
            style = MaterialTheme.typography.labelMedium,
            color = Color.Gray
        )
    }
}
