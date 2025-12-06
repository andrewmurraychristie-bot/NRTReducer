package com.example.nrtreplacer.service

import android.app.Service
import android.content.Intent
import android.os.IBinder
import com.example.nrtreplacer.core.PharmacokineticEngine
import com.example.nrtreplacer.data.AppDatabase
import com.example.nrtreplacer.data.EventLog
import com.example.nrtreplacer.data.EventType
import com.example.nrtreplacer.data.LocationRepository
import com.example.nrtreplacer.domain.BayesianRiskEngine
import com.example.nrtreplacer.domain.ProtocolEnforcer
import com.example.nrtreplacer.sensor.ContextSniffer
import com.example.nrtreplacer.ui.widget.BioPacerWidget
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.*
import java.util.Calendar
import javax.inject.Inject
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.glance.appwidget.updateAll
import androidx.glance.state.PreferencesGlanceStateDefinition

@AndroidEntryPoint
class PacerService : Service() {

    @Inject lateinit var sniffer: ContextSniffer
    @Inject lateinit var pharmaEngine: PharmacokineticEngine
    @Inject lateinit var riskEngine: BayesianRiskEngine
    @Inject lateinit var protocolEnforcer: ProtocolEnforcer
    @Inject lateinit var appDatabase: AppDatabase
    @Inject lateinit var notificationDispatcher: NotificationDispatcher
    @Inject lateinit var locationRepository: LocationRepository

    private val serviceScope = CoroutineScope(Dispatchers.IO + SupervisorJob())
    private var updateJob: Job? = null

    companion object {
        const val ACTION_LOG_EVENT = "com.example.nrtreplacer.ACTION_LOG_EVENT"
        const val EXTRA_EVENT_TYPE = "EXTRA_EVENT_TYPE"
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startForeground(
            NotificationDispatcher.NOTIFICATION_ID,
            notificationDispatcher.buildPersistentNotification(0.0, "Active")
        )
        
        startUpdateLoop()

        if (intent?.action == ACTION_LOG_EVENT) {
            val typeStr = intent.getStringExtra(EXTRA_EVENT_TYPE)
            if (typeStr != null) {
                val type = try { EventType.valueOf(typeStr) } catch(e: Exception) { null }
                if (type != null) {
                    serviceScope.launch { logEvent(type) }
                }
            }
        }
        return START_STICKY
    }

    private fun startUpdateLoop() {
        if (updateJob?.isActive == true) return
        updateJob = serviceScope.launch {
            while (isActive) {
                updateState()
                delay(60000) // Update every minute
            }
        }
    }

    private suspend fun logEvent(type: EventType) {
        // 1. Capture Reality (Sensors + Location)
        val snapshot = sniffer.getSnapshot()
        val location = locationRepository.getFreshLocation()

        // 2. Fetch History for Context Analysis
        val historyLimit = System.currentTimeMillis() - (30L * 24 * 60 * 60 * 1000)
        val history = appDatabase.eventLogDao().getRecentEventsSnapshot(historyLimit)
        val prediction = riskEngine.assessRisk(snapshot, history)

        // 3. Calculate Current Biology
        val profile = appDatabase.bioProfileDao().getProfileSnapshot()
        val weight = profile?.weightKg ?: 75.0
        val ke = profile?.currentKe ?: 0.35
        val currentCp = pharmaEngine.calculateTotalCp(history, System.currentTimeMillis(), weight, ke)

        // 4. Temporal Context
        val now = Calendar.getInstance()
        // Placeholder for dynamic wake time until Profile learning is fully active
        val wakeTime = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 8) 
            set(Calendar.MINUTE, 0)
        }
        val minutesFromWake = ((now.timeInMillis - wakeTime.timeInMillis) / 60000).toInt()

        // 5. Build the "Total Recall" Event
        val rawEvent = EventLog(
            timestamp = now.timeInMillis,
            dayOfWeek = now.get(Calendar.DAY_OF_WEEK),
            hourOfDay = now.get(Calendar.HOUR_OF_DAY),
            minutesFromWake = minutesFromWake,
            type = type,
            predictedCp = currentCp,
            keSnapshot = ke,
            timeSinceLastDose = 0, 
            
            latitude = location?.latitude,
            longitude = location?.longitude,
            altitude = location?.altitude,
            gpsAccuracy = location?.accuracy,
            speed = location?.speed,
            
            activityType = 0, 
            stepCount = snapshot.totalStepsSinceBoot,
            devicePitch = snapshot.pitch, 
            deviceRoll = snapshot.roll,
            
            ambientLux = snapshot.lux,
            pressureHpa = snapshot.pressure,
            humidityPct = snapshot.humidity,
            temperatureC = snapshot.temp,
            
            batteryLevel = snapshot.battery,
            isCharging = snapshot.charging,
            screenBrightness = snapshot.brightness,
            ringerMode = snapshot.ringer,
            musicActive = snapshot.music,
            headphoneConnected = snapshot.headphones,
            
            networkType = snapshot.network,
            wifiSsidHash = snapshot.wifiHash,
            foregroundApp = snapshot.appData.packageName,
            foregroundAppCategory = snapshot.appData.category,
            foregroundAppUsageTime = snapshot.appData.usageTimeToday
        )

        // 6. Enforce Rules & Save
        val finalEvent = protocolEnforcer.enforceRules(rawEvent, history, prediction, snapshot)
        appDatabase.eventLogDao().insert(finalEvent)
        
        updateState()
    }

    private suspend fun updateState() {
        val historyLimit = System.currentTimeMillis() - (48L * 60 * 60 * 1000)
        val recentEvents = appDatabase.eventLogDao().getRecentEventsSnapshot(historyLimit)
        
        val profile = appDatabase.bioProfileDao().getProfileSnapshot()
        val weight = profile?.weightKg ?: 75.0
        val ke = profile?.currentKe ?: 0.35
        
        val currentCp = pharmaEngine.calculateTotalCp(recentEvents, System.currentTimeMillis(), weight, ke)
        
        val snapshot = sniffer.getSnapshot()
        val riskProfile = riskEngine.assessRisk(snapshot, recentEvents)
        
        notificationDispatcher.updateNotification(currentCp, riskProfile.riskLevel)
        
        val manager = GlanceAppWidgetManager(applicationContext)
        val widget = BioPacerWidget()
        val glanceIds = manager.getGlanceIds(widget.javaClass)
        
        glanceIds.forEach { glanceId ->
            updateAppWidgetState(applicationContext, PreferencesGlanceStateDefinition, glanceId) { prefs ->
                prefs.toMutablePreferences().apply {
                    this[BioPacerWidget.CP_LEVEL] = currentCp
                    this[BioPacerWidget.RISK_LEVEL] = riskProfile.riskLevel
                }
            }
        }
        widget.updateAll(applicationContext)
    }

    override fun onDestroy() {
        super.onDestroy()
        serviceScope.cancel()
    }
}
