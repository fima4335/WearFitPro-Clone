package com.wearfitpro.clone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.Watch
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

val OrangePrimary = Color(0xFFFF6B35)
val DarkBg = Color(0xFF0F0F1A)
val DarkSurface = Color(0xFF1E1E2E)
val AccentGreen = Color(0xFF00C853)
val AccentBlue = Color(0xFF2979FF)
val AccentPurple = Color(0xFFAA00FF)
val AccentRed = Color(0xFFFF1744)

data class HealthData(
    val steps: Int = 6842,
    val stepsGoal: Int = 10000,
    val calories: Int = 287,
    val caloriesGoal: Int = 500,
    val distanceKm: Float = 4.7f,
    val heartRate: Int = 72,
    val spo2: Int = 98,
    val bpSys: Int = 118,
    val bpDia: Int = 76,
    val stress: Int = 32,
    val battery: Int = 78
)

data class SleepData(
    val totalMin: Int = 425,
    val deepMin: Int = 95,
    val lightMin: Int = 210,
    val remMin: Int = 85,
    val awakeMin: Int = 35,
    val quality: Int = 78
)

data class SportRecord(
    val name: String,
    val icon: String,
    val minutes: Int,
    val kcal: Int,
    val km: Float,
    val date: String
)

class MainViewModel(private val ble: BleManager) : ViewModel() {
    val isScanning = ble.isScanning
    val devices = ble.discoveredDevices
    val connectionState = ble.connectionState
    val connectedDevice = ble.connectedDevice

    private val _health = MutableStateFlow(HealthData())
    val health: StateFlow<HealthData> = _health.asStateFlow()

    private val _sleep = MutableStateFlow(SleepData())
    val sleep: StateFlow<SleepData> = _sleep.asStateFlow()

    val sports = listOf(
        SportRecord("Running", "RUN", 32, 245, 4.2f, "2026-12-11"),
        SportRecord("Walking", "WALK", 45, 120, 3.1f, "2026-12-10"),
        SportRecord("Yoga", "YOGA", 25, 80, 0f, "2026-12-09"),
        SportRecord("Cycling", "BIKE", 50, 380, 15.4f, "2026-12-08")
    )

    private val _tab = MutableStateFlow(0)
    val tab: StateFlow<Int> = _tab.asStateFlow()

    init {
        viewModelScope.launch {
            connectionState.collect { state ->
                if (state == BleManager.ConnectionState.CONNECTED) {
                    while (connectionState.value == BleManager.ConnectionState.CONNECTED) {
                        delay(3000)
                        val h = _health.value
                        _health.value = h.copy(
                            heartRate = (65..95).random(),
                            steps = h.steps + (0..12).random()
                        )
                    }
                }
            }
        }
    }

    fun selectTab(i: Int) { _tab.value = i }
    fun startScan() = ble.startScan()
    fun stopScan() = ble.stopScan()
    fun connect(d: BleDevice) = ble.connect(d)
    fun disconnect() = ble.disconnect()
    fun findWatch() = ble.findWatch()
    fun refresh() {
        viewModelScope.launch {
            delay(400)
            val h = _health.value
            _health.value = h.copy(
                heartRate = (68..88).random(),
                spo2 = (96..99).random()
            )
        }
    }
}

class MainViewModelFactory(private val ble: BleManager) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return MainViewModel(ble) as T
    }
}

class MainActivity : ComponentActivity() {
    private lateinit var bleManager: BleManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bleManager = BleManager(applicationContext)
        enableEdgeToEdge()
        setContent {
            val vm: MainViewModel = viewModel(factory = MainViewModelFactory(bleManager))
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = OrangePrimary,
                    background = DarkBg,
                    surface = DarkSurface,
                    onPrimary = Color.White,
                    onBackground = Color.White,
                    onSurface = Color.White
                )
            ) {
                App(vm)
            }
        }
    }

    override fun onDestroy() {
        bleManager.disconnect()
        super.onDestroy()
    }
}

@Composable
fun App(vm: MainViewModel) {
    val tab by vm.tab.collectAsState()
    val tabs = listOf(
        "Home" to Icons.Default.Home,
        "Sports" to Icons.Default.DirectionsRun,
        "Sleep" to Icons.Default.NightsStay,
        "Device" to Icons.Default.Watch
    )

    Scaffold(
        containerColor = DarkBg,
        bottomBar = {
            NavigationBar(containerColor = DarkSurface) {
                tabs.forEachIndexed { i, (title, icon) ->
                    NavigationBarItem(
                        selected = tab == i,
                        onClick = { vm.selectTab(i) },
                        icon = { Icon(icon, contentDescription = title) },
                        label = { Text(title) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = OrangePrimary,
                            selectedTextColor = OrangePrimary,
                            indicatorColor = OrangePrimary.copy(alpha = 0.2f)
                        )
                    )
                }
            }
        }
    ) { padding ->
        Box(Modifier.padding(padding)) {
            when (tab) {
                0 -> DashboardScreen(vm)
                1 -> SportsScreen(vm)
                2 -> SleepScreen(vm)
                3 -> DeviceScreen(vm)
            }
        }
    }
}

@Composable
fun MetricCard(
    title: String,
    value: String,
    unit: String = "",
    progress: Float = -1f,
    color: Color = OrangePrimary,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = DarkSurface)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(title, color = Color.White.copy(0.7f), fontSize = 13.sp)
            Spacer(Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.Bottom) {
                Text(value, color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
                if (unit.isNotEmpty()) {
                    Text(" $unit", color = Color.White.copy(0.6f), fontSize = 13.sp,
                        modifier = Modifier.padding(bottom = 3.dp))
                }
            }
            if (progress in 0f..1f) {
                Spacer(Modifier.height(10.dp))
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier.fillMaxWidth().height(5.dp).clip(RoundedCornerShape(3.dp)),
                    color = color,
                    trackColor = color.copy(0.2f)
                )
            }
        }
    }
}

@Composable
fun StatusChip(text: String, online: Boolean) {
    val bg = if (online) AccentGreen.copy(0.2f) else Color.Gray.copy(0.2f)
    val fg = if (online) AccentGreen else Color.Gray
    Row(
        Modifier.clip(RoundedCornerShape(20.dp)).background(bg)
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(8.dp).clip(CircleShape).background(fg))
        Spacer(Modifier.width(6.dp))
        Text(text, color = fg, fontSize = 13.sp)
    }
}
