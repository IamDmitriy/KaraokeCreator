import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.core.ui.isDarkTheme
import com.easyapps.currencyConverter.di.KoinHelper
import com.easyapps.currencyConverter.model.THEME_DEBUG_TAG
import com.easyapps.currencyConverter.ui.root.RootScreen
import com.easyapps.currencyConverter.ui.theme.theme.PlatformMainThemeCompose

@Composable
fun App() {
    val themeRepository = KoinHelper.getThemeRepository()

    val darkMode by themeRepository.darkModeStateFlow.collectAsState()
    val themeColor by themeRepository.themeColorStateFlow.collectAsState()
    val isDynamicColor by themeRepository.isDynamicColorEnabledStateFlow.collectAsState()
    log(
        """
        App
        darkMode = $darkMode
        themeColor = $themeColor
        isDynamicColor = $isDynamicColor
    """.trimIndent(), THEME_DEBUG_TAG
    )

    val isDarkTheme = darkMode.isDarkTheme()

    LaunchedEffect(isDarkTheme) {
        themeRepository.isRealDarkTheme = isDarkTheme
    }

    PlatformMainThemeCompose(
        darkMode = darkMode,
        themeColor = themeColor,
        isDynamicColorEnabled = isDynamicColor
    ) { onSystemUIStateChanged ->
        RootScreen(
            onSystemUIStateChanged = onSystemUIStateChanged
        )
    }
}