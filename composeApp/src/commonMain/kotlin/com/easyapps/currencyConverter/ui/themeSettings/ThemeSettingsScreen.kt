package com.easyapps.currencyConverter.ui.themeSettings

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MultiChoiceSegmentedButtonRow
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.easyapps.currencyConverter.core.di.koinViewModel
import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor
import com.easyapps.currencyConverter.ui.components.SpacerHorizontalNormal
import com.easyapps.currencyConverter.ui.components.SpacerHorizontalSmall
import com.easyapps.currencyConverter.ui.theme.SpaceNormal
import com.easyapps.currencyConverter.ui.theme.SpaceSmall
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ThemeSettingsScreen(
    scrollBehavior: TopAppBarScrollBehavior
) {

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
            .padding(horizontal = SpaceNormal)
            .verticalScroll(state = rememberScrollState())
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
                checked = uiState.darkMode == DarkMode.LIGHT,
                onCheckedChange = {
                    listener.selectDarkMode(darkMode = DarkMode.LIGHT)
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
                checked = uiState.darkMode == DarkMode.SYSTEM,
                enabled = true, // Некорректные цвета на при состоянии enabled = false
                onCheckedChange = {
                    listener.selectDarkMode(darkMode = DarkMode.SYSTEM)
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
                checked = uiState.darkMode == DarkMode.DARK,
                enabled = false,
                onCheckedChange = {
                    listener.selectDarkMode(darkMode = DarkMode.DARK)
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

        if (uiState.isDynamicColorAvailable) {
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
                    checked = uiState.isDynamicColor,
                    enabled = true,
                    onCheckedChange = {
                        listener.selectDynamicColor(isDynamicColor = true)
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
                    checked = !uiState.isDynamicColor,
                    enabled = true,
                    onCheckedChange = {
                        listener.selectDynamicColor(isDynamicColor = false)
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

            SpacerHorizontalNormal()
        }

        Text(
            modifier = Modifier
                .fillMaxWidth(),
            text = stringResource(resource = Res.string.my_colors),
            style = MaterialTheme.typography.labelLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground
        )

        SpacerHorizontalNormal()

        ThemePalette(
            modifier = Modifier
                .fillMaxWidth(),
            enabled = true,
            onClicked = {
                // TODO не забудь выключить динамик калор при клике
                listener.selectThemeColor(themeColor = it)
            },
            selectedThemeColor = uiState.themeColor
        )
    }

}

@Composable
fun ThemePalette(
    modifier: Modifier = Modifier,
    enabled: Boolean,
    onClicked: (themeColor: ThemeColor) -> Unit,
    selectedThemeColor: ThemeColor
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier,
            horizontalArrangement = Arrangement.spacedBy(space = SpaceSmall)
        ) {
            ColorItem(
                enabled = enabled,
                selected = selectedThemeColor == ThemeColor.RED,
                onClicked = onClicked,
                themeColor = ThemeColor.RED
            )

            ColorItem(
                enabled = enabled,
                selected = selectedThemeColor == ThemeColor.ORANGE,
                onClicked = onClicked,
                themeColor = ThemeColor.ORANGE
            )

            ColorItem(
                enabled = enabled,
                selected = selectedThemeColor == ThemeColor.YELLOW,
                onClicked = onClicked,
                themeColor = ThemeColor.YELLOW
            )

            ColorItem(
                enabled = enabled,
                selected = selectedThemeColor == ThemeColor.GREEN,
                onClicked = onClicked,
                themeColor = ThemeColor.GREEN
            )
        }

        SpacerHorizontalNormal()

        Row(
            modifier = Modifier,
            horizontalArrangement = Arrangement.spacedBy(space = SpaceSmall)
        ) {
            ColorItem(
                enabled = enabled,
                selected = selectedThemeColor == ThemeColor.LIGHT_BLUE,
                onClicked = onClicked,
                themeColor = ThemeColor.LIGHT_BLUE
            )
            ColorItem(
                enabled = enabled,
                selected = selectedThemeColor == ThemeColor.BLUE,
                onClicked = onClicked,
                themeColor = ThemeColor.BLUE
            )
            ColorItem(
                enabled = enabled,
                selected = selectedThemeColor == ThemeColor.PURPLE,
                onClicked = onClicked,
                themeColor = ThemeColor.PURPLE
            )
        }
    }
}

@Composable
fun ColorItem(
    modifier: Modifier = Modifier,
    enabled: Boolean,
    selected: Boolean,
    onClicked: (themeColor: ThemeColor) -> Unit,
    themeColor: ThemeColor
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
        .toEnabledState(enabled = enabled)

    val borderWidth by animateDpAsState(
        targetValue = if (selected) 4.dp else 0.dp
    )

    Canvas(
        modifier = modifier
            .size(48.dp)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                enabled = enabled,
                onClick = { onClicked(themeColor) }
            )
    ) {
        val radius = size.minDimension / 2
        val center = Offset(x = size.width / 2, y = size.height / 2)

        drawArc(
            color = primaryColor,
            startAngle = 180f,
            sweepAngle = 180f,
            useCenter = true,
            topLeft = Offset(center.x - radius, center.y - radius),
            size = Size(radius * 2, radius * 2)
        )

        drawArc(
            color = secondaryColor,
            startAngle = 90f,
            sweepAngle = 90f,
            useCenter = true,
            topLeft = Offset(center.x - radius, center.y - radius),
            size = Size(radius * 2, radius * 2)
        )

        drawArc(
            color = tertiaryColor,
            startAngle = 0f,
            sweepAngle = 90f,
            useCenter = true,
            topLeft = Offset(center.x - radius, center.y - radius),
            size = Size(radius * 2, radius * 2)
        )

        val borderWidthPx = borderWidth.toPx()
        if (borderWidthPx != 0f) {
            // Если не делать костылик, то проглядывает небольшая жёлтая полоска
            drawCircle(
                color = selectorColor,
                radius = radius,
                center = center,
                style = Stroke(width = borderWidthPx)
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



