package com.example.nrtreplacer.domain

import com.example.nrtreplacer.data.EventLog
import com.example.nrtreplacer.data.ParadoxReason
import com.example.nrtreplacer.sensor.SensorSnapshot
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProtocolEnforcer @Inject constructor() {

    fun enforceRules(
        event: EventLog,
        history: List<EventLog>,
        profile: BayesianRiskEngine.PredictionProfile,
        snapshot: SensorSnapshot
    ): EventLog {
        var bioavailabilityScalar = 1.0
        var paradoxReason = ParadoxReason.NONE

        // Rule 1: Morning Penalty
        // If minutes from wake < 90 (or should be learned), reduce effectiveness
        if (event.minutesFromWake < 90) {
            bioavailabilityScalar *= 0.7
        }

        // Rule 2: Pub Penalty
        // If High Risk Alcohol Context (detected by Bayesian Engine or heuristic here)
        // Heuristic: Late (Hour > 20) + Loud (Music active) + Social App (would be in AppUsageContext category)
        val isLate = event.hourOfDay > 20
        // We'd need to check loudness/social app category. Assuming boolean flags in snapshot or inference
        val isSocialEnvironment = snapshot.music // Proxy for "Loud/Pub" environment
        
        if (isLate && isSocialEnvironment) {
            bioavailabilityScalar *= 0.7
        }

        // Rule 3: Paradox Check
        // If Cp > 25.0 and Context = Passive/Bored
        if (event.predictedCp > 25.0) {
            // Check if context implies boredom (e.g. scrolling social media, no walking)
            val isSedentary = snapshot.totalStepsSinceBoot < 100 // simplistic check for "now"
            // Use snapshot app category if available
            // If we deem it a "bored" habit smoke despite high saturation:
            paradoxReason = ParadoxReason.HABIT
        }

        return event.copy(
            bioavailabilityScalar = bioavailabilityScalar,
            paradoxReason = paradoxReason
        )
    }
}

