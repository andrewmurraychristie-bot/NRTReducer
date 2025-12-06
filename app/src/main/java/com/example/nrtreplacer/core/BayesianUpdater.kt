package com.example.nrtreplacer.core

import javax.inject.Inject
import kotlin.math.abs

/**
 * The Metabolic Learning Loop.
 * Tunes the Elimination Rate (Ke) based on user behavior (Inter-dose Intervals).
 */
class BayesianUpdater @Inject constructor() {

    companion object {
        const val LEARNING_RATE = 0.01 // How much to nudge Ke per event
        const val MIN_KE = 0.05 // ~14h half-life (Very Slow)
        const val MAX_KE = 0.80 // ~1h half-life (Very Fast)
    }

    /**
     * Updates Ke based on the "Residual Error" between Predicted and Actual duration.
     * 
     * Logic:
     * - If user doses EARLY (Positive Residual): Model over-estimated duration. INCREASE Ke (Steepen curve).
     * - If user doses LATE (Negative Residual): Model under-estimated duration. DECREASE Ke (Flatten curve).
     * 
     * @param currentKe The current elimination rate.
     * @param predictedDurationMinutes How long the model thought the dose would last.
     * @param actualDurationMinutes How long the user actually waited.
     * @return The new, tuned Ke.
     */
    fun tuneKe(currentKe: Double, predictedDurationMinutes: Double, actualDurationMinutes: Double): Double {
        val residual = predictedDurationMinutes - actualDurationMinutes
        
        // If residual is small (< 15 mins), don't tune (noise).
        if (abs(residual) < 15.0) return currentKe

        val direction = if (residual > 0) 1.0 else -1.0
        val newKe = currentKe + (direction * LEARNING_RATE)

        return newKe.coerceIn(MIN_KE, MAX_KE)
    }
}

