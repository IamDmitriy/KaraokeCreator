package com.easyapps.currencyConverter.ui.themeSettings

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MultiChoiceSegmentedButtonRow
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.style.TextAlign
import com.easyapps.currencyConverter.core.di.koinViewModel
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor
import com.easyapps.currencyConverter.ui.components.SpacerHorizontalNormal
import com.easyapps.currencyConverter.ui.components.SpacerHorizontalSmall
import com.easyapps.currencyConverter.ui.theme.SpaceNormal
import com.easyapps.currencyConverter.ui.theme.colors.palette.Yellow
import com.easyapps.currencyConverter.ui.theme.theme.CustomTheme
import currencyconverter.composeapp.generated.resources.Res
import currencyconverter.composeapp.generated.resources.colors
import currencyconverter.composeapp.generated.resources.dark_mode
import currencyconverter.composeapp.generated.resources.dynamics
import currencyconverter.composeapp.generated.resources.ic_brightness
import currencyconverter.composeapp.generated.resources.ic_brightness_dark
import currencyconverter.composeapp.generated.resources.ic_brightness_light
import currencyconverter.composeapp.generated.resources.my_colors
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun ThemeSettingsScreen() {

    val viewModel: ThemeSettingsViewModel = koinViewModel()

    ThemeSettingsScreenContent(
        uiState = viewModel.uiStateFlow.collectAsState().value,
        listener = viewModel
    )

}

@OptIn(ExperimentalResourceApi::class, ExperimentalMaterial3Api::class)
@Composable
fun ThemeSettingsScreenContent(
    uiState: ThemeSettingsUIState,
    listener: ThemeSettingsScreenListener
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(all = SpaceNormal)
    ) {

        Text(
            modifier = Modifier
                .fillMaxWidth(),
            text = stringResource(resource = Res.string.dark_mode),
            style = MaterialTheme.typography.labelLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground
        )

        SpacerHorizontalNormal()

        MultiChoiceSegmentedButtonRow(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            SegmentedButton(
                checked = true,
                enabled = true,
                onCheckedChange = {

                },
                shape = SegmentedButtonDefaults.itemShape(
                    index = 0,
                    count = 3
                ),
                label = {
                    Icon(
                        painter = painterResource(Res.drawable.ic_brightness_light),
                        contentDescription = null
                    )
                }
            )
            SegmentedButton(
                checked = false,
                enabled = true,
                onCheckedChange = {

                },
                shape = SegmentedButtonDefaults.itemShape(
                    index = 1,
                    count = 3
                ),
                label = {
                    Icon(
                        painter = painterResource(Res.drawable.ic_brightness),
                        contentDescription = null
                    )
                }
            )
            SegmentedButton(
                checked = false,
                enabled = false,
                onCheckedChange = {

                },
                shape = SegmentedButtonDefaults.itemShape(
                    index = 2,
                    count = 3
                ),
                label = {
                    Icon(
                        painter = painterResource(Res.drawable.ic_brightness_dark),
                        contentDescription = null
                    )
                }
            )
        }

        SpacerHorizontalNormal()

        Text(
            modifier = Modifier
                .fillMaxWidth(),
            text = stringResource(resource = Res.string.colors),
            style = MaterialTheme.typography.labelLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground
        )

        SpacerHorizontalSmall()

        MultiChoiceSegmentedButtonRow(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            SegmentedButton(
                checked = false,
                enabled = true,
                onCheckedChange = {

                },
                shape = SegmentedButtonDefaults.itemShape(
                    index = 0,
                    count = 2
                ),
                label = {
                    Text(
                        text = stringResource(resource = Res.string.dynamics)
                    )
                }
            )
            SegmentedButton(
                checked = false,
                enabled = false,
                onCheckedChange = {

                },
                shape = SegmentedButtonDefaults.itemShape(
                    index = 1,
                    count = 2
                ),
                label = {
                    Text(
                        text = stringResource(resource = Res.string.my_colors)
                    )
                }
            )
        }

    }

}

@Composable
fun Colors(
    modifier: Modifier = Modifier,
    enabled: Boolean,
    onClicked: (themeColor: ThemeColor) -> Unit
) {

    Column {

        Row {
            ColorItem(
                enabled =
            )
        }

    }

}

@Composable
fun ColorItem(
    modifier: Modifier = Modifier,
    enabled: Boolean,
    onClicked: (themeColor: ThemeColor) -> Unit,
    themeColor: ThemeColor,
    selected: Boolean
) {
    val primaryColor = if (CustomTheme.colors.isDark) {
        themeColor.primaryColorDark
    } else {
        themeColor.primaryColorLight
    }.toEnabledState(enabled = enabled)

    val secondaryColor = if (CustomTheme.colors.isDark) {
        themeColor.secondaryColorDark
    } else {
        themeColor.secondaryColorLight
    }.toEnabledState(enabled = enabled)

    val tertiaryColor = if (CustomTheme.colors.isDark) {
        themeColor.tertiaryColorDark
    } else {
        themeColor.tertiaryColorLight
    }.toEnabledState(enabled = enabled)

    val selectorColor = Yellow

    val infiniteTransition = rememberInfiniteTransition()
    val borderWidth by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = if (selected) 8f else 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        )
    )
    androidx.compose.foundation.Canvas(
        modifier = modifier.clickable { onClicked(themeColor) }
    ) {
        val radius = size.minDimension / 2
        val center = Offset(x = size.width / 2, y = size.height / 2)

        // Рисуем верхний сегмент (180 градусов)
        drawArc(
            color = primaryColor,
            startAngle = -180f,
            sweepAngle = 180f,
            useCenter = true,
            topLeft = Offset(center.x - radius, center.y - radius),
            size = Size(radius * 2, radius * 2)
        )

        // Рисуем левый нижний сегмент (90 градусов)
        drawArc(
            color = secondaryColor,
            startAngle = 180f,
            sweepAngle = 90f,
            useCenter = true,
            topLeft = Offset(center.x - radius, center.y - radius),
            size = Size(radius * 2, radius * 2)
        )

        // Рисуем правый нижний сегмент (90 градусов)
        drawArc(
            color = tertiaryColor,
            startAngle = 90f,
            sweepAngle = 90f,
            useCenter = true,
            topLeft = Offset(center.x - radius, center.y - radius),
            size = Size(radius * 2, radius * 2)
        )

        // Рисуем анимированную рамку, если элемент выбран
        if (selected) {
            drawCircle(
                color = selectorColor,
                radius = radius + borderWidth,
                center = center,
                style = Stroke(width = borderWidth)
            )
        }
    }
}

fun Color.toEnabledState(enabled: Boolean): Color {
    return if (enabled) {
        this
    } else {
        this.copy(alpha = 0.38f) // TODO вынести куда нибудь в CustomTheme напрример
    }

}



