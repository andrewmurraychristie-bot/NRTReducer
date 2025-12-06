package com.example.nrtreplacer.data

import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withTimeout
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocationRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)

    /**
     * Retrieves a fresh location fix with High Accuracy.
     * Falls back to LastKnownLocation if the fresh fix fails or times out (5s).
     * 
     * This fixes the "Time Travel" bug where stale location data was used for new events.
     */
    @SuppressLint("MissingPermission")
    suspend fun getFreshLocation(): Location? {
        return try {
            // Attempt to get a fresh location within 5 seconds
            withTimeout(5000L) {
                val cancellationTokenSource = CancellationTokenSource()
                fusedLocationClient.getCurrentLocation(
                    Priority.PRIORITY_HIGH_ACCURACY,
                    cancellationTokenSource.token
                ).await()
            }
        } catch (e: Exception) {
            // Fallback: Try to get the last known location if fresh fix fails
            try {
                fusedLocationClient.lastLocation.await()
            } catch (e2: Exception) {
                null
            }
        }
    }
}

