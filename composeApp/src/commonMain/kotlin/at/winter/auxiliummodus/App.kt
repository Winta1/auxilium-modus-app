package at.winter.auxiliummodus

import androidx.compose.runtime.Composable
import at.winter.auxiliummodus.ui.navigation.NavigationRoot
import at.winter.auxiliummodus.ui.theme.AuxiliumModusTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    AuxiliumModusTheme {
        NavigationRoot()
    }
}
