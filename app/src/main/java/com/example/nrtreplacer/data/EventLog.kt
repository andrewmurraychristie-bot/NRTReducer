package com.example.nrtreplacer.data

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class EventType { SMOKE, NRT, AUTO_PROMPT }
enum class ParadoxReason { TECHNIQUE, HABIT, RUSH, NONE, UNKNOWN }

@Entity(tableName = "event_log")
data class EventLog(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    // Temporal
    val timestamp: Long,
    val dayOfWeek: Int,
    val hourOfDay: Int,
    val minutesFromWake: Int,
    // Biological
    val type: EventType,
    val predictedCp: Double,
    val keSnapshot: Double,
    val timeSinceLastDose: Long,
    // Spatial
    val latitude: Double?,
    val longitude: Double?,
    val altitude: Double?,
    val gpsAccuracy: Float?,
    val speed: Float?,
    // Kinetic
    val activityType: Int,
    val stepCount: Int,
    val devicePitch: Float?,
    val deviceRoll: Float?,
    // Physical Env
    val ambientLux: Float?,
    val pressureHpa: Float?,
    val humidityPct: Float?,
    val temperatureC: Float?,
    // Digital Context
    val batteryLevel: Int,
    val isCharging: Boolean,
    val screenBrightness: Int,
    val ringerMode: String,
    val musicActive: Boolean,
    val headphoneConnected: Boolean,
    // App Context
    val networkType: String,
    val wifiSsidHash: Int,
    val foregroundApp: String?,
    val foregroundAppCategory: String?,
    val foregroundAppUsageTime: Long?,
    // Metadata
    val paradoxReason: ParadoxReason = ParadoxReason.NONE,
    val bioavailabilityScalar: Double = 1.0,
    val label: String = ""
) {
    val secondsFromWeekStart: Long
        get() {
            // dayOfWeek: 1 (Sun) - 7 (Sat)
            // hourOfDay: 0-23
            // minutesFromWake is unrelated to week time.
            // Converting to seconds from Sunday 00:00 (approx)
            val dayIndex = dayOfWeek - 1 // 0-6
            val seconds = (dayIndex * 24 * 3600) + (hourOfDay * 3600)
            return seconds.toLong()
        }
}

