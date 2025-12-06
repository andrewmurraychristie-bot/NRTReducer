package com.example.nrtreplacer.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import org.osmdroid.views.MapView
import com.example.nrtreplacer.core.Cluster
import com.example.nrtreplacer.data.EventLog
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.overlay.Marker
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun MapComposable(
    mapView: MapView,
    events: List<EventLog>,
    clusters: List<Cluster> = emptyList(),
    modifier: Modifier = Modifier
) {
    // Hold the pre-calculated grid to avoid re-calculating on every frame
    val heatMapGrid = remember { mutableStateMapOf<Pair<Long, Long>, Int>() }

    // Re-calculate grid only when events change, on a background thread
    LaunchedEffect(events) {
        withContext(Dispatchers.Default) {
            val gridPrecision = 2000.0 // Reduced from 100,000.0. 
            // 2000.0 ~= 50 meter precision (at 48 deg lat). 
            // This forces nearby points to "snap" to the same cell, creating real clusters.
            
            val newGrid = mutableMapOf<Pair<Long, Long>, Int>()
            
            events.forEach { event ->
                if (event.latitude != null && event.longitude != null) {
                    val gridLat = (event.latitude * gridPrecision).toLong()
                    val gridLon = (event.longitude * gridPrecision).toLong()
                    val key = gridLat to gridLon
                    newGrid[key] = (newGrid[key] ?: 0) + 1
                }
            }
            
            withContext(Dispatchers.Main) {
                heatMapGrid.clear()
                heatMapGrid.putAll(newGrid)
            }
        }
    }

    AndroidView(
        factory = { mapView },
        modifier = modifier.fillMaxSize(),
        update = { map ->
            // Remove existing overlays (except location)
            map.overlays.removeAll { it is org.osmdroid.views.overlay.Polygon }
            
            // 1. Draw Hotspot Clusters (The "Official" Clusters)
            clusters.forEach { cluster ->
                val center = GeoPoint(cluster.centerLat, cluster.centerLon)
                val circle = org.osmdroid.views.overlay.Polygon()
                circle.points = org.osmdroid.views.overlay.Polygon.pointsAsCircle(center, 100.0) // 100m radius
                
                // Use Red/Orange to signify "Hotspot" (distinct from Blue GPS)
                circle.fillPaint.color = android.graphics.Color.argb(60, 255, 87, 34) // Deep Orange (Material 500)
                circle.outlinePaint.color = android.graphics.Color.RED
                circle.outlinePaint.strokeWidth = 2f
                circle.title = cluster.label ?: "Hotspot: ${cluster.points.size} events"
                
                map.overlays.add(circle)
            }
            
            // 2. Draw Heatmap (The "Raw" Data)
            // Now iterating over the simplified grid, not raw events
            val gridPrecision = 2000.0
            
            heatMapGrid.forEach { (key, count) ->
                val (gridLat, gridLon) = key
                val centerLat = gridLat / gridPrecision
                val centerLon = gridLon / gridPrecision
                val center = GeoPoint(centerLat, centerLon)

                val circle = org.osmdroid.views.overlay.Polygon()
                // Radius increased to 15m to represent the 50m block visually
                circle.points = org.osmdroid.views.overlay.Polygon.pointsAsCircle(center, 15.0) 
                
                // Color logic: Darker/More Opaque for higher density
                val alpha = (50 + (count * 30)).coerceAtMost(220)
                val color = android.graphics.Color.argb(alpha, 255, 0, 0) // Red base
                
                circle.fillPaint.color = color
                circle.outlinePaint.color = android.graphics.Color.TRANSPARENT
                circle.title = "Events: $count"
                
                map.overlays.add(circle)
            }
            
            map.invalidate()
        }
    )
}

