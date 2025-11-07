package at.winter.auxiliummodus

import androidx.compose.ui.window.ComposeUIViewController
import at.winter.auxiliummodus.core.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) {
    App()
}