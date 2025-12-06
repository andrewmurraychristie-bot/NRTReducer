package com.example.nrtreplacer.core

import com.example.nrtreplacer.data.AppDatabase
import com.example.nrtreplacer.data.EventLog
import com.example.nrtreplacer.data.EventType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Calendar
import java.util.Random
import javax.inject.Inject

class DataSeeder @Inject constructor(
    private val database: AppDatabase
) {
    suspend fun seedEvents(centerLat: Double, centerLon: Double) = withContext(Dispatchers.IO) {
        val random = Random()
        val events = mutableListOf<EventLog>()
        val now = System.currentTimeMillis()
        val twoMonthsAgo = now - (60L * 24 * 60 * 60 * 1000)
        
        var currentTime = twoMonthsAgo
        
        // Offset coords for "Pub"
        val PUB_LAT = centerLat - 0.005
        val PUB_LON = centerLon - 0.005
        
        while (currentTime < now) {
            val cal = Calendar.getInstance().apply { timeInMillis = currentTime }
            val dayOfWeek = cal.get(Calendar.DAY_OF_WEEK)
            val isWeekend = dayOfWeek == Calendar.FRIDAY || dayOfWeek == Calendar.SATURDAY
            
            // 8-12 events per day
            val eventCount = 8 + random.nextInt(5)
            val dayStart = currentTime + (7 * 60 * 60 * 1000) // 7 AM wake
            
            for (i in 0 until eventCount) {
                val timeOffset = (random.nextDouble() * 16 * 60 * 60 * 1000).toLong()
                val eventTime = dayStart + timeOffset
                if (eventTime > now) continue
                
                val eventCal = Calendar.getInstance().apply { timeInMillis = eventTime }
                val hour = eventCal.get(Calendar.HOUR_OF_DAY)
                
                // --- CONTEXT GENERATION ---
                var lat = centerLat
                var lon = centerLon
                var appCategory = "PRODUCTIVITY"
                var appName = "com.google.android.gm" // Gmail
                var lux = 300f
                var music = false
                var ringer = "NORMAL"
                var type = EventType.SMOKE
                
                // SCENARIO A: Morning Routine (Coffee Context)
                if (hour < 10) {
                    appCategory = "NEWS"
                    appName = "com.google.android.apps.magazines"
                    lux = 500f // Bright morning
                    if (random.nextDouble() < 0.3) type = EventType.NRT // Sometimes uses NRT
                }
                
                // SCENARIO B: The Pub (Alcohol Context)
                // Late night, Weekend, Downtown
                if (isWeekend && hour > 20) {
                    lat = PUB_LAT
                    lon = PUB_LON
                    appCategory = "SOCIAL"
                    appName = "com.instagram.android"
                    lux = 40f // Dark bar
                    music = true // Loud
                    ringer = "VIBRATE"
                    type = EventType.SMOKE // Mostly smoke at pub
                }
                
                // SCENARIO C: Doomscrolling (Habit)
                if (!isWeekend && hour > 22) {
                    appCategory = "SOCIAL"
                    appName = "com.zhiliaoapp.musically" // TikTok
                    lux = 100f // Dim bedroom
                    ringer = "SILENT"
                }

                events.add(EventLog(
                    timestamp = eventTime,
                    dayOfWeek = dayOfWeek,
                    hourOfDay = hour,
                    minutesFromWake = (hour * 60) + eventCal.get(Calendar.MINUTE) - (7 * 60),
                    
                    type = type,
                    predictedCp = random.nextDouble() * 20.0,
                    keSnapshot = 0.35,
                    timeSinceLastDose = 60 * 60 * 1000L,
                    
                    latitude = lat + (random.nextGaussian() * 0.0001),
                    longitude = lon + (random.nextGaussian() * 0.0001),
                    altitude = 10.0, gpsAccuracy = 10f, speed = 0f,
                    
                    activityType = if(music) 3 else 7, // Still if pub, Walking otherwise
                    stepCount = i * 500,
                    devicePitch = 0f, deviceRoll = 0f,
                    
                    ambientLux = lux,
                    pressureHpa = 1013f, humidityPct = 50f, temperatureC = 20f,
                    
                    batteryLevel = 100 - (i * 5),
                    isCharging = false, screenBrightness = 120,
                    ringerMode = ringer, musicActive = music, headphoneConnected = false,
                    
                    networkType = "WIFI",
                    wifiSsidHash = if (music) 9999 else 1111,
                    foregroundApp = appName,
                    foregroundAppCategory = appCategory,
                    foregroundAppUsageTime = 1000L
                ))
            }
            currentTime += 24 * 60 * 60 * 1000
        }
        
        database.eventLogDao().clearAll()
        events.forEach { database.eventLogDao().insert(it) }
    }
}
