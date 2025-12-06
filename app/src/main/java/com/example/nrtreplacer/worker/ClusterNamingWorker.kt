package com.example.nrtreplacer.worker

import android.content.Context
import androidx.work.WorkerParameters
import androidx.work.CoroutineWorker
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.components.SingletonComponent

class ClusterNamingWorker(
    appContext: Context, 
    workerParams: WorkerParameters
) : CoroutineWorker(appContext, workerParams) {

    @EntryPoint
    @InstallIn(SingletonComponent::class)
    interface ClusterNamingEntryPoint {
        fun database(): com.example.nrtreplacer.data.AppDatabase
        fun nominatimApi(): com.example.nrtreplacer.data.remote.NominatimApi
    }

    override suspend fun doWork(): Result {
        return try {
            val appContext = applicationContext
            val entryPoint = EntryPointAccessors.fromApplication(
                appContext,
                ClusterNamingEntryPoint::class.java
            )
            
            val database = entryPoint.database()
            val nominatimApi = entryPoint.nominatimApi()

            val unnamedClusters = database.clusterDao().getUnnamedClusters()
            
            if (unnamedClusters.isEmpty()) {
                return Result.success()
            }

            unnamedClusters.forEach { cluster ->
                try {
                    val response = nominatimApi.reverseGeocode(cluster.lat, cluster.lon)
                    val address = response.address
                    
                    if (address != null) {
                        // Naming Logic: Prioritize specific amenities/buildings
                        val name = address.amenity 
                            ?: address.building 
                            ?: address.shop 
                            ?: address.office 
                            ?: address.leisure
                            ?: address.tourism
                            ?: response.displayName.split(",").firstOrNull() 
                            ?: "Unknown Location"

                        // Categorization (Simple)
                        val category = when {
                            address.amenity != null -> address.amenity
                            address.shop != null -> "Shop"
                            address.office != null -> "Office"
                            address.leisure != null -> "Leisure"
                            else -> "Place"
                        }

                        // Format: "The James Bay Inn (Pub)"
                        val finalLabel = if (name != category) "$name ($category)" else name

                        val updatedCluster = cluster.copy(label = finalLabel)
                        database.clusterDao().update(updatedCluster)
                    } else {
                         // Fallback if address is null
                         val name = response.displayName.split(",").firstOrNull() ?: "Unknown Location"
                         val updatedCluster = cluster.copy(label = name)
                         database.clusterDao().update(updatedCluster)
                    }
                    
                    // Respect API Limits (1 request per second)
                    kotlinx.coroutines.delay(1500) 
                    
                } catch (e: Exception) {
                    android.util.Log.e("ClusterNamingWorker", "Failed to name cluster ${cluster.id}", e)
                }
            }
            
            Result.success()
        } catch (e: Exception) {
            android.util.Log.e("ClusterNamingWorker", "Worker failed", e)
            Result.retry()
        }
    }
}

