package com.example.nrtreplacer.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.nrtreplacer.data.EventLog
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@Composable
fun LogList(
    events: List<EventLog>,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier) {
        items(events) { event ->
            LogItem(event)
        }
    }
}

@Composable
fun LogItem(event: EventLog) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp, horizontal = 8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = event.type.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = if(event.type.name == "SMOKE") MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = formatTime(event.timestamp),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            
            Text(
                text = """
                    bio: scalar=${event.bioavailabilityScalar} | Cp=${"%.2f".format(event.predictedCp)}
                    loc: ${event.latitude ?: "null"}, ${event.longitude ?: "null"} (acc: ${event.gpsAccuracy}m)
                    env: lux=${event.ambientLux} | press=${event.pressureHpa}
                    dig: bat=${event.batteryLevel}% | music=${event.musicActive}
                    app: ${event.foregroundApp} (${event.foregroundAppCategory})
                    mot: steps=${event.stepCount} | pitch=${event.devicePitch?.toInt()}
                """.trimIndent(),
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

private fun formatTime(timestamp: Long): String {
    return Instant.ofEpochMilli(timestamp)
        .atZone(ZoneId.systemDefault())
        .format(DateTimeFormatter.ofPattern("dd/MM HH:mm:ss"))
}
