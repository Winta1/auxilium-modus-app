package at.winter.auxiliummodus.metronome.database.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class MetronomeSetting(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val bpm: Int,
    val instrumentType: Type
) {
    enum class Type {
        Standard,
        Drums,
        Claves
    }
}