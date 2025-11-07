package at.winter.auxiliummodus.core.data.database

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import at.winter.auxiliummodus.metronome.database.dao.MetronomeSettingDao
import at.winter.auxiliummodus.metronome.database.models.MetronomeSetting

@ConstructedBy(ModusDatabaseConstructor::class)
@Database(
    entities = [MetronomeSetting::class],
    version = 1
)
//@TypeConverters(
//    StringListTypeConverter::class
//)
abstract class ModusDatabase: RoomDatabase() {
    abstract fun metronomeSettingsDao(): MetronomeSettingDao

    companion object {
        const val DB_NAME = "modusDatabase.db"
    }
}