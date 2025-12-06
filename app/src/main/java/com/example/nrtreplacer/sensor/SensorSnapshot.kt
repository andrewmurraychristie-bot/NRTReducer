package com.example.nrtreplacer.sensor

data class AppUsageContext(
    val packageName: String?,
    val category: String?,
    val usageTimeToday: Long?
)

data class SensorSnapshot(
    val lux: Float?, val pressure: Float?, val humidity: Float?, val temp: Float?,
    val pitch: Float?, val roll: Float?,
    val battery: Int, val charging: Boolean,
    val ringer: String, val music: Boolean, val headphones: Boolean,
    val brightness: Int, val network: String, val wifiHash: Int,
    val appData: AppUsageContext,
    val totalStepsSinceBoot: Int
)

