import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import com.easyapps.currencyConverter.di.KoinHelper
import com.easyapps.currencyConverter.ui.root.RootScreen
import com.easyapps.currencyConverter.ui.theme.theme.PlatformMainThemeCompose

@Composable
fun App() {
    val themeRepository = KoinHelper.getThemeRepository()

    // TODO может создать viewModel для приложения?
    PlatformMainThemeCompose(
        darkMode = themeRepository.darkModeStateFlow.collectAsState().value,
        themeColor = themeRepository.themeColorStateFlow.collectAsState().value,
        isDynamicColorEnabled = themeRepository.isDynamicColorEnabledStateFlow.collectAsState().value
    ) { onSystemUIStateChanged ->
        RootScreen(
            onSystemUIStateChanged = onSystemUIStateChanged
        )
    }
}