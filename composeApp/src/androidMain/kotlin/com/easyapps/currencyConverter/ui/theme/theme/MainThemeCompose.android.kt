package com.easyapps.currencyConverter.ui.theme.theme

import android.graphics.Color
import android.os.Build
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.core.ui.isDarkTheme
import com.easyapps.currencyConverter.core.ui.systemUI.SystemUIState
import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor
import com.easyapps.currencyConverter.model.THEME_DEBUG_TAG

actual val isDynamicColorAvailablePlatform: Boolean = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

@Composable
actual fun PlatformMainThemeCompose(
    darkMode: DarkMode,
    themeColor: ThemeColor,
    isDynamicColorEnabled: Boolean,
    content: @Composable (
        onSystemUIConfigChanged: (systemUIState: SystemUIState) -> Unit
    ) -> Unit
) {

    val isDarkTheme = darkMode.isDarkTheme()
    LaunchedEffect(isDarkTheme) {
        log("isDarkTheme = $isDarkTheme", THEME_DEBUG_TAG)
    }

    val dynamicColorScheme = if (
        isDynamicColorEnabled
        && isDynamicColorAvailablePlatform
        && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
    ) {
        val context = LocalContext.current
        if (darkMode.isDarkTheme()) {
            dynamicDarkColorScheme(context)
        } else {
            dynamicLightColorScheme(context)
        }
    } else null

    var systemUIState by remember {
        mutableStateOf(
            SystemUIState(
                isLightContent = !isDarkTheme
            )
        )
    }

    val context = LocalContext.current as? ComponentActivity ?: return
    LaunchedEffect(systemUIState) {
        val systemBarStyle = if (systemUIState.isLightContent) {
            SystemBarStyle.dark(
                scrim = Color.TRANSPARENT
            )
        } else {
            SystemBarStyle.light(
                scrim = Color.TRANSPARENT,
                darkScrim = Color.TRANSPARENT
            )
        }

        context.enableEdgeToEdge(
            statusBarStyle = systemBarStyle,
            navigationBarStyle = systemBarStyle
        )
    }

    CommonMainThemeCompose(
        isDarkTheme = isDarkTheme,
        themeColor = themeColor,
        dynamicColorScheme = dynamicColorScheme,
        onSystemUIConfigChanged = {
            systemUIState = it
        },
        content = content
    )

}
