# WearFit Pro Clone

Рабочее Android-приложение (Kotlin + Jetpack Compose) в стиле WearFit Pro.

## Возможности

- **Dashboard** — шаги, калории, дистанция, пульс, SpO₂, давление, стресс
- **Sports** — история тренировок
- **Sleep** — стадии сна + качество
- **Device** — BLE-сканирование, подключение часов, Find Watch
- Тёмная тема Material 3

## Как открыть в Android Studio

1. Скачай / склонируй репозиторий
2. **File → Open** → выбери папку `WearFitProApp`
3. Дождись Gradle Sync
4. Запусти на **реальном телефоне** (Bluetooth)

## Структура

```
WearFitProApp/
  app/src/main/java/com/wearfitpro/clone/
    MainActivity.kt   ← весь UI + ViewModel
    BleManager.kt     ← BLE подключение
```

Всего 2 Kotlin-файла — минимум ошибок, легко править.

## BLE

Используется Nordic UART Service (`6e400001-b5a3-f393-e0a9-e50e24dcca9e`), который стоит на многих бюджетных часах (Bluetrum).  
Реальные команды протокола: https://github.com/milcorix/wearfit-pro-ble

## Требования

- Android Studio Hedgehog+
- minSdk 26, targetSdk 34
- Реальный телефон с Bluetooth
