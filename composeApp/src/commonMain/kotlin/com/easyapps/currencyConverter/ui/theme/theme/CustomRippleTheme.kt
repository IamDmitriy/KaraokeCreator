package com.easyapps.currencyConverter.ui.theme.theme

import androidx.compose.material.ripple.RippleAlpha
import androidx.compose.material.ripple.RippleTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

data class CustomRippleTheme(
    private val color: Color
) : RippleTheme {

    @Composable
    override fun defaultColor() = color

    @Composable
    override fun rippleAlpha(): RippleAlpha = RippleAlpha(
        pressedAlpha = 0.5f,
        focusedAlpha = 0.5f,
        draggedAlpha = 0.2f,
        hoveredAlpha = 0.5f
    )
}