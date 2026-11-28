<p align="center">
  <img src="assets/banner.png" alt="MonoAlarm Banner" width="100%" />
</p>

<h1 align="center">MonoAlarm</h1>

<p align="center">
  <strong>Flagship monochromatic Android alarm clock with snap-scrolling Rotary Time Wheel, Loop-Back intervals, Talking Snooze (TTS), and 10 studio minimalist tones.</strong><br/>
  Zero ads &middot; Zero analytics &middot; Offline-first &middot; Built with Kotlin &amp; Jetpack Compose
</p>

---

## Screenshots

| Home (OLED Dark) | Home (iOS Light) | Rotary Wheel & Loop/TTS | Grouped Sounds | Lockscreen Ringing | Developer Tab |
| :---: | :---: | :---: | :---: | :---: | :---: |
| <img src="assets/screenshots/home_dark.png" alt="MonoAlarm Home OLED Dark" width="150" /> | <img src="assets/screenshots/home_light.png" alt="MonoAlarm Home Light" width="150" /> | <img src="assets/screenshots/editor_loop_tts.png" alt="MonoAlarm Rotary Wheel Editor" width="150" /> | <img src="assets/screenshots/sounds_grouped.png" alt="MonoAlarm Grouped Sounds" width="150" /> | <img src="assets/screenshots/ringing_dark.png" alt="MonoAlarm Lockscreen Ringing" width="150" /> | <img src="assets/screenshots/developer_tab.png" alt="MonoAlarm Developer Tab Aarush Gupta" width="150" /> |

---

## Key Features

- **Modern Apple HIG Monochrome UI:** True OLED dark ladder (`#000000` → `#1C1C1E` → `#2C2C2E`) and iOS grouped-table light mode (`#F2F2F7` canvas + `#FFFFFF` inset cards), `0.5dp` translucent hairlines, floating monochrome capsule tab bar, custom spring-animated iOS switches, `tnum` tabular numerals, and zero emojis.
- **Tactile Rotary Time Wheel:** Infinite snap-scrolling hour and minute wheels with center hairline selection band, optical distance fade, and subtle haptic tick feedback.
- **Three-Tier Audio System:**
  - **10 Studio Minimalist OGG Tones** bundled in `res/raw/` (normalized `-14.5 LUFS`, mono 44.1 kHz, under 180 KB total), mood-grouped with animated monochrome audio-level pulse bars.
  - **Native System Alarm Tones** enumerated via `RingtoneManager.TYPE_ALARM`.
  - **Local MP3 / OGG / WAV Picker** (`ACTION_OPEN_DOCUMENT`) automatically SHA-256 cached into device-protected storage for Direct Boot safety.
- **Granular Loop-Back Engine:** Configure loop count (`1x` to infinite), ring duration (`10s–180s`), **loop-back wait gap** (`0s–300s`), logarithmic `-40 dB → 0 dB` volume crescendo, max volume ceiling, auto-silence safety cap, and 4 haptic waveforms (`Pulse`, `Heartbeat`, `Escalating`, `Steady`).
- **Talking Snooze (TTS):** Speaks time, label, and remaining snoozes on ring, on every snooze, or both (`AudioAttributes.USAGE_ALARM`), automatically ducking ringtone volume while speaking. Includes shrinking snooze steps, floor cap, pitch/speed controls, simple one-tap voice toggles (time, alarm name, snoozes left), an optional plain-English spoken reminder, and a live **Listen** preview (zero template code).
- **Android 14–16 Zero-Miss Reliability:** Uses `AlarmManager.setAlarmClock()`, `FOREGROUND_SERVICE_SYSTEM_EXEMPTED`, `USE_FULL_SCREEN_INTENT`, Direct Boot Room database, `TTS_SERVICE` manifest visibility, and `BootReceiver` active-snooze preservation.
- **Developer Tab (Aarush Gupta):** Dedicated tab with monogram identity, live `ON_RESUME` permission health pills, Direct Boot cache readout, and an interactive **Test Talking Snooze (TTS)** button.

---

## Building & GitHub Actions CI

### Local Build
```bash
./gradlew testDebugUnitTest assembleDebug
```

### Automated GitHub Actions APK Build
Push this repository to GitHub (`main` branch) or trigger **Actions -> Android CI Build -> Run workflow**. The workflow (`.github/workflows/android-build.yml`) runs all unit tests and uploads `MonoAlarm-debug-apk` and `MonoAlarm-release-unsigned-apk`.

---

## Developer & License

Created and engineered by **Aarush Gupta** (`com.aarush.monoalarm`).  
Released under the [MIT License](LICENSE).
