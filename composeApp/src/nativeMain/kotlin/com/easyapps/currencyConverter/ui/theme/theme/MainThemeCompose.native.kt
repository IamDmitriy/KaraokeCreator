package com.easyapps.currencyConverter.ui.theme.theme

import androidx.compose.runtime.Composable
import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor

@Composable
actual fun MainThemeCompose(
    darkMode: DarkMode,
    themeColor: ThemeColor,
    isDynamicColorEnabled: Boolean,
    content: @Composable () -> Unit
) {
    CommonMainThemeCompose(
        isDarkTheme = darkMode.isDarkTheme(),
        themeColor = themeColor,
        dynamicColorScheme = null,
        content = content
    )
}

actual val isDynamicColorAvailable: Boolean = false