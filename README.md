# WearFit Pro Clone

Android companion app inspired by **WearFit Pro** — smartwatch connectivity, health tracking, sports, sleep analysis and more.

Open this project directly in **Android Studio**.

## Features

### Implemented
- **Dashboard** — steps, calories, distance, heart rate, SpO₂, blood pressure, stress
- **Sports** — workout history (running, walking, cycling, yoga, etc.)
- **Sleep** — stages breakdown (deep / light / REM / awake) + quality score
- **Device** — BLE scan, connect / disconnect, Find Watch, watch face list
- Modern dark Material 3 UI with Jetpack Compose
- Live mock data that updates when a device is connected

### Bluetooth / Watch connection
- Full BLE scanning & GATT connection framework
- Uses the common Nordic UART service (`6e400001-b5a3-f393-e0a9-e50e24dcca9e`) that many budget smartwatches (Bluetrum / XunLong based) use
- Ready for real protocol commands (time sync, health data request, find device, OTA…)

> Real protocol details for WearFit-compatible watches have been reverse-engineered in projects such as  
> [milcorix/wearfit-pro-ble](https://github.com/milcorix/wearfit-pro-ble).  
> You can extend `BleManager.kt` with the exact command frames from that repository.

## Requirements

- Android Studio Hedgehog (2023.1.1) or newer
- JDK 17
- Android device / emulator with Bluetooth (real device recommended for BLE)
- minSdk 26, targetSdk 34

## How to open

1. Clone the repository:
   ```bash
   git clone https://github.com/fima4335/WearFitPro-Clone.git
   ```
2. Open Android Studio → **File → Open** → select the `WearFitProApp` folder (or the root of the repo).
3. Let Gradle sync finish.
4. Run on a physical device (Bluetooth required).

## Project structure

```
app/
  src/main/
    java/com/wearfitpro/clone/
      MainActivity.kt
      bluetooth/BleManager.kt      ← BLE scan, connect, commands
      data/Models.kt               ← Health, Sleep, Sport, Device models
      viewmodel/MainViewModel.kt
      ui/
        theme/
        components/
        screens/                   ← Dashboard, Sports, Sleep, Device
```

## Permissions

The app requests:
- `BLUETOOTH_SCAN` / `BLUETOOTH_CONNECT` (Android 12+)
- `ACCESS_FINE_LOCATION` (required for BLE scan on older Android)
- Notifications (for future alert mirroring)

## Next steps / extending

1. Parse real health data frames in `BleManager.onCharacteristicChanged`
2. Implement time sync, notification forwarding, music control
3. Add watch-face upload via the file-transfer service (`6e400011-…`)
4. Integrate Google Fit / Health Connect
5. Add more sport modes and charts

## License

MIT — feel free to use and modify.

---
Made as an open-source starting point for WearFit-style smartwatch companion apps.
