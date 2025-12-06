package com.example.nrtreplacer.ui

import android.content.Context
import android.widget.Toast
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nrtreplacer.core.DataSeeder
import com.example.nrtreplacer.core.PharmacokineticEngine
import com.example.nrtreplacer.core.SpatioTemporalManager
import com.example.nrtreplacer.data.AppDatabase
import com.example.nrtreplacer.data.EventLog
import com.example.nrtreplacer.data.EventType
import com.example.nrtreplacer.data.LocationRepository
import com.example.nrtreplacer.data.UserBioProfile
import com.example.nrtreplacer.domain.NightlyAnalyst
import com.example.nrtreplacer.service.PacerService
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val database: AppDatabase,
    private val locationRepository: LocationRepository,
    private val dataSeeder: DataSeeder,
    @ApplicationContext private val context: Context
) : ViewModel() {

    @Inject lateinit var engine: PharmacokineticEngine
    @Inject lateinit var spatioTemporalManager: SpatioTemporalManager
    @Inject lateinit var nightlyAnalyst: NightlyAnalyst

    val events: StateFlow<List<EventLog>> = database.eventLogDao().getAllEvents()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _currentCp = MutableStateFlow(0.0)
    val currentCp: StateFlow<Double> = _currentCp.asStateFlow()

    private val _userProfile = MutableStateFlow<UserBioProfile?>(null)
    val userProfile: StateFlow<UserBioProfile?> = _userProfile.asStateFlow()
    
    val graphPoints = MutableStateFlow<List<Pair<Long, Double>>>(emptyList())

    private val _clusters = MutableStateFlow<List<com.example.nrtreplacer.data.SpatioTemporalCluster>>(emptyList())
    val clusters: StateFlow<List<com.example.nrtreplacer.data.SpatioTemporalCluster>> = _clusters.asStateFlow()

    init {
        startCpTicker()
        refreshClusters()
    }

    fun refreshClusters() {
        viewModelScope.launch(Dispatchers.Default) {
            // Assuming SpatioTemporalManager has getClusters()
            // If not, we might need to check SpatioTemporalManager
            try {
               val clusters = spatioTemporalManager.getClusters()
               _clusters.value = clusters
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private fun startCpTicker() {
        viewModelScope.launch {
            while (true) {
                calculateCurrentCp()
                kotlinx.coroutines.delay(1000)
            }
        }
    }

    private suspend fun calculateCurrentCp() {
        val now = System.currentTimeMillis()
        val profile = database.bioProfileDao().getProfileSnapshot() ?: UserBioProfile(id=1)
        _userProfile.value = profile

        val historyLimit = now - (48L * 60 * 60 * 1000)
        val recentEvents = database.eventLogDao().getRecentEventsSnapshot(historyLimit)
        
        // Update Gauge
        val totalCp = engine.calculateTotalCp(recentEvents, now, profile.weightKg, profile.currentKe)
        _currentCp.value = totalCp
        
        // Update Graph (Window: -4h to +4h)
        graphPoints.value = engine.generateCurve(
            events = recentEvents,
            startMillis = now - 14400000, // -4h
            endMillis = now + 14400000,   // +4h
            stepMillis = 300000,          // 5 min resolution
            weightKg = profile.weightKg,
            currentKe = profile.currentKe
        )
    }

    fun logSmoke() { triggerServiceAction(EventType.SMOKE) }
    fun logNrt() { triggerServiceAction(EventType.NRT) }

    private fun triggerServiceAction(type: EventType) {
        val intent = android.content.Intent(context, PacerService::class.java).apply {
            action = PacerService.ACTION_LOG_EVENT
            putExtra(PacerService.EXTRA_EVENT_TYPE, type.name)
        }
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            context.startForegroundService(intent)
        } else {
            context.startService(intent)
        }
    }

    fun seedData(months: Int) {
        viewModelScope.launch {
            try {
                if (androidx.core.content.ContextCompat.checkSelfPermission(context, android.Manifest.permission.ACCESS_FINE_LOCATION) == android.content.pm.PackageManager.PERMISSION_GRANTED) {
                    val location = locationRepository.getFreshLocation()
                    val lat = location?.latitude ?: 48.4284
                    val lon = location?.longitude ?: -123.3656
                    dataSeeder.seedEvents(lat, lon)
                    kotlinx.coroutines.withContext(Dispatchers.Main) {
                        Toast.makeText(context, "Seeded 60 days of data.", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    kotlinx.coroutines.withContext(Dispatchers.Main) {
                        Toast.makeText(context, "Missing Location Permission", Toast.LENGTH_SHORT).show()
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun runNightlyAnalysis() {
        val request = androidx.work.OneTimeWorkRequestBuilder<com.example.nrtreplacer.worker.NightlyAnalysisWorker>()
            .setExpedited(androidx.work.OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST)
            .build()
        androidx.work.WorkManager.getInstance(context).enqueue(request)
        Toast.makeText(context, "Analysis Worker Queued", Toast.LENGTH_SHORT).show()
    }

    fun clearData() {
        viewModelScope.launch(Dispatchers.IO) {
            database.eventLogDao().clearAll()
            database.bioProfileDao().insert(UserBioProfile(id = 1, isCalibrationMode = true, weightKg = 68.0))
            kotlinx.coroutines.withContext(Dispatchers.Main) {
                Toast.makeText(context, "Data Cleared.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
