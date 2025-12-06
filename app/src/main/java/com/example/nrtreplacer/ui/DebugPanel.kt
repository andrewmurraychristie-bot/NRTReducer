package com.example.nrtreplacer.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DebugPanel(
    onInjectSmoke: () -> Unit,
    onInjectNrt: () -> Unit,
    onSeedData: (Int) -> Unit,
    onClearData: () -> Unit,
    onRunNightlyAnalysis: () -> Unit,
    clusterCount: Int,
    weightKg: Double,
    ke: Double,
    modifier: Modifier = Modifier
) {
    var seedMonths by remember { mutableFloatStateOf(2f) }

    Card(modifier = modifier.fillMaxWidth().padding(16.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("System Status", style = MaterialTheme.typography.titleMedium)
            Text("Clusters: $clusterCount | Weight: ${weightKg}kg | Ke: $ke", style = MaterialTheme.typography.bodySmall)
            
            Spacer(modifier = Modifier.height(16.dp))

            Text("Debug Controls", style = MaterialTheme.typography.titleMedium)
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Row {
                Button(onClick = onInjectSmoke, modifier = Modifier.weight(1f)) {
                    Text("Smoke (1mg)")
                }
                Button(onClick = onInjectNrt, modifier = Modifier.weight(1f)) {
                    Text("NRT (4mg)")
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text("Seed Duration: ${seedMonths.toInt()} Months")
            Slider(
                value = seedMonths,
                onValueChange = { seedMonths = it },
                valueRange = 1f..12f,
                steps = 10
            )
            
            Button(onClick = { onSeedData(seedMonths.toInt()) }, modifier = Modifier.fillMaxWidth()) {
                Text("Seed Data")
            }
            
            Spacer(modifier = Modifier.height(8.dp))

            Button(onClick = onRunNightlyAnalysis, modifier = Modifier.fillMaxWidth()) {
                Text("Run Nightly Analysis")
            }
            
            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onClearData, 
                modifier = Modifier.fillMaxWidth(),
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                )
            ) {
                Text("CLEAR ALL DATA")
            }
        }
    }
}

