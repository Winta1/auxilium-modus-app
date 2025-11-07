package at.winter.auxiliummodus.metronome.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import at.winter.auxiliummodus.metronome.database.models.MetronomeSetting
import kotlinx.coroutines.flow.Flow

@Dao
interface MetronomeSettingDao{

    @Upsert
    suspend fun upsert(setting: List<MetronomeSetting>)
    @Upsert
    suspend fun upsert(setting: MetronomeSetting)

    @Delete
    suspend fun delete(setting: MetronomeSetting)
    @Delete
    suspend fun delete(setting: List<MetronomeSetting>)

    @Query("SELECT * FROM METRONOMESETTING")
    fun getAllFlow(): Flow<List<MetronomeSetting>>
    @Query("SELECT * FROM METRONOMESETTING")
    suspend fun getAll(): List<MetronomeSetting>
}
