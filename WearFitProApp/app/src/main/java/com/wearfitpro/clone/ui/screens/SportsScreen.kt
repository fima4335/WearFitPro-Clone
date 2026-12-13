package com.wearfitpro.clone.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.wearfitpro.clone.data.SportRecord
import com.wearfitpro.clone.ui.theme.OrangePrimary
import com.wearfitpro.clone.viewmodel.MainViewModel

@Composable
fun SportsScreen(viewModel: MainViewModel) {
    val records by viewModel.sportRecords.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        Surface(color = OrangePrimary, modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Sports & Workouts",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onPrimary
                )
                Text(
                    text = "${records.size} activities recorded",
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f)
                )
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(records) { record ->
                SportCard(record)
            }
        }
    }
}

@Composable
private fun SportCard(record: SportRecord) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = record.type.icon,
                style = MaterialTheme.typography.displayLarge
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = record.type.displayName,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = record.date,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Text("${record.durationMinutes} min")
                    Text("${record.calories} kcal")
                    if (record.distanceKm > 0) {
                        Text("%.1f km".format(record.distanceKm))
                    }
                    if (record.avgHeartRate > 0) {
                        Text("${record.avgHeartRate} bpm")
                    }
                }
            }
        }
    }
}
