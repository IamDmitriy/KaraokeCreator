package com.easyapps.currencyConverter.ui.theme.theme

import androidx.compose.material3.Shapes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import com.easyapps.currencyConverter.ui.theme.colors.LocalMainColorScheme
import com.easyapps.currencyConverter.ui.theme.colors.model.CustomColorScheme
import com.easyapps.currencyConverter.ui.theme.mainShapes
import com.easyapps.currencyConverter.ui.theme.typography.mainTypography
import com.easyapps.currencyConverter.ui.theme.typography.model.MainTypography

object CustomTheme {

    val colors: CustomColorScheme
        @Composable
        @ReadOnlyComposable
        get() = LocalMainColorScheme.current

    val typography: MainTypography = mainTypography

    val shapes: Shapes = mainShapes


}