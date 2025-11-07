package at.winter.auxiliummodus.metronome.di

import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import at.winter.auxiliummodus.core.data.database.DatabaseFactory
import at.winter.auxiliummodus.core.data.database.ModusDatabase
import org.koin.core.module.Module
import org.koin.dsl.module

expect val platformMetronomeModule: Module

val sharedMetronomeModule = module {
//    single { HttpClientFactory.create(get()) }
    single {
        val tmpDbBuilder = get<DatabaseFactory>().create()
//        tmpDbBuilder.addMigrations()
        tmpDbBuilder.setDriver(BundledSQLiteDriver())
            .build()
    }
    single { get<ModusDatabase>().metronomeSettingsDao() }

//    singleOf(::SomeRepositoryImpl).bind<SomeRepositoryIf>()
//    viewModelOf(::SomeViewModel)
}