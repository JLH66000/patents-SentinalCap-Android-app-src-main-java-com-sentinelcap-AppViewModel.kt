package com.sentinelcap

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.sentinelcap.regional.RegionalPreset
import com.sentinelcap.regional.RegionalThreatLoader

class AppViewModel : ViewModel() {

    private val regionalLoader = RegionalThreatLoader() // Will need context in real use

    var currentStatus by mutableStateOf("System Ready")
        private set

    var currentRegion by mutableStateOf("Default")
        private set

    fun startMonitoring() {
        currentStatus = "Monitoring Active"
    }

    fun updateRegion(newRegion: String) {
        currentRegion = newRegion
    }
}
