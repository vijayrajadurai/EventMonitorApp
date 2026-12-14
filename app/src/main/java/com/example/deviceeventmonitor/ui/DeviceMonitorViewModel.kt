package com.example.deviceeventmonitor.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.deviceeventmonitor.device.DeviceService
import com.example.deviceeventmonitor.model.DeviceEvent
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DeviceMonitorViewModel : ViewModel() {

    private val deviceService = DeviceService()
    private var job: Job? = null

    private val _events = MutableStateFlow<List<DeviceEvent>>(emptyList())
    val events = _events.asStateFlow()

    private val _isMonitoring = MutableStateFlow(false)
    val isMonitoring = _isMonitoring.asStateFlow()

    fun startMonitoring() {
        if (_isMonitoring.value) return
        _isMonitoring.value = true

        job = viewModelScope.launch {
            deviceService.getEvents().collect { event ->
                // latest event on top
                _events.value = listOf(event) + _events.value
            }
        }
    }

    fun stopMonitoring() {
        job?.cancel()
        _isMonitoring.value = false
    }

    fun clearEvents() {
        _events.value = emptyList()
    }
}
