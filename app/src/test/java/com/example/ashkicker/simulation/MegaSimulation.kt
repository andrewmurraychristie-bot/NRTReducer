package com.example.nrtreplacer.simulation

import com.example.nrtreplacer.core.PharmacokineticEngine
import com.example.nrtreplacer.data.EventLog
import com.example.nrtreplacer.data.EventType
import com.example.nrtreplacer.data.UserBioProfile
import com.example.nrtreplacer.data.SpatioTemporalCluster
import com.example.nrtreplacer.domain.ProtocolEnforcer
import com.example.nrtreplacer.domain.ParadoxInterceptor
import com.example.nrtreplacer.domain.MaverickLogic
import java.io.File
import java.util.Random
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt
import kotlin.math.PI

/**
 * Realistic Mega Simulation Sandbox
 * Runs 1000 simulations of 3 months each with complex user behavior.
 */
object MegaSimulation {

    // --- Mocks & Stubs ---
    class MockEventLogDao {
        val events = mutableListOf<EventLog>()
        fun insert(event: EventLog) = events.add(event)
        fun getAllEvents() = events
        fun getRecentEventsSnapshot(minTimestamp: Long) = events.filter { it.timestamp >= minTimestamp }
        fun updateAll(eventsToUpdate: List<EventLog>) {
            eventsToUpdate.forEach { update ->
                val index = events.indexOfFirst { it.timestamp == update.timestamp }
                if (index != -1) events[index] = update
            }
        }
        fun clearAll() = events.clear()
    }

    class MockBioProfileDao {
        var profile: UserBioProfile? = null
        fun insert(p: UserBioProfile) { profile = p }
        fun getProfileSnapshot() = profile
        fun update(p: UserBioProfile) { profile = p }
    }

    // --- Simulation Components ---
    val engine = PharmacokineticEngine()
    val paradoxInterceptor = ParadoxInterceptor()
    val protocol = ProtocolEnforcer(paradoxInterceptor)
    
    // --- Configuration ---
    const val NUM_SIMULATIONS = 1000
    const val SIM_DURATION_DAYS = 90
    const val SIM_DURATION_MS = SIM_DURATION_DAYS * 24 * 60 * 60 * 1000L
    const val TICK_INTERVAL_MS = 15 * 60 * 1000L // 15 minute ticks for speed/granularity balance

    // --- Logging ---
    val csvFile = File("simulation_results.csv")

    // --- Geography Helpers ---
    data class Place(val label: String, val lat: Double, val lon: Double, val type: PlaceType)
    enum class PlaceType { HOME, WORK, SOCIAL, ERRAND, TRANSIT, VACATION }

    @JvmStatic
    fun main(args: Array<String>) {
        println("Starting Realistic Mega Simulation: $NUM_SIMULATIONS sims of $SIM_DURATION_DAYS days...")
        
        // Expanded Header
        csvFile.writeText("SimID,Timestamp,Date,EventID,Type,Lat,Lon,Label,ClusterID,Cp,Scalar,Paradox,Maverick,Battery,Steps,Ke,Weight\n")

        for (simId in 1..NUM_SIMULATIONS) {
            runSimulation(simId)
            if (simId % 10 == 0) println("Completed Simulation $simId / $NUM_SIMULATIONS")
        }

        println("Simulation Complete. Results saved to ${csvFile.absolutePath}")
    }

