package com.example.nrtreplacer.data
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_bio_profile")
data class UserBioProfile(
    @PrimaryKey val id: Int = 1,
    val weightKg: Double = 75.0,
    val currentKe: Double = 0.35,
    val avgWakeTimeMinutes: Int? = null,
    val avgMorningDuration: Int = 90,
    val cToxCeiling: Double = 25.0,
    val mecFloor: Double = 10.0,
    val confidenceScore: Double = 0.0,
    val isCalibrationMode: Boolean = true,
    val baselineDailyCapMg: Double = 20.0,
    val wakeTime: String = "07:00"
)

