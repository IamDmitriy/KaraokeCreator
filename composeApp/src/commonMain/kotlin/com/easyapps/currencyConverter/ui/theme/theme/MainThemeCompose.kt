package com.easyapps.currencyConverter.ui.theme.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.ripple.LocalRippleTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.core.ui.switch
import com.easyapps.currencyConverter.core.ui.systemUI.SystemUIState
import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor
import com.easyapps.currencyConverter.ui.theme.colors.LocalMainColorScheme
import com.easyapps.currencyConverter.ui.theme.colors.colorSchemes.customDarkColorScheme
import com.easyapps.currencyConverter.ui.theme.colors.colorSchemes.customLightColorScheme
import greenDarkScheme
import greenLightScheme

expect val isDynamicColorAvailable: Boolean

@Composable
expect fun MainThemeCompose(
    darkMode: DarkMode = DarkMode.LIGHT,
    themeColor: ThemeColor = ThemeColor.GREEN,
    isDynamicColorEnabled: Boolean = false,
    content: @Composable (
        systemUIPaddingValues: PaddingValues,
        onSystemUIStateChanged: (systemUIState: SystemUIState) -> Unit
    ) -> Unit
)

@Composable
fun CommonMainThemeCompose(
    isDarkTheme: Boolean,
    themeColor: ThemeColor,
    dynamicColorScheme: ColorScheme?,
    systemUIState: SystemUIState,
    onSystemUIConfigChanged: (systemUIState: SystemUIState) -> Unit,
    content: @Composable (
        systemUIPaddingValues: PaddingValues,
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
            Scaffold { paddingValues ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        // При желании можно будет перекрашивать всё отдельно
                        // если поделить бэкграунд пополам
                        // Так же вообще можно закрсить только верхний и нижный падинг
                        // если это будет нужно
                        .background(color = systemUIState.systemUIColor),
                    contentAlignment = Alignment.Center
                ) {
                    content(
                        paddingValues,
                        onSystemUIConfigChanged
                    )
                }
            }
        }
    }
}