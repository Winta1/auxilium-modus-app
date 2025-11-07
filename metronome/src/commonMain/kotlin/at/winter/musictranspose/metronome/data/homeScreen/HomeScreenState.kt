package at.winter.musictranspose.metronome.data.homeScreen

import androidx.compose.runtime.Immutable
import kotlinx.serialization.Serializable

@Immutable
data class MetronomeScreenState(
    val bpm: Int = 100,
    val isRunning: Boolean = false,
    val beatCnt: Int = 4
)

@Serializable
sealed class MetronomeScreenEvent {
    data object OnStartButtonPressed: MetronomeScreenEvent()
}

@Serializable
sealed class MetronomeScreenEffect

interface MetronomeScreenViewmodel {
    fun onEvent(event: MetronomeScreenEvent)
    fun sendEffect(effect: MetronomeScreenEffect)
}