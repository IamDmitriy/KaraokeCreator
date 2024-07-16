package com.easyapps.currencyConverter.ui.theme.theme

import androidx.compose.runtime.Composable
import com.easyapps.currencyConverter.core.ui.isDarkTheme
import com.easyapps.currencyConverter.core.ui.systemUI.SystemUIState
import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor

actual val isDynamicColorAvailablePlatform: Boolean = false

@Composable
actual fun PlatformMainThemeCompose(
    darkMode: DarkMode,
    themeColor: ThemeColor,
    isDynamicColorEnabled: Boolean,
    content: @Composable (
        onSystemUIConfigChanged: (systemUIState: SystemUIState) -> Unit
    ) -> Unit
) {
    CommonMainThemeCompose(
        isDarkTheme = darkMode.isDarkTheme(),
        themeColor = themeColor,
        dynamicColorScheme = null,
        content = content,
        onSystemUIConfigChanged = { }
    )

}