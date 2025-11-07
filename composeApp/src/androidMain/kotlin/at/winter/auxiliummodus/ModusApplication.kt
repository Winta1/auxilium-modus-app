package at.winter.auxiliummodus

import android.app.Application
import at.winter.auxiliummodus.core.di.initKoin
import org.koin.android.ext.koin.androidContext

class ModusApplication: Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@ModusApplication)
        }
    }
}