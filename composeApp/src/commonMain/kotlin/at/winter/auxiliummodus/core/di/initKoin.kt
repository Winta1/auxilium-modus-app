package at.winter.auxiliummodus.core.di

import at.winter.auxiliummodus.metronome.di.platformMetronomeModule
import at.winter.auxiliummodus.metronome.di.sharedMetronomeModule
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(sharedMetronomeModule, platformMetronomeModule)
    }
}