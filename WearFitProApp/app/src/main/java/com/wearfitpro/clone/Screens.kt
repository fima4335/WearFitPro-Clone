package com.wearfitpro.clone

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BluetoothSearching
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Watch
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DashboardScreen(vm: MainViewModel) {
    val health by vm.health.collectAsState()
    val state by vm.connectionState.collectAsState()
    val device by vm.connectedDevice.collectAsState()
    val online = state == BleManager.ConnectionState.CONNECTED

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Surface(color = OrangePrimary, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column {
                        Text("WearFit Pro", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                        Text(if (online) (device?.name ?: "Connected") else "No device", color = Color.White.copy(0.85f), fontSize = 14.sp)
                    }
                    StatusChip(if (online) "Online" else "Offline", online)
                }
                if (online) {
                    Spacer(Modifier.height(8.dp))
                    Text("Battery ${health.battery}%", color = Color.White.copy(0.9f))
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("Today Activity", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            TextButton(onClick = { vm.refresh() }) { Text("Refresh", color = OrangePrimary) }
        }
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            MetricCard("Steps", "%,d".format(health.steps), "/ ${health.stepsGoal}", health.steps.toFloat() / health.stepsGoal, AccentGreen, Modifier.weight(1f))
            MetricCard("Calories", "${health.calories}", "kcal", health.calories.toFloat() / health.caloriesGoal, OrangePrimary, Modifier.weight(1f))
        }
        Spacer(Modifier.height(12.dp))
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            MetricCard("Distance", "%.1f".format(health.distanceKm), "km", color = AccentBlue, modifier = Modifier.weight(1f))
            MetricCard("Heart Rate", "${health.heartRate}", "bpm", color = AccentRed, modifier = Modifier.weight(1f))
        }
        Spacer(Modifier.height(16.dp))
        Text("Health", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(horizontal = 16.dp))
        Spacer(Modifier.height(8.dp))
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            MetricCard("SpO2", "${health.spo2}", "%", color = AccentBlue, modifier = Modifier.weight(1f))
            MetricCard("BP", "${health.bpSys}/${health.bpDia}", "mmHg", color = AccentPurple, modifier = Modifier.weight(1f))
        }
        Spacer(Modifier.height(12.dp))
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            MetricCard("Stress", "${health.stress}", "/100", health.stress / 100f, AccentPurple, Modifier.weight(1f))
            MetricCard("Temp", "36.5", "C", color = AccentGreen, modifier = Modifier.weight(1f))
        }
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
fun SportsScreen(vm: MainViewModel) {
    Column(Modifier.fillMaxSize()) {
        Surface(color = OrangePrimary, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp)) {
                Text("Sports", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text("${vm.sports.size} activities", color = Color.White.copy(0.9f))
            }
        }
        LazyColumn(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(vm.sports) { s ->
                Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = DarkSurface)) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(s.icon, color = OrangePrimary, fontSize = 16.sp, fontWeight = FontWeight.Bold, modifier = Modifier.width(56.dp))
                        Column {
                            Text(s.name, color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                            Text(s.date, color = Color.White.copy(0.6f), fontSize = 13.sp)
                            Text("${s.minutes} min  ${s.kcal} kcal" + if (s.km > 0) "  %.1f km".format(s.km) else "", color = Color.White.copy(0.8f), fontSize = 13.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SleepScreen(vm: MainViewModel) {
    val sleep by vm.sleep.collectAsState()
    fun fmt(m: Int) = "${m / 60}h ${m % 60}m"
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Surface(color = AccentPurple, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp)) {
                Text("Sleep", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text("Last night: ${fmt(sleep.totalMin)}", color = Color.White, fontSize = 18.sp)
                Text("Quality: ${sleep.quality}%", color = Color.White.copy(0.9f))
            }
        }
        Spacer(Modifier.height(16.dp))
        Text("Stages", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(horizontal = 16.dp))
        Spacer(Modifier.height(8.dp))
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            MetricCard("Deep", fmt(sleep.deepMin), progress = sleep.deepMin.toFloat() / sleep.totalMin, color = AccentPurple, modifier = Modifier.weight(1f))
            MetricCard("Light", fmt(sleep.lightMin), progress = sleep.lightMin.toFloat() / sleep.totalMin, color = AccentBlue, modifier = Modifier.weight(1f))
        }
        Spacer(Modifier.height(12.dp))
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            MetricCard("REM", fmt(sleep.remMin), progress = sleep.remMin.toFloat() / sleep.totalMin, color = AccentGreen, modifier = Modifier.weight(1f))
            MetricCard("Awake", fmt(sleep.awakeMin), progress = sleep.awakeMin.toFloat() / sleep.totalMin, color = OrangePrimary, modifier = Modifier.weight(1f))
        }
        Spacer(Modifier.height(20.dp))
        Card(Modifier.fillMaxWidth().padding(horizontal = 16.dp), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = DarkSurface)) {
            Column(Modifier.padding(16.dp)) {
                Text("Tips", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(8.dp))
                Text("Keep consistent bedtime", color = Color.White.copy(0.8f))
                Text("Avoid screens before sleep", color = Color.White.copy(0.8f))
                Text("Cool dark room", color = Color.White.copy(0.8f))
            }
        }
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
fun DeviceScreen(vm: MainViewModel) {
    val scanning by vm.isScanning.collectAsState()
    val devices by vm.devices.collectAsState()
    val state by vm.connectionState.collectAsState()
    val connected by vm.connectedDevice.collectAsState()
    val online = state == BleManager.ConnectionState.CONNECTED

    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { results ->
        if (results.values.all { it }) vm.startScan()
    }

    fun requestAndScan() {
        val perms = mutableListOf(Manifest.permission.ACCESS_FINE_LOCATION)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            perms += Manifest.permission.BLUETOOTH_SCAN
            perms += Manifest.permission.BLUETOOTH_CONNECT
        }
        permissionLauncher.launch(perms.toTypedArray())
    }

    Column(Modifier.fillMaxSize()) {
        Surface(color = OrangePrimary, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp)) {
                Text("My Device", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                StatusChip(when (state) {
                    BleManager.ConnectionState.CONNECTED -> "Connected"
                    BleManager.ConnectionState.CONNECTING, BleManager.ConnectionState.DISCOVERING_SERVICES -> "Connecting..."
                    else -> "Disconnected"
                }, online)
            }
        }
        if (online && connected != null) {
            Card(Modifier.fillMaxWidth().padding(16.dp), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = DarkSurface)) {
                Column(Modifier.padding(16.dp)) {
                    Text(connected!!.name, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                    Text(connected!!.address, color = Color.White.copy(0.6f), fontSize = 13.sp)
                    Spacer(Modifier.height(14.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Button(onClick = { vm.findWatch() }, colors = ButtonDefaults.buttonColors(containerColor = AccentGreen)) {
                            Icon(Icons.Default.Notifications, null)
                            Spacer(Modifier.width(6.dp))
                            Text("Find Watch")
                        }
                        OutlinedButton(onClick = { vm.disconnect() }) { Text("Disconnect", color = Color.White) }
                    }
                }
            }
        } else {
            Spacer(Modifier.height(16.dp))
            Button(
                onClick = { if (scanning) vm.stopScan() else requestAndScan() },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = OrangePrimary)
            ) {
                if (scanning) {
                    CircularProgressIndicator(Modifier.size(18.dp), color = Color.White, strokeWidth = 2.dp)
                    Spacer(Modifier.width(8.dp))
                    Text("Scanning... (tap stop)")
                } else {
                    Icon(Icons.Default.BluetoothSearching, null)
                    Spacer(Modifier.width(8.dp))
                    Text("Scan for Watches")
                }
            }
            Spacer(Modifier.height(12.dp))
            Text("Available Devices", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(horizontal = 16.dp))
            if (devices.isEmpty() && !scanning) {
                Text("No devices. Turn on watch nearby.", color = Color.White.copy(0.5f), modifier = Modifier.padding(32.dp))
            }
            LazyColumn(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(devices) { d ->
                    Card(Modifier.fillMaxWidth().clickable { vm.connect(d) }, shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = DarkSurface)) {
                        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Watch, null, tint = OrangePrimary, modifier = Modifier.size(32.dp))
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Text(d.name, color = Color.White, fontSize = 16.sp)
                                Text(d.address, color = Color.White.copy(0.5f), fontSize = 12.sp)
                            }
                            Text("${d.rssi} dBm", color = Color.White.copy(0.5f), fontSize = 12.sp)
                        }
                    }
                }
            }
        }
    }
}
