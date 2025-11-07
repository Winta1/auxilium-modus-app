@file:OptIn(ExperimentalForeignApi::class)

package at.winter.auxiliummodus.core.data.database

import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSUserDomainMask

actual class DatabaseFactory {
    actual fun create(): RoomDatabase.Builder<ModusDatabase> {
        val dbFile = documentDirectory() + "/${ModusDatabase.DB_NAME}"
        return Room.databaseBuilder<ModusDatabase>(
            name = dbFile
        )
    }

    fun documentDirectory(): String {
        val documentDirectory = NSFileManager.defaultManager.URLForDirectory(
            directory = NSDocumentDirectory,
            inDomain = NSUserDomainMask,
            appropriateForURL = null,
            create = false,
            error = null,
        )
        return requireNotNull(documentDirectory?.path)
    }
}