    fun runSimulation(simId: Int) {
        val eventDao = MockEventLogDao()
        val profileDao = MockBioProfileDao()
        val random = Random(simId.toLong())

        // 1. Generate User Profile
        var profile = UserBioProfile(
            id = 1,
            currentKe = 0.35 + (random.nextGaussian() * 0.05), // Variance in metabolism
            mecFloor = 10.0,
            cToxCeiling = 30.0,
            baselineDailyCapMg = 20.0,
            isCalibrationMode = true,
            weightKg = 75.0 + (random.nextGaussian() * 10),
            wakeTime = "07:00"
        )
        profileDao.insert(profile)

        // 2. Generate Geography (6 Places)
        val cityCenterLat = 40.7128 + (random.nextGaussian() * 0.1) // NYC-ish base
        val cityCenterLon = -74.0060 + (random.nextGaussian() * 0.1)
        
        val places = mutableListOf<Place>()
        places.add(Place("Home", cityCenterLat + rDelta(random), cityCenterLon + rDelta(random), PlaceType.HOME))
        places.add(Place("Work", cityCenterLat + rDelta(random), cityCenterLon + rDelta(random), PlaceType.WORK))
        places.add(Place("Gym", cityCenterLat + rDelta(random), cityCenterLon + rDelta(random), PlaceType.ERRAND))
        places.add(Place("Bar", cityCenterLat + rDelta(random), cityCenterLon + rDelta(random), PlaceType.SOCIAL))
        places.add(Place("Friend", cityCenterLat + rDelta(random), cityCenterLon + rDelta(random), PlaceType.SOCIAL))
        places.add(Place("Park", cityCenterLat + rDelta(random), cityCenterLon + rDelta(random), PlaceType.SOCIAL))

        // Travel Plans
        val hasRoadTrip = random.nextDouble() < 0.60 // 60% take a road trip
        val hasIntlTrip = random.nextDouble() < 0.10 // 10% take intl trip
        
        val roadTripDest = Place("RoadTrip_Hotel", cityCenterLat + 2.0, cityCenterLon + 2.0, PlaceType.VACATION) // ~300km away
        val intlDest = Place("Paris_Hotel", 48.8566, 2.3522, PlaceType.VACATION)

        var currentPlace = places[0]
        var currentTime = 0L
        
        // 3. Time Loop
        while (currentTime < SIM_DURATION_MS) {
            val day = currentTime / (24 * 3600000)
            val hour = (currentTime / 3600000) % 24
            
            // A. Movement Logic
            // Travel Weeks
            if (hasIntlTrip && day in 40..47) {
                currentPlace = intlDest
            } else if (hasRoadTrip && day in 20..22) {
                currentPlace = roadTripDest
            } else {
                // Routine Movement
                currentPlace = when (hour) {
                    in 0..7 -> places[0] // Sleep at Home
                    in 9..17 -> if (day % 7 < 5) places[1] else places[0] // Work M-F
                    in 18..20 -> if (random.nextDouble() < 0.3) places[random.nextInt(5)+1] else places[0] // Evening activity
                    else -> places[0]
                }
            }

            // B. Usage Logic
            // Probabilities
            val baseProb = 0.05 // Base chance per 15 min tick
            val locMultiplier = when (currentPlace.type) {
                PlaceType.HOME -> 1.0
                PlaceType.WORK -> 0.5 // Less at work
                PlaceType.SOCIAL -> 2.0 // More at bar/friends
                PlaceType.VACATION -> 1.5
                else -> 1.0
            }
            
            if (random.nextDouble() < (baseProb * locMultiplier)) {
                // Determine Type (20% NRT)
                val type = if (random.nextDouble() < 0.2) EventType.NRT else EventType.SMOKE
                
                // Jitter Location (GPS Noise)
                val lat = currentPlace.lat + (random.nextGaussian() * 0.0001)
                val lon = currentPlace.lon + (random.nextGaussian() * 0.0001)
                
                logEvent(simId, currentTime, type, lat, lon, currentPlace.label, eventDao, profileDao, random)
            }

            currentTime += TICK_INTERVAL_MS
        }
    }

    fun rDelta(r: Random): Double = (r.nextDouble() - 0.5) * 0.1 // +/- 5km approx

    fun logEvent(
        simId: Int,
        timestamp: Long,
        type: EventType,
        lat: Double,
        lon: Double,
        label: String,
        eventDao: MockEventLogDao,
        profileDao: MockBioProfileDao,
        random: Random
    ) {
        // 1. Create Event
        var event = EventLog(
            timestamp = timestamp,
            type = type,
            bioavailabilityScalar = 1.0,
            latitude = lat,
            longitude = lon,
            secondsFromWeekStart = (timestamp / 1000) % 604800,
            predictedCpAtEvent = 0.0,
            // Context
            batteryLevel = random.nextInt(100),
            stepCountLast10m = random.nextInt(1000),
            label = label
        )

        val history = eventDao.getRecentEventsSnapshot(timestamp - 48 * 3600000)
        val profile = profileDao.getProfileSnapshot()!!
        
        // 2. Enforce Rules
        // Mock Cluster (Simple proximity check)
        // In real app, DBSCAN does this. Here we just fake a cluster ID based on label.
        val clusterId = label.hashCode().toLong()
        val cluster = SpatioTemporalCluster(
            id = clusterId,
            lat = lat,
            lon = lon,
            radiusMeters = 50.0,
            timeSecondsStart = 0,
            timeSecondsEnd = 0,
            maverickScore = if (label == "Bar") 0.8 else 0.1, // High risk at bar
            isMorningRoutine = (label == "Home" && (timestamp % 86400000 < 12 * 3600000)),
            label = label
        )
        
        // 2. Atomic Cp Calculation (MOVED UP)
        val historicalCp = engine.calculateTotalCp(history, timestamp, profile.weightKg, profile.currentKe)

        try {
            // 3. Enforce Rules (Now with historicalCp)
            event = protocol.enforceRules(event, history, profile, cluster, historicalCp)
        } catch (e: Exception) {
            return // Debounced
        }

        // 4. Final Cp
        val contribution = engine.calculateContribution(event, timestamp, profile.weightKg, profile.currentKe)
        val totalCp = historicalCp + contribution

        event = event.copy(predictedCpAtEvent = totalCp)
        eventDao.insert(event)

        // 4. Log to CSV (Full Row)
        val dateStr = "${timestamp / 86400000}d ${(timestamp % 86400000) / 3600000}h"
        csvFile.appendText(
            "$simId,$timestamp,$dateStr,${event.id},$type," +
            "${"%.6f".format(lat)},${"%.6f".format(lon)},$label,$clusterId," +
            "${"%.2f".format(totalCp)},${"%.2f".format(event.bioavailabilityScalar)}," +
            "${event.paradoxReason},${cluster.maverickScore},${event.batteryLevel},${event.stepCountLast10m}," +
            "${"%.3f".format(profile.currentKe)},${"%.1f".format(profile.weightKg)}\n"
        )
    }
}


