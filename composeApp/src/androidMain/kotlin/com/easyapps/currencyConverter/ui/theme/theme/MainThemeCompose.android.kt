package com.easyapps.currencyConverter.ui.theme.theme

import android.app.Activity
import android.os.Build
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor

val isDynamicColorAvailable: Boolean = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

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

    /*    val view = LocalView.current
        if (!view.isInEditMode) {
            SideEffect {
                val window = (view.context as Activity).window
                window.statusBarColor = colorScheme.primary.toArgb()
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = darkTheme
            }
        }*/

    var colorScheme: ColorScheme? by remember {
        mutableStateOf(null)
    }

    val view = LocalView.current
    LaunchedEffect(colorScheme) {
        if (view.isInEditMode) return@LaunchedEffect
        val cs = colorScheme ?: return@LaunchedEffect
        val window = (view.context as Activity).window
        window.statusBarColor = cs.primary.toArgb()
        WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = isDarkTheme
    }

    CommonMainThemeCompose(
        isDarkTheme = isDarkTheme,
        themeColor = themeColor,
        dynamicColorScheme = dynamicColorScheme,
        onSchemeSelected = {
            colorScheme = it
        },
        content = content,
    )

}