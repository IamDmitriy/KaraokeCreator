package com.easyapps.currencyConverter.ui.theme.theme

import androidx.compose.runtime.Composable
import com.easyapps.currencyConverter.core.ui.isDarkTheme
import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor
import com.easyapps.currencyConverter.ui.theme.colors.SystemUIControllerMock

actual val isDynamicColorAvailable: Boolean = false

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
        onSchemeSelected = {},
        content = content,
        systemUIController = SystemUIControllerMock // TODO нужно растащить по своим местам
    )

}