package com.example.nrtreplacer.core

import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.exp

@Singleton
class PharmacokineticEngine @Inject constructor() {

    // Standard Nicotine Constants
    private val KA_SMOKE = 12.0
    private val KA_NRT = 1.5
    private val VD_FACTOR = 3.0 // L/kg

    fun batemanFunction(
        timeSinceDoseHours: Double,
        doseMg: Double,
        ka: Double,
        ke: Double,
        userWeightKg: Double
    ): Double {
        if (timeSinceDoseHours <= 0) return 0.0

        val vdLitres = VD_FACTOR * userWeightKg
        val vdMl = vdLitres * 1000.0
        val doseNg = doseMg * 1_000_000.0
        
        val prefactor = (doseNg * ka) / (vdMl * (ka - ke))
        val decay = exp(-ke * timeSinceDoseHours)
        val absorption = exp(-ka * timeSinceDoseHours)

        return Math.max(0.0, prefactor * (decay - absorption))
    }

    fun calculateTotalCp(events: List<com.example.nrtreplacer.data.EventLog>, currentTime: Long, weightKg: Double, currentKe: Double): Double {
        var totalCp = 0.0
        
        // Filter events that could reasonably contribute (last 24h)
        val relevantEvents = events.filter { 
            (it.type == com.example.nrtreplacer.data.EventType.SMOKE || it.type == com.example.nrtreplacer.data.EventType.NRT) &&
            (currentTime - it.timestamp) < (24 * 60 * 60 * 1000)
        }

        for (event in relevantEvents) {
            val timeSinceDoseHours = (currentTime - event.timestamp) / 3600000.0
            
            if (timeSinceDoseHours > 0) {
                val doseMg = when (event.type) {
                    com.example.nrtreplacer.data.EventType.SMOKE -> 1.0
                    com.example.nrtreplacer.data.EventType.NRT -> 4.0
                    else -> 0.0
                } * event.bioavailabilityScalar

                val ka = when (event.type) {
                    com.example.nrtreplacer.data.EventType.SMOKE -> KA_SMOKE
                    com.example.nrtreplacer.data.EventType.NRT -> KA_NRT
                    else -> 0.5
                }
                
                totalCp += batemanFunction(timeSinceDoseHours, doseMg, ka, currentKe, weightKg)
            }
        }
        return totalCp
    }

    /**
     * Generates a list of (Timestamp, Cp) points for visualization.
     * Window: Start -> End.
     */
    fun generateCurve(
        events: List<com.example.nrtreplacer.data.EventLog>,
        startMillis: Long,
        endMillis: Long,
        stepMillis: Long,
        weightKg: Double,
        currentKe: Double
    ): List<Pair<Long, Double>> {
        val points = mutableListOf<Pair<Long, Double>>()
        var t = startMillis
        
        // Pre-filter events relevant to this entire window
        // We need events that happened BEFORE endMillis
        val relevantEvents = events.filter { it.timestamp < endMillis }

        while (t <= endMillis) {
            val cp = calculateTotalCp(relevantEvents, t, weightKg, currentKe)
            points.add(t to cp)
            t += stepMillis
        }
        return points
    }
}
