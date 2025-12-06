package com.example.nrtreplacer.domain

import com.example.nrtreplacer.data.EventLog
import com.example.nrtreplacer.data.EventType
import com.example.nrtreplacer.sensor.SensorSnapshot
import javax.inject.Inject
import kotlin.math.abs

class BayesianRiskEngine @Inject constructor() {

    data class PredictionProfile(
        val probSmoke: Double,   // Likelihood of Combustion
        val probNRT: Double,     // Likelihood of Therapy
        val modelConfidence: Double, // "How often am I right?" (0.0 - 1.0)
        val primaryDriver: String, // "WiFi", "Time", "App", etc.
        val riskLevel: String // "LOW", "MEDIUM", "HIGH"
    )

    /**
     * The Main "Forward" Prediction.
     */
    fun assessRisk(snapshot: SensorSnapshot, history: List<EventLog>): PredictionProfile {
        if (history.isEmpty()) return PredictionProfile(0.0, 0.0, 0.0, "None", "LOW")

        // 1. Find Contextual Peers (The "Cluster")
        // We find past moments that look like right now.
        val matches = history.filter { isSimilarContext(it, snapshot) }
        
        if (matches.isEmpty()) {
            // New environment -> Low confidence, Baseline probabilities
            val baselineSmoke = history.count { it.type == EventType.SMOKE }.toDouble() / history.size
            return PredictionProfile(baselineSmoke, 1.0 - baselineSmoke, 0.1, "Baseline", "LOW")
        }

        // 2. Calculate Probabilities
        val total = matches.size.toDouble()
        val pSmoke = matches.count { it.type == EventType.SMOKE } / total
        val pNRT = matches.count { it.type == EventType.NRT } / total

        // 3. Determine the "Driver" (Why did we match?)
        val driver = determineDriver(matches, snapshot)

        // 4. Calculate Reliability (The Feedback Loop)
        // We check how accurate we have been recently.
        val confidence = calculateReliability(history.takeLast(50))
        
        val riskLevel = when {
            pSmoke > 0.7 -> "HIGH"
            pSmoke > 0.4 -> "MEDIUM"
            else -> "LOW"
        }

        return PredictionProfile(pSmoke, pNRT, confidence, driver, riskLevel)
    }

    /**
     * The Feedback Loop (Backtesting).
     * Replays the last N events and checks if the model would have guessed them correctly.
     */
    private fun calculateReliability(recentHistory: List<EventLog>): Double {
        if (recentHistory.size < 5) return 0.5 // Not enough data

        var correctPredictions = 0
        var totalTrials = 0

        // Leave-One-Out Validation on recent history
        for (i in 1 until recentHistory.size) {
            val targetEvent = recentHistory[i]
            val priorKnowledge = recentHistory.subList(0, i) // Training set is everything before
            
            // Reconstruct a snapshot from the event data to test the "isSimilar" logic
            val mockSnapshot = eventToSnapshot(targetEvent)
            
            // Run the matcher using ONLY prior knowledge
            val matches = priorKnowledge.filter { isSimilarContext(it, mockSnapshot) }
            
            if (matches.isNotEmpty()) {
                val pSmoke = matches.count { it.type == EventType.SMOKE }.toDouble() / matches.size
                
                // Did we predict correctly? (>50% probability)
                val predictedSmoke = pSmoke > 0.5
                val actuallySmoked = targetEvent.type == EventType.SMOKE
                
                if (predictedSmoke == actuallySmoked) {
                    correctPredictions++
                }
                totalTrials++
            }
        }

        return if (totalTrials == 0) 0.5 else correctPredictions.toDouble() / totalTrials.toDouble()
    }

    // --- HELPER LOGIC ---

    private fun isSimilarContext(historyEvent: EventLog, current: SensorSnapshot): Boolean {
        // 1. Digital Context (Strongest)
        if (current.wifiHash != 0 && current.wifiHash == historyEvent.wifiSsidHash) return true
        if (current.appData.packageName != null && current.appData.packageName == historyEvent.foregroundApp) return true
        
        // 2. Bio-Temporal (Medium)
        // Similar time of day (+/- 1 hour) AND similar stress (Ke)
        val hourDiff = abs(historyEvent.hourOfDay - java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY))
        val keDiff = abs(historyEvent.keSnapshot - 0.35) // Using 0.35 as baseline for now if Ke not in snapshot
        if (hourDiff <= 1 && keDiff < 0.1) return true

        return false
    }

    private fun determineDriver(matches: List<EventLog>, current: SensorSnapshot): String {
        // Simple heuristic to see which feature triggered the most matches
        val wifiMatches = matches.count { it.wifiSsidHash == current.wifiHash }
        val appMatches = matches.count { it.foregroundApp == current.appData.packageName }
        
        return when {
            wifiMatches > appMatches -> "Location (WiFi)"
            appMatches > 0 -> "Digital Activity (${current.appData.category})"
            else -> "Time of Day"
        }
    }
    
    // Helper to allow backtesting (converts DB entity back to Sensor input format)
    private fun eventToSnapshot(e: EventLog): SensorSnapshot {
        return SensorSnapshot(
            lux = e.ambientLux, pressure = e.pressureHpa, humidity = e.humidityPct, temp = e.temperatureC,
            pitch = e.devicePitch, roll = e.deviceRoll, battery = e.batteryLevel, charging = e.isCharging,
            ringer = e.ringerMode, music = e.musicActive, headphones = e.headphoneConnected,
            brightness = e.screenBrightness, network = e.networkType, wifiHash = e.wifiSsidHash,
            appData = com.example.nrtreplacer.sensor.AppUsageContext(e.foregroundApp, e.foregroundAppCategory, e.foregroundAppUsageTime),
            totalStepsSinceBoot = e.stepCount
        )
    }
}
