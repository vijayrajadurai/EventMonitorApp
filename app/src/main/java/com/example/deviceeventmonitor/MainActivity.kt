package com.example.deviceeventmonitor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.deviceeventmonitor.ui.DeviceMonitorScreen
import com.example.deviceeventmonitor.ui.theme.DeviceEventMonitorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DeviceEventMonitorTheme {
                DeviceMonitorScreen()
            }
        }
    }
}
