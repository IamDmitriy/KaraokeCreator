package com.easyapps.currencyConverter.ui.theme.theme

import android.graphics.Color
import android.os.Build
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.easyapps.currencyConverter.core.ui.isDarkTheme
import com.easyapps.currencyConverter.core.ui.systemUI.SystemUIState
import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor

actual val isDynamicColorAvailable: Boolean = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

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

    val isDarkTheme = darkMode.isDarkTheme()

    val dynamicColorScheme =
        if (isDynamicColorEnabled && isDynamicColorAvailable && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val context = LocalContext.current
            if (darkMode.isDarkTheme()) dynamicDarkColorScheme(context) else dynamicLightColorScheme(
                context
            )
        } else null

    var systemUIState by remember {
        mutableStateOf(
            SystemUIState(
                systemUIColor = androidx.compose.ui.graphics.Color.Transparent,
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
        systemUIState = systemUIState,
        onSystemUIConfigChanged = {
            systemUIState = it
        },
        content = content
    )

}
