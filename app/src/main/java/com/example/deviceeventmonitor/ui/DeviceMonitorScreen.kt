package com.example.deviceeventmonitor.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.deviceeventmonitor.model.DeviceEvent
import com.example.deviceeventmonitor.model.Severity
import com.example.deviceeventmonitor.ui.theme.DeviceEventMonitorTheme
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun DeviceMonitorScreen(viewModel: DeviceMonitorViewModel = viewModel()) {
    val events by viewModel.events.collectAsStateWithLifecycle()
    val isMonitoring by viewModel.isMonitoring.collectAsStateWithLifecycle()

    DeviceMonitorContent(
        events = events,
        isMonitoring = isMonitoring,
        onStart = { viewModel.startMonitoring() },
        onStop = { viewModel.stopMonitoring() },
        onClear = { viewModel.clearEvents() }
    )
}

@Composable
fun DeviceMonitorContent(
    events: List<DeviceEvent>,
    isMonitoring: Boolean,
    onStart: () -> Unit,
    onStop: () -> Unit,
    onClear: () -> Unit
) {
    Surface(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .safeDrawingPadding()
                .padding(16.dp)
                .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(20.dp)),
            contentPadding = PaddingValues(12.dp)
        ) {
            item {
                Header(isMonitoring)
                EventCounts(
                    total = events.size,
                    warnings = events.count { it.severity == Severity.WARNING }
                )
                MonitorButtons(
                    isMonitoring = isMonitoring,
                    onStart = onStart,
                    onStop = onStop
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Recent Events",
                        modifier = Modifier.weight(1f),
                        fontWeight = FontWeight.SemiBold
                    )
                    TextButton(
                        onClick = onClear,
                        enabled = events.isNotEmpty()
                    ) {
                        Text("Clear Events")
                    }
                }
                if (events.isEmpty()) {
                    Text(
                        text = if (isMonitoring) "Waiting for events..." else "No events yet",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            items(events, key = { it.id }) { event ->
                EventItem(event)
            }
        }
    }
}

@Composable
fun Header(isMonitoring: Boolean) {
    val colors = MaterialTheme.colorScheme
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
            text = "Device Event Monitor",
            modifier = Modifier.weight(1f),
            fontWeight = FontWeight.SemiBold
        )
        if (isMonitoring) {
            StatusBadge("Monitoring", colors.primaryContainer, colors.onPrimaryContainer)
        } else {
            StatusBadge("Stopped", colors.secondaryContainer, colors.onSecondaryContainer)
        }
    }
}

@Composable
fun EventCounts(total: Int, warnings: Int) {
    val labelColor = MaterialTheme.colorScheme.onSurfaceVariant
    Row(modifier = Modifier.padding(12.dp)) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "$total",
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
            Text("Events received", fontSize = 14.sp, color = labelColor)
        }
        Column(modifier = Modifier.weight(1f)) {
            Text("$warnings", fontSize = 24.sp, fontWeight = FontWeight.SemiBold)
            Text("Warnings", fontSize = 14.sp, color = labelColor)
        }
    }
}

@Composable
fun MonitorButtons(isMonitoring: Boolean, onStart: () -> Unit, onStop: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Button(
            onClick = onStart,
            enabled = !isMonitoring,
            modifier = Modifier
                .weight(1f)
                .heightIn(min = 48.dp),
            shape = RoundedCornerShape(12.dp),
            contentPadding = PaddingValues(8.dp)
        ) {
            Text("Start Monitoring")
        }
        Spacer(modifier = Modifier.width(8.dp))
        Button(
            onClick = onStop,
            enabled = isMonitoring,
            modifier = Modifier
                .weight(1f)
                .heightIn(min = 48.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            ),
            contentPadding = PaddingValues(8.dp)
        ) {
            Text("Stop Monitoring")
        }
    }
}

@Composable
fun EventItem(event: DeviceEvent) {
    val colors = MaterialTheme.colorScheme
    Column {
        Row(
            modifier = Modifier.padding(vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(event.message, fontWeight = FontWeight.Medium)
                Text(
                    text = "${event.id} · ${formatTime(event.timestamp)}",
                    fontSize = 14.sp,
                    color = colors.onSurfaceVariant
                )
            }
            when (event.severity) {
                Severity.INFO -> StatusBadge("INFO", colors.primaryContainer, colors.onPrimaryContainer)
                Severity.WARNING -> StatusBadge("WARNING", colors.tertiaryContainer, colors.onTertiaryContainer)
                Severity.ERROR -> StatusBadge("ERROR", colors.errorContainer, colors.onErrorContainer)
            }
        }
        HorizontalDivider(color = colors.outlineVariant)
    }
}

@Composable
fun StatusBadge(text: String, background: Color, textColor: Color) {
    Text(
        text = text,
        color = textColor,
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium,
        modifier = Modifier
            .background(background, RoundedCornerShape(50))
            .padding(horizontal = 8.dp, vertical = 2.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun DeviceMonitorScreenPreview() {
    val time = System.currentTimeMillis()
    DeviceEventMonitorTheme {
        DeviceMonitorContent(
            events = listOf(
                DeviceEvent("EVT-004", "Device connected successfully", Severity.INFO, time),
                DeviceEvent("EVT-003", "High temperature detected", Severity.WARNING, time - 3000),
                DeviceEvent("EVT-002", "Sensor data received", Severity.INFO, time - 6000),
                DeviceEvent("EVT-001", "Communication timeout", Severity.ERROR, time - 9000)
            ),
            isMonitoring = true,
            onStart = {},
            onStop = {},
            onClear = {}
        )
    }
}

private fun formatTime(time: Long): String {
    return SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date(time))
}
