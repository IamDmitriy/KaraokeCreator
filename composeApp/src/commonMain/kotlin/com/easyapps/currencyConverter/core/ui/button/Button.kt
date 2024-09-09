package com.easyapps.currencyConverter.core.ui.button

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonElevation
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import com.example.olimpclubs.core.ui.theme.ButtonHeight
import com.example.olimpclubs.core.ui.theme.DisabledAlpha
import com.example.olimpclubs.core.ui.theme.SpaceNormal
import com.example.olimpclubs.core.ui.theme.theme.AppTheme


// High level overload
@Composable
fun BaseButton(
    modifier: Modifier = Modifier,
    uiState: ButtonUIState,
    onClick: () -> Unit,
    text: String? = null
) {
    BaseButton(
        modifier = modifier,
        isLoading = uiState.isLoading,
        enabled = uiState.enabled,
        onClick = onClick,
        text = uiState.textTW?.unwrap() ?: text ?: "",
        style = uiState.buttonStyle ?: style
    )
}

@Composable
fun RowScope.ButtonContentWithLoader(
    content: @Composable RowScope.() -> Unit
) {

}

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

    val iEnabled = enabled ?: true

    val iShape = shape ?: ButtonDefaults.textShape

    val iColors = colors ?: ButtonDefaults.textButtonColors()

    val iContentPadding = contentPadding ?: ButtonDefaults.TextButtonContentPadding

    val iInteractionSource = interactionSource ?: remember { MutableInteractionSource() }

    val iIsLoading = isLoading ?: false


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

                } else {
                    content()
                }

            }
        }
    )

}

// Low level overload
@Composable
fun BaseButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    text: String? = null,
    isLoading: Boolean? = null,
    enabled: Boolean? = null,
    content: (@Composable () -> Unit)? = null,
    leftIcons: (@Composable RowScope.() -> Unit)? = null,
    rightIcons: (@Composable RowScope.() -> Unit)? = null
) {

    val iIsLoading = isLoading ?: false

    val iEnabled = enabled ?: !iIsLoading

    val iText = text ?: ""

    val containerColor by animateColorAsState(
        label = "",
        targetValue = iStyle.getContainerColor()
    )

    val contentColor by animateColorAsState(
        label = "",
        targetValue = iStyle.getContentColor()
    )

    val iBorderColor = style?.getBorderColor()?.let {
        if (iEnabled) it else it.copy(alpha = DisabledAlpha)
    }

    val iContent = content ?: {
        AnimatedContent(
            targetState = iIsLoading,
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            label = "Action button content animation",
            contentAlignment = Alignment.Center
        ) { loading ->
            if (loading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = contentColor.copy(alpha = .7f),
                    strokeWidth = 2.5.dp
                )
            } else {
                Row {
                    leftIcons?.invoke(this)

                    Text(
                        text = iText,
                        style = AppTheme.typography.b1Medium
                    )

                    rightIcons?.invoke(this)
                }
            }
        }
    }

    Button(
        onClick = onClick,
        modifier = modifier
            .height(ButtonHeight),
        contentPadding = PaddingValues(
            horizontal = SpaceNormal
        ),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            disabledContainerColor = if (containerColor != Color.Transparent)
                containerColor.copy(alpha = DisabledAlpha)
            else
                containerColor,
            contentColor = contentColor,
            disabledContentColor = contentColor.copy(alpha = DisabledAlpha)
        ),
        enabled = iEnabled,
        border = iBorderColor?.let {
            BorderStroke(
                width = 1.dp,
                color = it
            )
        }
    ) {
        iContent()
    }
}