package com.example.nrtreplacer.domain

import com.example.nrtreplacer.data.EventLog
import com.example.nrtreplacer.data.EventType
import javax.inject.Inject

/**
 * Maverick Logic: Calculates the Harm Reduction Score for a cluster.
 * Score = (Total Events - Smoke Events) / Total Events
 * 1.0 = Perfect (All NRT)
 * 0.0 = Failure (All Smoke)
 */
class MaverickLogic @Inject constructor() {

    fun calculateScore(eventsInCluster: List<EventLog>): Double {
        if (eventsInCluster.isEmpty()) return 1.0 // Default to perfect if no data

        val totalEvents = eventsInCluster.size
        val smokeEvents = eventsInCluster.count { it.type == EventType.SMOKE }
        
        // Harm Reduction Score: % of events that were NOT smokes
        // e.g. 10 events, 3 smokes -> 7 NRT -> Score 0.7
        val score = (totalEvents - smokeEvents).toDouble() / totalEvents.toDouble()
        
        return score
    }

    fun getWarningMessage(score: Double): String? {
        return when {
            score < 0.3 -> "High Risk Zone! (Score: ${String.format("%.2f", score)})"
            score < 0.5 -> "Caution: Maverick Territory."
            else -> null
        }
    }
}

