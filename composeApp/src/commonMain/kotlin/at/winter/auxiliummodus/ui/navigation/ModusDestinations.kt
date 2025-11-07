package at.winter.auxiliummodus.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class ModusDestinations {
    @Serializable
    data object WelcomeScreen: ModusDestinations()

    @Serializable
    data object ModusHome: ModusDestinations()
}