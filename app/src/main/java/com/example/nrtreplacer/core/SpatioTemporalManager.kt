package com.example.nrtreplacer.core

import android.content.Context
import com.google.android.gms.location.ActivityRecognitionClient
import com.google.android.gms.location.FusedLocationProviderClient
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SpatioTemporalManager @Inject constructor(
    @ApplicationContext private val context: Context,
    // Typically these would be injected or created here. For now we assume typical creation.
    // In a real generic Hilt setup we might inject them if provided by another module.
) {
    // These will be initialized in a real app, placeholder for now or we could use EntryPoints.
    // private val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)
    // private val activityRecognitionClient = ActivityRecognition.getClient(context)

    private val _isMorningRoutine = MutableStateFlow(false)
    val isMorningRoutine: StateFlow<Boolean> = _isMorningRoutine

    private var wakeLocationLat: Double? = null
    private var wakeLocationLon: Double? = null

    // This would be called by the ActivityTransitionReceiver or similar mechanism
    fun onActivityTransition(type: Int, timestamp: Long) {
        val hour = java.util.Calendar.getInstance().apply { timeInMillis = timestamp }.get(java.util.Calendar.HOUR_OF_DAY)
        
        // Dynamic Wake Detection: Walking > 4:00 AM
        // Assuming ActivityType 7 is WALKING (DetectedActivity.WALKING)
        if (type == 7 && hour >= 4 && !_isMorningRoutine.value) {
            _isMorningRoutine.value = true
            captureWakeLocation()
        }
    }

    fun onLocationUpdate(lat: Double, lon: Double) {
        // Commute Detection: End morning routine if > 150m from wake location
        if (_isMorningRoutine.value && wakeLocationLat != null && wakeLocationLon != null) {
            val dist = distanceMeters(lat, lon, wakeLocationLat!!, wakeLocationLon!!)
            if (dist > 150.0) {
                _isMorningRoutine.value = false
            }
        }
    }

    private fun captureWakeLocation() {
        // In real impl: fetch last known location from fusedLocationClient
        // For this exercise we assume it's pushed via onLocationUpdate or similar
    }

    private fun distanceMeters(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val R = 6371e3 // metres
        val phi1 = lat1 * Math.PI / 180
        val phi2 = lat2 * Math.PI / 180
        val deltaPhi = (lat2 - lat1) * Math.PI / 180
        val deltaLambda = (lon2 - lon1) * Math.PI / 180

        val a = Math.sin(deltaPhi / 2) * Math.sin(deltaPhi / 2) +
                Math.cos(phi1) * Math.cos(phi2) *
                Math.sin(deltaLambda / 2) * Math.sin(deltaLambda / 2)
        val c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a))

        return R * c
    }
    fun getClusters(): List<com.example.nrtreplacer.data.SpatioTemporalCluster> = emptyList()
    suspend fun refreshClusters() {}
    fun getCurrentCluster(): com.example.nrtreplacer.data.SpatioTemporalCluster? = null
}

