package com.easyapps.currencyConverter.ui.theme.theme

import android.graphics.Color
import android.os.Build
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import com.easyapps.currencyConverter.core.ui.isDarkTheme
import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor
import com.easyapps.currencyConverter.ui.splash.SystemUIConfig
import com.easyapps.currencyConverter.ui.theme.colors.SystemUIController

actual val isDynamicColorAvailable: Boolean = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

@Composable
actual fun MainThemeCompose(
    darkMode: DarkMode,
    themeColor: ThemeColor,
    isDynamicColorEnabled: Boolean,
    content: @Composable () -> Unit
) {

    val isDarkTheme = darkMode.isDarkTheme()

    val dynamicColorScheme =
        if (isDynamicColorEnabled && isDynamicColorAvailable && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val context = LocalContext.current
            if (darkMode.isDarkTheme()) dynamicDarkColorScheme(context) else dynamicLightColorScheme(
                context
            )
        } else null

    var colorScheme: ColorScheme? by remember {
        mutableStateOf(null)
    }

    CommonMainThemeCompose(
        isDarkTheme = isDarkTheme,
        themeColor = themeColor,
        dynamicColorScheme = dynamicColorScheme,
        onSchemeSelected = {
            colorScheme = it
        },
        systemUIController = AndroidSystemUIController,
        content = content
    )

}

object AndroidSystemUIController : SystemUIController {

    @Composable
    override fun setSystemUIConfig(systemUIConfig: SystemUIConfig) {
        val context = LocalContext.current as? ComponentActivity ?: return

        val isLightContent = systemUIConfig.isLightContent

        context.enableEdgeToEdge(
            statusBarStyle = if (isLightContent) {
                SystemBarStyle.dark(
                    scrim = systemUIConfig.statusBarColor.toArgb()
                )
            } else {
                SystemBarStyle.light(
                    scrim = systemUIConfig.statusBarColor.toArgb(),
                    darkScrim = systemUIConfig.statusBarColor.toArgb()
                )
            },
            navigationBarStyle = if (isLightContent) {
                SystemBarStyle.dark(systemUIConfig.navigationBarColor.toArgb())
            } else {
                SystemBarStyle.light(
                    scrim = systemUIConfig.navigationBarColor.toArgb(),
                    darkScrim = Color.TRANSPARENT
                )
            }
        )
    }

}
