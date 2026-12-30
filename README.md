# Interactive Christmas Fireplace

Уютный интерактивный рождественский камин на **Kotlin + Jetpack Compose** (проект **Day 27 / 30**).  
Полностью анимированная сцена на Compose `Canvas` с живым огнём, искрами, снегопадом за окном, праздничным декором, процедурным звуком потрескивающих дров и режимом полноэкранной заставки.

![Interactive Christmas Fireplace Banner](docs/screenshots/banner.png)

---

## Скриншоты

<p align="center">
  <img src="docs/screenshots/fireplace-room.png" alt="Главный экран — комната с камином" width="320" />
  &nbsp;&nbsp;&nbsp;
  <img src="docs/screenshots/settings-sheet.png" alt="Панель настроек камина" width="320" />
</p>

<p align="center">
  <sub>Главный экран (Winter Night) &nbsp;·&nbsp; Панель настроек (Presets)</sub>
</p>

---

## Возможности

### Живая сцена камина
- **Анимированное пламя** (`FlameAnimation`) — многослойные покачивающиеся языки огня с динамической скоростью, высотой и яркостью.
- **Тлеющие поленья и угольки** (`EmberAnimation`) — фактура коры, годичные кольца на спилах и пульсирующие угольки.
- **Искры** (`SparkAnimation`) — постоянный поток поднимающихся искр и вспышки при нажатии на огонь или поленья.
- **Снегопад за окном** (`SnowAnimation`) — 3-слойный снег (дальний, средний, ближний план), строго обрезанный по контуру окна.
- **Мерцающие свечи** (`CandleAnimation`) — 3 интерактивные свечи с мягким радиальным свечением.
- **Атмосфера и свет** (`RoomBackground`, `RoomAtmosphereOverlay`) — деревянные панели, кирпичная труба, лучи зимнего света из окна, тёплый конус огня, парящие пылинки боке и радиальное виньетирование.
- **Новогодний декор** (`CozyDecor`, `WindowScene`, `FireplaceMantel`, `FireplaceSurround`) — ёлка с 5-конечной звездой, игрушками, леденцами и подарками, потолочная и оконная гирлянды с бантами и шишками, настенная ветка с колокольчиками, две картины в золотых рамах, венок, ковёр с бахромой и подносом с какао, кресло с пледом и подушкой, фонарь, дровница, пуансеттия, кочерга, снежный шар и щелкунчик.
- **Параллакс** — плавный сдвиг слоёв сцены при перетаскивании по экрану.

### Интерактив на главном экране
- **Тап по огню или поленьям** — вспышка дополнительных искр.
- **Тап по каждой свече** — зажечь / погасить.
- **Тап по гирлянде на полке** — включить / выключить все гирлянды и лампочки.
- **Тап по носочкам** — анимация раскачивания.
- **Тап по окну** — переключение интенсивности снегопада (`Off → Light → Medium → Heavy`).

### Нижняя панель управления
5 быстрых кнопок:
- **Settings** — открыть панель настроек (5 вкладок).
- **Sound** — включить / выключить звук камина.
- **Snow** — быстро включить / выключить снег.
- **Lighting** — переключить режим освещения комнаты.
- **Fullscreen** — полноэкранный режим заставки со скрытием системных панелей и кнопкой `Выйти`.

### Настройки и персонализация
- **4 готовых пресета:** `Christmas Eve`, `Winter Night`, `Cozy Cabin`, `Midnight Fireplace`.
- **3 стиля камина:** `Classic Stone`, `Rustic Wood`, `Elegant Marble`.
- **Параметры огня:** интенсивность (`Low` / `Medium` / `High`), высота пламени, жар углей, яркость огня, искры.
- **Освещение комнаты:** `Warm Glow`, `Blue Hour`, `Candlelight`, `Midnight`, `Christmas Lights`, общая яркость, гирлянды, мерцание свечей, уровень снега.
- **Звук без внешних MP3 (`HearthAudioEngine`):** процедурный синтез на `AudioTrack` — мягкий гул пламени, треск дров и лёгкий ветер за окном. Не запускается автоматически при старте.
- **Сохранение состояния:** все настройки сохраняются локально через **DataStore Preferences**.
- **Режим заставки:** экран не гаснет благодаря `FLAG_KEEP_SCREEN_ON`.

---

## Стек технологий

- **Язык:** Kotlin `2.0.21` (K2)
- **UI:** Jetpack Compose + Material 3 + Compose `Canvas`
- **Асинхронность:** Kotlin Coroutines & Flow (`StateFlow`)
- **Хранилище:** Jetpack DataStore Preferences `1.1.1`
- **Аудио:** Android `AudioTrack` (процедурная генерация)
- **Сборка:** AGP `8.13.2` · Gradle `8.13` · Compose BOM `2024.09.00`
- **SDK:** `minSdk = 24` · `compileSdk = 36` · `targetSdk = 36` · JVM `11`

---

## Структура проекта

```text
app/src/main/
├── AndroidManifest.xml
├── res/drawable/
│   ├── ic_launcher_background.xml   # Адаптивный фон иконки
│   └── ic_launcher_foreground.xml   # Адаптивный передний план иконки (камин)
└── java/com/nadinee/interactivechristmasfireplace/
    ├── MainActivity.kt
    ├── animation/
    │   ├── CandleAnimation.kt
    │   ├── EmberAnimation.kt
    │   ├── FlameAnimation.kt
    │   ├── SnowAnimation.kt
    │   └── SparkAnimation.kt
    ├── audio/
    │   └── HearthAudioEngine.kt
    ├── data/
    │   ├── FireplacePreferences.kt
    │   └── SettingsRepository.kt
    ├── domain/
    │   ├── FireplaceMode.kt
    │   ├── FireplacePreset.kt
    │   └── FireplaceSettings.kt
    ├── presentation/
    │   ├── components/
    │   │   ├── BottomControlDock.kt
    │   │   ├── CozyDecor.kt
    │   │   ├── FireplaceMantel.kt
    │   │   ├── FireplaceSurround.kt
    │   │   ├── RoomBackground.kt
    │   │   └── WindowScene.kt
    │   ├── fireplace/
    │   │   ├── FireplaceScreen.kt
    │   │   ├── FireplaceState.kt
    │   │   └── FireplaceViewModel.kt
    │   └── settings/
    │       └── SettingsSheet.kt
    └── ui/theme/
        ├── Color.kt
        ├── Theme.kt
        └── Type.kt
```

---

## Запуск

1. Откройте папку проекта в **Android Studio** (совместимо с Narwhal 3 / AGP `8.13.2`).
2. Дождитесь завершения **Gradle Sync**.
3. Запустите конфигурацию `app` на эмуляторе или физическом устройстве с Android 7.0 (`API 24`) и выше.
