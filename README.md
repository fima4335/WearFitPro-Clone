# WearFit Pro Clone

Рабочее Android-приложение (Kotlin + Jetpack Compose) в стиле WearFit Pro.

## Важно

Открывай в Android Studio именно папку **`WearFitProApp`**, а не корень репозитория.

```
File → Open → …/WearFitPro-Clone/WearFitProApp
```

## Возможности

- **Home** — шаги, калории, дистанция, пульс, SpO2, давление, стресс
- **Sports** — история тренировок
- **Sleep** — стадии сна + качество
- **Device** — BLE-сканирование, подключение часов, Find Watch
- Тёмная тема Material 3

## Kotlin-файлы (всего 3)

```
WearFitProApp/app/src/main/java/com/wearfitpro/clone/
  MainActivity.kt   — Activity, ViewModel, UI-компоненты
  Screens.kt        — экраны Dashboard / Sports / Sleep / Device
  BleManager.kt     — Bluetooth LE
```

## Запуск

1. `git clone https://github.com/fima4335/WearFitPro-Clone.git`
2. Android Studio → Open → папка `WearFitProApp`
3. Дождись Gradle Sync (первый раз может скачать зависимости)
4. Запусти на **реальном телефоне** (Bluetooth)

## BLE

Nordic UART Service `6e400001-b5a3-f393-e0a9-e50e24dcca9e` — частый на бюджетных часах (Bluetrum).
Протокол: https://github.com/milcorix/wearfit-pro-ble

## Требования

- Android Studio Hedgehog или новее
- JDK 17
- minSdk 26
