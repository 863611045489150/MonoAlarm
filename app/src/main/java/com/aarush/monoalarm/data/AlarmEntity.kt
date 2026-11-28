package com.aarush.monoalarm.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.aarush.monoalarm.R

enum class SoundSource { BUNDLED, SYSTEM, LOCAL_FILE, SILENT }
enum class TtsTriggerMode(val label: String) {
    OFF("Off"),
    ON_RING("On Ring"),
    ON_SNOOZE("On Snooze"),
    BOTH("Ring & Snooze")
}
enum class VibrationPattern(val label: String, val timings: LongArray) {
    PULSE("Pulse", longArrayOf(0, 350, 450, 350, 900)),
    HEARTBEAT("Heartbeat", longArrayOf(0, 180, 140, 260, 850)),
    ESCALATING("Escalating", longArrayOf(0, 150, 300, 300, 300, 550, 600)),
    STEADY("Steady", longArrayOf(0, 600, 400))
}

data class StudioTone(
    val id: String,
    val title: String,
    val mood: String,
    val rawResId: Int
)

object StudioCatalog {
    val tones = listOf(
        StudioTone("stillness", "Stillness", "Gentle Wake", R.raw.stillness),
        StudioTone("morning_mist", "Morning Mist", "Gentle Wake", R.raw.morning_mist),
        StudioTone("celesta_drift", "Celesta Drift", "Gentle Wake", R.raw.celesta_drift),
        StudioTone("zen_pulse", "Zen Pulse", "Gentle Wake", R.raw.zen_pulse),
        StudioTone("monolith", "Monolith", "Crisp Minimal", R.raw.monolith),
        StudioTone("marimba_pulse", "Marimba Pulse", "Crisp Minimal", R.raw.marimba_pulse),
        StudioTone("argon", "Argon", "Crisp Minimal", R.raw.argon),
        StudioTone("carbon", "Carbon", "Deep / Urgent", R.raw.carbon),
        StudioTone("resonance", "Resonance", "Deep / Urgent", R.raw.resonance),
        StudioTone("signal", "Signal", "Deep / Urgent", R.raw.signal)
    )

    fun byId(id: String?): StudioTone = tones.firstOrNull { it.id == id } ?: tones.first()
}

@Entity(tableName = "alarms")
data class AlarmEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val label: String = "Alarm",
    val hour: Int = 6,
    val minute: Int = 30,
    val repeatDaysBitmask: Int = 0b0011111,
    val enabled: Boolean = true,
    val nextTriggerEpochMs: Long = 0L,

    // Audio
    val soundSource: String = SoundSource.BUNDLED.name,
    val soundUri: String = "stillness",
    val cachedLocalPath: String? = null,
    val soundTitle: String = "Stillness",

    // Loop-Back Engine
    val loopCount: Int = 3,
    val ringDurationSec: Int = 45,
    val loopGapSec: Int = 30,
    val crescendoSec: Int = 25,
    val maxVolumePercent: Int = 85,
    val autoSilenceMin: Int = 15,
    val vibrateEnabled: Boolean = true,
    val vibrationPattern: String = VibrationPattern.PULSE.name,
    val holdToDismiss: Boolean = true,

    // Talking Snooze (Zero-Code Plain English)
    val snoozeDurationMin: Int = 10,
    val maxSnoozeCount: Int = 3,
    val snoozeShrinkStepMin: Int = 2,
    val minSnoozeDurationMin: Int = 2,
    val ttsTriggerMode: String = TtsTriggerMode.BOTH.name,
    val ttsAnnounceTime: Boolean = true,
    val ttsReadLabel: Boolean = true,
    val ttsMentionSnoozesLeft: Boolean = true,
    val ttsCustomNote: String = "",
    val ttsPitch: Float = 1.0f,
    val ttsSpeechRate: Float = 1.0f,
    val ttsDuckVolumePercent: Int = 20,

    // Active snooze tracking
    val activeSnoozeCount: Int = 0
)
