package com.easyapps.currencyConverter.core.ui.button

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonElevation
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape

// High level overload
@Composable
fun BaseTextButton(
    modifier: Modifier = Modifier,
    uiState: ButtonUIState,
    onClick: (() -> Unit)? = null,
    text: String? = null
) {
    BaseTextButton(
        modifier = modifier,
        onClick = onClick,
        enabled = uiState.enabled,
        isLoading = uiState.isLoading,
        content = {
            Text(text = uiState.textTW?.unwrap() ?: text ?: "")
        }
    )
}

// Low level overload
@Composable
fun BaseTextButton(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    enabled: Boolean? = null,
    shape: Shape? = null,
    colors: ButtonColors? = null,
    contentPadding: PaddingValues? = null,
    border: BorderStroke? = null,
    interactionSource: MutableInteractionSource? = null,
    elevation: ButtonElevation? = null,
    isLoading: Boolean? = null,
    content: @Composable RowScope.() -> Unit
) {

    val iOnClick = onClick ?: {}

    val iShape = shape ?: ButtonDefaults.textShape

    val iColors = colors ?: ButtonDefaults.textButtonColors()

    val iContentPadding = contentPadding ?: ButtonDefaults.TextButtonContentPadding

    val iInteractionSource = interactionSource ?: remember { MutableInteractionSource() }

    val iIsLoading = isLoading ?: false

    val iEnabled = enabled ?: !iIsLoading

    TextButton(
        modifier = modifier,
        onClick = iOnClick,
        enabled = iEnabled,
        shape = iShape,
        colors = iColors,
        contentPadding = iContentPadding,
        border = border,
        interactionSource = iInteractionSource,
        elevation = elevation,
        content = {
            AnimatedContent(
                targetState = iIsLoading
            ) { loading ->
                if (loading) {
                    CircularProgressIndicator()
                } else {
                    content()
                }

            }
        }
    )

}