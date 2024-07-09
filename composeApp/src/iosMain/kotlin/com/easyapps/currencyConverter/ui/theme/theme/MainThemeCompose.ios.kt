package com.easyapps.currencyConverter.ui.theme.theme

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.easyapps.currencyConverter.core.ui.isDarkTheme
import com.easyapps.currencyConverter.core.ui.systemUI.SystemUIState
import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor

actual val isDynamicColorAvailable: Boolean = false

@Composable
actual fun MainThemeCompose(
    darkMode: DarkMode,
    themeColor: ThemeColor,
    isDynamicColorEnabled: Boolean,
    content: @Composable (
        systemUIPaddingValues: PaddingValues,
        onSystemUIConfigChanged: (systemUIState: SystemUIState) -> Unit
    ) -> Unit
) {

    var systemUIState by remember {
        mutableStateOf(
            SystemUIState()
        )
    }

    CommonMainThemeCompose(
        isDarkTheme = darkMode.isDarkTheme(),
        themeColor = themeColor,
        dynamicColorScheme = null,
        content = content,
        systemUIState = systemUIState,
        onSystemUIConfigChanged = {
            systemUIState = it
        }
    )

}