package at.winter.auxiliummodus.core.data.database

import androidx.room.RoomDatabaseConstructor

expect object ModusDatabaseConstructor: RoomDatabaseConstructor<ModusDatabase> {
    override fun initialize(): ModusDatabase
}