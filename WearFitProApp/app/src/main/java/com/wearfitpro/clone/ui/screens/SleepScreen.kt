package com.wearfitpro.clone.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.wearfitpro.clone.ui.components.MetricCard
import com.wearfitpro.clone.ui.components.SectionHeader
import com.wearfitpro.clone.ui.theme.AccentBlue
import com.wearfitpro.clone.ui.theme.AccentGreen
import com.wearfitpro.clone.ui.theme.AccentPurple
import com.wearfitpro.clone.ui.theme.OrangePrimary
import com.wearfitpro.clone.viewmodel.MainViewModel

@Composable
fun SleepScreen(viewModel: MainViewModel) {
    val sleep by viewModel.sleepData.collectAsState()

    fun formatMinutes(mins: Int): String {
        val h = mins / 60
        val m = mins % 60
        return "${h}h ${m}m"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Surface(color = AccentPurple, modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Sleep Analysis",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onPrimary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Last night: ${formatMinutes(sleep.totalMinutes)}",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onPrimary
                )
                Text(
                    text = "Quality: ${sleep.quality}%",
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(title = "Sleep Stages")

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            MetricCard(
                title = "Deep",
                value = formatMinutes(sleep.deepMinutes),
                progress = sleep.deepMinutes.toFloat() / sleep.totalMinutes.coerceAtLeast(1),
                accentColor = AccentPurple,
                modifier = Modifier.weight(1f)
            )
            MetricCard(
                title = "Light",
                value = formatMinutes(sleep.lightMinutes),
                progress = sleep.lightMinutes.toFloat() / sleep.totalMinutes.coerceAtLeast(1),
                accentColor = AccentBlue,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            MetricCard(
                title = "REM",
                value = formatMinutes(sleep.remMinutes),
                progress = sleep.remMinutes.toFloat() / sleep.totalMinutes.coerceAtLeast(1),
                accentColor = AccentGreen,
                modifier = Modifier.weight(1f)
            )
            MetricCard(
                title = "Awake",
                value = formatMinutes(sleep.awakeMinutes),
                progress = sleep.awakeMinutes.toFloat() / sleep.totalMinutes.coerceAtLeast(1),
                accentColor = OrangePrimary,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Tips for better sleep",
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text("• Keep a consistent bedtime")
                Text("• Avoid screens 30 min before sleep")
                Text("• Keep the room cool and dark")
                Text("• Limit caffeine after 14:00")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}
