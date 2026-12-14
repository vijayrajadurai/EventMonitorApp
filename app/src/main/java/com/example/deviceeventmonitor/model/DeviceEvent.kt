package com.example.deviceeventmonitor.model

enum class Severity {
    INFO, WARNING, ERROR
}

data class DeviceEvent(
    val id: String,
    val message: String,
    val severity: Severity,
    val timestamp: Long
)
