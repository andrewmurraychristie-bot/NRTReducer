package com.example.nrtreplacer

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.example.nrtreplacer.core.DataSeeder
import com.example.nrtreplacer.core.SpatioTemporalManager
import com.example.nrtreplacer.data.AppDatabase
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import javax.inject.Inject

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class ClusteringTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Inject
    lateinit var dataSeeder: DataSeeder

    @Inject
    lateinit var spatioTemporalManager: SpatioTemporalManager

    @Inject
    lateinit var database: AppDatabase

    @Before
    fun init() {
        hiltRule.inject()
    }

    @Test
    fun verifyRealWorldClustering() = runBlocking {
        // 1. Seed Data (UVic <-> Legislature)
        // Center doesn't matter much for the new logic as it uses fixed coordinates, 
        // but we pass UVic just in case.
        dataSeeder.seedEvents(48.4634, -123.3117)

        // 2. Trigger Clustering
        spatioTemporalManager.refreshClusters()

        // 3. Verify Clusters
        val clusters = database.clusterDao().getAllClusters()
        
        println("=== Clustering Verification ===")
        println("Found ${clusters.size} clusters.")
        clusters.forEach { 
            println("Cluster at ${it.lat}, ${it.lon} (r=${it.radiusMeters}m)")
        }

        // Assertions
        // We expect at least 2 distinct clusters (Home @ UVic, Work @ Leg)
        assertTrue("Should find at least 2 clusters", clusters.size >= 2)

        // Check for UVic Cluster (approx 48.4634, -123.3117)
        val uvicCluster = clusters.find { 
            calculateDistance(it.lat, it.lon, 48.4634, -123.3117) < 500 
        }
        assertNotNull("Should find UVic (Home) cluster", uvicCluster)

        // Check for Legislature Cluster (approx 48.4196, -123.3700)
        val legCluster = clusters.find { 
            calculateDistance(it.lat, it.lon, 48.4196, -123.3700) < 500 
        }
        assertNotNull("Should find Legislature (Work) cluster", legCluster)
        
        println("Verification Successful: Found Home and Work clusters.")
    }

    private fun calculateDistance(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val earthRadius = 6371000.0 // meters
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)
        val a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                Math.sin(dLon / 2) * Math.sin(dLon / 2)
        val c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a))
        return earthRadius * c
    }
}

