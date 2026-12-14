package com.example.deviceeventmonitor.device

import com.example.deviceeventmonitor.model.DeviceEvent
import com.example.deviceeventmonitor.model.Severity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import java.util.concurrent.atomic.AtomicInteger

class DeviceService {

    private val eventCount = AtomicInteger(0)

    private val messages = listOf(
        "Device connected successfully" to Severity.INFO,
        "Sensor data received" to Severity.INFO,
        "Heartbeat received" to Severity.INFO,
        "High temperature detected" to Severity.WARNING,
        "Battery level low" to Severity.WARNING,
        "Communication timeout" to Severity.ERROR,
        "Sensor read failed" to Severity.ERROR
    )

    // Events are generated on a background thread. The collector receives them on its own dispatcher.
    fun getEvents(): Flow<DeviceEvent> = flow {
        while (true) {
            delay((2000L..3000L).random())
            emit(createEvent())
        }
    }.flowOn(Dispatchers.Default)

    private fun createEvent(): DeviceEvent {
        val (message, severity) = messages.random()
        return DeviceEvent(
            id = "EVT-" + eventCount.incrementAndGet().toString().padStart(3, '0'),
            message = message,
            severity = severity,
            timestamp = System.currentTimeMillis()
        )
    }
}
