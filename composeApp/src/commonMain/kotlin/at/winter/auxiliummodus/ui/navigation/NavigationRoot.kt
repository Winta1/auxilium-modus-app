package at.winter.auxiliummodus.ui.navigation

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import at.winter.auxiliummodus.ui.theme.AuxiliumModusTheme
import at.winter.musictranspose.metronome.data.homeScreen.MetronomeScreenState
import at.winter.musictranspose.metronome.ui.homeScreen.HomeScreen
import at.winter.musictranspose.metronome.ui.welcomeScreen.WelcomeScreen
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun NavigationRoot() {
    val navHost = rememberNavController()
    NavHost(
        navHost,
        startDestination = ModusDestinations.WelcomeScreen
    ) {
        composable<ModusDestinations.WelcomeScreen> {
            WelcomeScreen {
                navHost.navigate(ModusDestinations.ModusHome)
            }
        }

        composable<ModusDestinations.ModusHome> {
            val state = MetronomeScreenState()

            HomeScreen(state)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    AuxiliumModusTheme(darkTheme = true) {
        WelcomeScreen {}
    }
}