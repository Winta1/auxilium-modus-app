package at.winter.auxiliummodus.core.data.database

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import at.winter.auxiliummodus.core.data.database.ModusDatabase

actual class DatabaseFactory(
    private val context: Context
) {
    actual fun create(): RoomDatabase.Builder<ModusDatabase> {
        val appContext = context.applicationContext
        val dbFile = appContext.getDatabasePath("database.db")
        return Room.databaseBuilder<ModusDatabase>(
            context = appContext,
            name = dbFile.absolutePath
        )
    }
}