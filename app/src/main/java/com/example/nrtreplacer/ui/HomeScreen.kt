package com.example.nrtreplacer.ui

import androidx.compose.foundation.background
import com.example.nrtreplacer.core.Cluster
import com.example.nrtreplacer.data.SpatioTemporalCluster
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.viewmodel.compose.viewModel

enum class AppTab { HOME, LOGS, DEBUG }

@Composable
fun HomeScreen(
    mapView: org.osmdroid.views.MapView,
    viewModel: MainViewModel = viewModel()
) {
    val events by viewModel.events.collectAsState(initial = emptyList())
    val clusters by viewModel.clusters.collectAsState()
    val currentCp by viewModel.currentCp.collectAsState()
    val graphData by viewModel.graphPoints.collectAsState()
    
    var currentTab by remember { mutableStateOf(AppTab.HOME) }
    var showSetup by remember { mutableStateOf(false) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Home") },
                    selected = currentTab == AppTab.HOME,
                    onClick = { currentTab = AppTab.HOME }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.List, contentDescription = "Logs") },
                    label = { Text("Logs") },
                    selected = currentTab == AppTab.LOGS,
                    onClick = { currentTab = AppTab.LOGS }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Build, contentDescription = "Debug") },
                    label = { Text("Debug") },
                    selected = currentTab == AppTab.DEBUG,
                    onClick = { currentTab = AppTab.DEBUG }
                )
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            
            // Layer 1: Setup Overlay
            if (showSetup) {
                Box(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).zIndex(10f)) {
                    SetupScreen(onSaveComplete = { showSetup = false })
                }
            }

            // Layer 2: Map (Always Present)
            val legacyClusters = clusters.map { Cluster(it.lat, it.lon, emptyList(), it.label) }
            MapComposable(mapView = mapView, events = events, clusters = legacyClusters)

            // Layer 3: Tab Content
            if (!showSetup) {
                when (currentTab) {
                    AppTab.HOME -> {
                        // Dashboard Overlay
                        Column(modifier = Modifier.fillMaxSize()) {
                            // Top Bar
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(16.dp),
                                horizontalArrangement = Arrangement.End
                            ) {
                                IconButton(onClick = { showSetup = true }) {
                                    Icon(Icons.Default.Settings, "Settings", tint = MaterialTheme.colorScheme.primary)
                                }
                            }
                            
                            // 1. Fuel Gauge
                            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                                FuelGauge(currentCp = currentCp)
                            }
                            
                            // 2. The Graph (New)
                            Spacer(modifier = Modifier.height(16.dp))
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(200.dp)
                                    .padding(16.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f))
                            ) {
                                AndroidView(
                                    modifier = Modifier.fillMaxSize().padding(8.dp),
                                    factory = { ctx -> com.example.nrtreplacer.GraphView(ctx) },
                                    update = { view -> view.setData(graphData) }
                                )
                            }
                        }
                    }
                    AppTab.LOGS -> {
                        Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
                            Text("Event Log", style = MaterialTheme.typography.headlineMedium, modifier = Modifier.padding(16.dp))
                            LogList(events = events, modifier = Modifier.weight(1f))
                        }
                    }
                    AppTab.DEBUG -> {
                        Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).padding(16.dp)) {
                            Text("Debug Tools", style = MaterialTheme.typography.headlineMedium, modifier = Modifier.padding(bottom = 16.dp))
                            DebugPanel(
                                onInjectSmoke = { viewModel.logSmoke() },
                                onInjectNrt = { viewModel.logNrt() },
                                onSeedData = { months -> viewModel.seedData(months) },
                                onClearData = { viewModel.clearData() },
                                onRunNightlyAnalysis = { viewModel.runNightlyAnalysis() },
                                clusterCount = clusters.size,
                                weightKg = 68.0, // Fixed visualization
                                ke = 0.35
                            )
                        }
                    }
                }
            }
        }
    }
}
