package com.example.nrtreplacer.domain

import com.example.nrtreplacer.data.AppDatabase
import com.example.nrtreplacer.data.EventLog
import com.example.nrtreplacer.data.EventType
import javax.inject.Inject

/**
 * The Nightly Analyst.
 * Runs once per day (e.g., 4am) to analyze the previous day's data.
 * Goal: Determine the user's "Therapeutic Floor" (Baseline Cap) and update the BioProfile.
 */
class NightlyAnalyst @Inject constructor(
    private val database: AppDatabase
) {

    suspend fun analyzeAndAdjustProfile() {
        val now = System.currentTimeMillis()
        val twentyFourHoursAgo = now - (24 * 60 * 60 * 1000L)
        
        // 1. Fetch last 24h events
        val events = database.eventLogDao().getRecentEventsSnapshot(twentyFourHoursAgo)
        if (events.isEmpty()) return

        // 2. Identify "Troughs" (Cp level just before a dose)
        // We look for SMOKE or NRT events and check the predictedCp
        // Note: predictedCp is the Cp *at the moment of the event*, i.e., the trough.
        val troughs = events
            .filter { it.type == EventType.SMOKE || it.type == EventType.NRT }
            .map { it.predictedCp }
            
        if (troughs.isEmpty()) return

        // 3. Calculate the "Effective Floor"
        // We use the median or average of the troughs to find the comfortable floor.
        // Let's use Average for now.
        val averageTrough = troughs.average()
        
        // 4. Update Profile
        val profile = database.bioProfileDao().getProfileSnapshot() ?: return
        
        if (profile.isCalibrationMode) {
            // In Calibration Mode, we are learning the floor.
            // We update the mecFloor to match the observed average trough.
            // We might want to be conservative and take the lower bound, but average is a good start.
            
            val newProfile = profile.copy(
                mecFloor = averageTrough,
                // We can also adjust the Ceiling based on the Peak (highest Cp reached)
                // But let's stick to Floor for now as requested.
                baselineDailyCapMg = calculateDailyTotal(events)
            )
            database.bioProfileDao().insert(newProfile) // Insert replaces on conflict
            
            android.util.Log.d("NightlyAnalyst", "Updated Floor to $averageTrough ng/mL")
        }
    }
    
    private fun calculateDailyTotal(events: List<EventLog>): Double {
        // Estimate total mg consumed
        // Smoke ~ 1.0mg, NRT ~ 2.0mg (simplified)
        return events.sumOf { 
            when (it.type) {
                EventType.SMOKE -> 1.0
                EventType.NRT -> 2.0 // Assuming 2mg gum/lozenge
                else -> 0.0
            }
        }
    }
}

