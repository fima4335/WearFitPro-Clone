package com.wearfitpro.clone.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.wearfitpro.clone.bluetooth.BleManager
import com.wearfitpro.clone.data.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val bleManager = BleManager(application)

    val isScanning = bleManager.isScanning
    val discoveredDevices = bleManager.discoveredDevices
    val connectionState = bleManager.connectionState
    val connectedDevice = bleManager.connectedDevice

    private val _healthData = MutableStateFlow(
        HealthData(
            steps = 6842,
            stepsGoal = 10000,
            calories = 287,
            caloriesGoal = 500,
            distanceKm = 4.7f,
            heartRate = 72,
            spo2 = 98,
            bloodPressureSystolic = 118,
            bloodPressureDiastolic = 76,
            stress = 32,
            battery = 78
        )
    )
    val healthData: StateFlow<HealthData> = _healthData.asStateFlow()

    private val _sleepData = MutableStateFlow(
        SleepData(
            totalMinutes = 425, // 7h 5m
            deepMinutes = 95,
            lightMinutes = 210,
            remMinutes = 85,
            awakeMinutes = 35,
            quality = 78
        )
    )
    val sleepData: StateFlow<SleepData> = _sleepData.asStateFlow()

    private val _sportRecords = MutableStateFlow(
        listOf(
            SportRecord("1", SportType.RUNNING, 32, 245, 4.2f, 142, "2026-12-11"),
            SportRecord("2", SportType.WALKING, 45, 120, 3.1f, 98, "2026-12-10"),
            SportRecord("3", SportType.YOGA, 25, 80, 0f, 85, "2026-12-09"),
            SportRecord("4", SportType.CYCLING, 50, 380, 15.4f, 135, "2026-12-08"),
        )
    )
    val sportRecords: StateFlow<List<SportRecord>> = _sportRecords.asStateFlow()

    private val _watchFaces = MutableStateFlow(
        listOf(
            WatchFace(1, "Classic Analog"),
            WatchFace(2, "Digital Neon"),
            WatchFace(3, "Minimalist"),
            WatchFace(4, "Sport Pro", isPremium = true),
            WatchFace(5, "Photo Face"),
            WatchFace(6, "AI Animated", isPremium = true),
        )
    )
    val watchFaces: StateFlow<List<WatchFace>> = _watchFaces.asStateFlow()

    private val _selectedTab = MutableStateFlow(0)
    val selectedTab: StateFlow<Int> = _selectedTab.asStateFlow()

    init {
        // Simulate live heart rate updates when connected
        viewModelScope.launch {
            connectionState.collect { state ->
                if (state == BleManager.ConnectionState.CONNECTED) {
                    while (connectionState.value == BleManager.ConnectionState.CONNECTED) {
                        delay(3000)
                        val current = _healthData.value
                        _healthData.value = current.copy(
                            heartRate = (65..95).random(),
                            steps = current.steps + (0..15).random(),
                            calories = current.calories + (0..3).random()
                        )
                    }
                }
            }
        }
    }

    fun selectTab(index: Int) {
        _selectedTab.value = index
    }

    fun startScan() = bleManager.startScan()
    fun stopScan() = bleManager.stopScan()
    fun connect(device: BleDevice) = bleManager.connect(device)
    fun disconnect() = bleManager.disconnect()
    fun findWatch() = bleManager.findWatch()
    fun isBluetoothEnabled() = bleManager.isBluetoothEnabled()

    fun refreshHealth() {
        if (connectionState.value == BleManager.ConnectionState.CONNECTED) {
            bleManager.requestHealthData()
        }
        // Also update mock data a bit
        viewModelScope.launch {
            delay(500)
            val current = _healthData.value
            _healthData.value = current.copy(
                heartRate = (68..88).random(),
                spo2 = (96..99).random()
            )
        }
    }
}
