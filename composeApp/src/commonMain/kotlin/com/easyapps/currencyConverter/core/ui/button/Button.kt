package com.easyapps.currencyConverter.core.ui.button

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonElevation
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape


// High level overload
@Composable
fun BaseButton(
    modifier: Modifier = Modifier,
    uiState: ButtonUIState,
    onClick: () -> Unit,
    text: String? = null
) {
    BaseButton(
        onClick = onClick,
        modifier = modifier,
        enabled = uiState.enabled,
        isLoading = uiState.isLoading,
        content = {
            Text(
                text = uiState.textTW?.unwrap() ?: text ?: ""
            )
        }
    )
}

// Low level overload
@Composable
fun BaseButton(
    onClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean? = null,
    isLoading: Boolean? = null,
    shape: Shape? = null,
    colors: ButtonColors? = null,
    elevation: ButtonElevation? = null,
    border: BorderStroke? = null,
    contentPadding: PaddingValues? = null,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable RowScope.() -> Unit
) {

    val iOnClick = onClick ?: {}

    val iShape = shape ?: ButtonDefaults.shape

    val iColors = colors ?: ButtonDefaults.buttonColors()

    val iContentPadding = contentPadding ?: ButtonDefaults.ContentPadding

    val iInteractionSource = interactionSource ?: remember { MutableInteractionSource() }

    val iIsLoading = isLoading ?: false

    val iEnabled = enabled ?: !iIsLoading

    val iElevation = elevation ?: ButtonDefaults.buttonElevation()

    Button(
        modifier = modifier,
        onClick = iOnClick,
        enabled = iEnabled,
        shape = iShape,
        colors = iColors,
        contentPadding = iContentPadding,
        border = border,
        interactionSource = iInteractionSource,
        elevation = iElevation,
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