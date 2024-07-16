package com.easyapps.currencyConverter.ui.theme.theme

import androidx.compose.material.ripple.LocalRippleTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.easyapps.currencyConverter.core.ui.switch
import com.easyapps.currencyConverter.core.ui.systemUI.SystemUIState
import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor
import com.easyapps.currencyConverter.ui.theme.colors.LocalMainColorScheme
import com.easyapps.currencyConverter.ui.theme.colors.colorSchemes.customDarkColorScheme
import com.easyapps.currencyConverter.ui.theme.colors.colorSchemes.customLightColorScheme
import greenDarkScheme
import greenLightScheme

expect val isDynamicColorAvailablePlatform: Boolean

@Composable
expect fun PlatformMainThemeCompose(
    darkMode: DarkMode = DarkMode.LIGHT,
    themeColor: ThemeColor = ThemeColor.GREEN,
    isDynamicColorEnabled: Boolean = false,
    content: @Composable (
        onSystemUIStateChanged: (systemUIState: SystemUIState) -> Unit
    ) -> Unit
)

@Composable
fun CommonMainThemeCompose(
    isDarkTheme: Boolean,
    themeColor: ThemeColor,
    dynamicColorScheme: ColorScheme?,
    onSystemUIConfigChanged: (systemUIState: SystemUIState) -> Unit,
    content: @Composable (
        onSystemUIConfigChanged: (systemUIState: SystemUIState) -> Unit
    ) -> Unit
) {
    val lightColorScheme = dynamicColorScheme
        ?: when (themeColor) {
            ThemeColor.RED -> greenLightScheme
            ThemeColor.ORANGE -> greenLightScheme
            ThemeColor.YELLOW -> greenLightScheme
            ThemeColor.GREEN -> greenLightScheme
            ThemeColor.LIGHT_BLUE -> greenLightScheme
            ThemeColor.BLUE -> greenLightScheme
            ThemeColor.PURPLE -> greenLightScheme
        }

    val darkColorScheme = dynamicColorScheme ?: when (themeColor) {
        ThemeColor.RED -> greenDarkScheme
        ThemeColor.ORANGE -> greenDarkScheme
        ThemeColor.YELLOW -> greenDarkScheme
        ThemeColor.GREEN -> greenDarkScheme
        ThemeColor.LIGHT_BLUE -> greenDarkScheme
        ThemeColor.BLUE -> greenDarkScheme
        ThemeColor.PURPLE -> greenDarkScheme
    }

    val customColorScheme =
        (if (isDarkTheme) customDarkColorScheme else customLightColorScheme).switch()
    val materialColorScheme = (if (isDarkTheme) lightColorScheme else darkColorScheme).switch()

    MaterialTheme(colorScheme = materialColorScheme) {
        CompositionLocalProvider(
            LocalRippleTheme provides CustomRippleTheme(color = customColorScheme.ripple),
            LocalMainColorScheme provides customColorScheme
        ) {
            content(
                onSystemUIConfigChanged
            )
        }
    }
}