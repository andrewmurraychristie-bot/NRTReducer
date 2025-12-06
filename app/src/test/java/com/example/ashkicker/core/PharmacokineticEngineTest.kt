package com.example.nrtreplacer.core

import com.example.nrtreplacer.data.EventLog
import com.example.nrtreplacer.data.EventType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PharmacokineticEngineTest {

    private val engine = PharmacokineticEngine()

    // Constants for testing (matching Engine)
    private val KA_COMBUSTION = 12.0
    private val KA_ORAL_NRT = 1.5
    private val KE_STANDARD = 0.09
    private val WEIGHT_STANDARD = 75.0

    @Test
    fun `batemanFunction returns zero for negative time`() {
        val result = engine.batemanFunction(
            timeSinceDoseHours = -1.0,
            doseMg = 1.0,
            bioavailabilityScalar = 1.0,
            ka = KA_COMBUSTION,
            ke = KE_STANDARD,
            userWeightKg = WEIGHT_STANDARD
        )
        assertEquals(0.0, result, 0.0)
    }

    @Test
    fun `batemanFunction returns zero at time zero`() {
        val result = engine.batemanFunction(
            timeSinceDoseHours = 0.0,
            doseMg = 1.0,
            bioavailabilityScalar = 1.0,
            ka = KA_COMBUSTION,
            ke = KE_STANDARD,
            userWeightKg = WEIGHT_STANDARD
        )
        assertEquals(0.0, result, 0.0)
    }

    @Test
    fun `batemanFunction peaks correctly for Combustion (Fast)`() {
        // Combustion should peak very quickly (minutes)
        // Let's check 5 minutes (0.083 hours) vs 1 hour
        val t5min = 5.0 / 60.0
        val t1hour = 1.0

        val cp5min = engine.batemanFunction(t5min, 1.0, 1.0, KA_COMBUSTION, KE_STANDARD, WEIGHT_STANDARD)
        val cp1hour = engine.batemanFunction(t1hour, 1.0, 1.0, KA_COMBUSTION, KE_STANDARD, WEIGHT_STANDARD)

        // Peak should be early, so 5 min might be close to peak, 1 hour should be lower
        // Actually, with ka=12, peak is around ln(ka/ke)/(ka-ke) ~= ln(12/0.09)/11.91 ~= 4.89/11.91 ~= 0.41 hours (24 mins)
        // So 5 mins is rising, 24 mins is peak.
        
        val tPeak = 0.41
        val cpPeak = engine.batemanFunction(tPeak, 1.0, 1.0, KA_COMBUSTION, KE_STANDARD, WEIGHT_STANDARD)

        assertTrue("Peak ($cpPeak) should be greater than 5 min ($cp5min)", cpPeak > cp5min)
        assertTrue("Peak ($cpPeak) should be greater than 1 hour ($cp1hour)", cpPeak > cp1hour)
    }

    @Test
    fun `batemanFunction peaks correctly for NRT (Slow)`() {
        // Oral NRT (ka=1.5) peaks later.
        // Peak ~= ln(1.5/0.09)/1.41 ~= 2.81/1.41 ~= 2 hours.
        
        val t1hour = 1.0
        val t2hours = 2.0
        val t4hours = 4.0

        val cp1 = engine.batemanFunction(t1hour, 4.0, 1.0, KA_ORAL_NRT, KE_STANDARD, WEIGHT_STANDARD)
        val cp2 = engine.batemanFunction(t2hours, 4.0, 1.0, KA_ORAL_NRT, KE_STANDARD, WEIGHT_STANDARD)
        val cp4 = engine.batemanFunction(t4hours, 4.0, 1.0, KA_ORAL_NRT, KE_STANDARD, WEIGHT_STANDARD)

        assertTrue("2 hours ($cp2) should be > 1 hour ($cp1)", cp2 > cp1)
        assertTrue("2 hours ($cp2) should be > 4 hours ($cp4)", cp2 > cp4)
    }

    @Test
    fun `calculateTotalCp sums multiple events correctly`() {
        val now = System.currentTimeMillis()
        val oneHourAgo = now - 3600000
        
        val events = listOf(
            EventLog(timestamp = oneHourAgo, type = EventType.SMOKE, bioavailabilityScalar = 1.0, latitude = 0.0, longitude = 0.0, secondsFromWeekStart = 0, predictedCpAtEvent = 0.0),
            EventLog(timestamp = oneHourAgo, type = EventType.SMOKE, bioavailabilityScalar = 1.0, latitude = 0.0, longitude = 0.0, secondsFromWeekStart = 0, predictedCpAtEvent = 0.0)
        )

        val singleEventCp = engine.batemanFunction(1.0, 1.0, 1.0, KA_COMBUSTION, KE_STANDARD, WEIGHT_STANDARD)
        val totalCp = engine.calculateTotalCp(events, now, WEIGHT_STANDARD, KE_STANDARD)

        // Total should be exactly double the single event (superposition)
        assertEquals(singleEventCp * 2, totalCp, 0.0001)
    }

    @Test
    fun `calculateTotalCp ignores future events`() {
        val now = System.currentTimeMillis()
        val future = now + 3600000
        
        val events = listOf(
            EventLog(timestamp = future, type = EventType.SMOKE, bioavailabilityScalar = 1.0, latitude = 0.0, longitude = 0.0, secondsFromWeekStart = 0, predictedCpAtEvent = 0.0)
        )

        val totalCp = engine.calculateTotalCp(events, now, WEIGHT_STANDARD, KE_STANDARD)
        assertEquals(0.0, totalCp, 0.0)
    }
}

