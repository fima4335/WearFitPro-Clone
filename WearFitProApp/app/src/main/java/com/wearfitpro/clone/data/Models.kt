package com.wearfitpro.clone.data

data class HealthData(
    val steps: Int = 0,
    val stepsGoal: Int = 10000,
    val calories: Int = 0,
    val caloriesGoal: Int = 500,
    val distanceKm: Float = 0f,
    val heartRate: Int = 0,
    val spo2: Int = 0,
    val bloodPressureSystolic: Int = 0,
    val bloodPressureDiastolic: Int = 0,
    val stress: Int = 0,
    val battery: Int = 100
)

data class SleepData(
    val totalMinutes: Int = 0,
    val deepMinutes: Int = 0,
    val lightMinutes: Int = 0,
    val remMinutes: Int = 0,
    val awakeMinutes: Int = 0,
    val quality: Int = 0 // 0-100
)

data class SportRecord(
    val id: String,
    val type: SportType,
    val durationMinutes: Int,
    val calories: Int,
    val distanceKm: Float = 0f,
    val avgHeartRate: Int = 0,
    val date: String
)

enum class SportType(val displayName: String, val icon: String) {
    RUNNING("Running", "🏃"),
    WALKING("Walking", "🚶"),
    CYCLING("Cycling", "🚴"),
    SWIMMING("Swimming", "🏊"),
    YOGA("Yoga", "🧘"),
    GYM("Gym", "🏋️"),
    BASKETBALL("Basketball", "🏀"),
    FOOTBALL("Football", "⚽"),
    TENNIS("Tennis", "🎾"),
    HIKING("Hiking", "🥾")
}

data class BleDevice(
    val name: String,
    val address: String,
    val rssi: Int,
    val isConnected: Boolean = false
)

data class WatchFace(
    val id: Int,
    val name: String,
    val isPremium: Boolean = false
)
