package com.easyapps.currencyConverter.data.repository.theme.models

import androidx.compose.ui.graphics.Color
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenPrimaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenPrimaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSecondaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSecondaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenTertiaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenTertiaryLight

enum class ThemeColor(
    val primaryColorLight: Color,
    val secondaryColorLight: Color,
    val tertiaryColorLight: Color,
    val primaryColorDark: Color,
    val secondaryColorDark: Color,
    val tertiaryColorDark: Color
) {
    RED(
        primaryColorLight = greenPrimaryLight,
        secondaryColorLight = greenSecondaryLight,
        tertiaryColorLight = greenTertiaryLight,
        primaryColorDark = greenPrimaryDark,
        secondaryColorDark = greenSecondaryDark,
        tertiaryColorDark = greenTertiaryDark
    ),
    ORANGE(
        primaryColorLight = greenPrimaryLight,
        secondaryColorLight = greenSecondaryLight,
        tertiaryColorLight = greenTertiaryLight,
        primaryColorDark = greenPrimaryDark,
        secondaryColorDark = greenSecondaryDark,
        tertiaryColorDark = greenTertiaryDark
    ),
    YELLOW(
        primaryColorLight = greenPrimaryLight,
        secondaryColorLight = greenSecondaryLight,
        tertiaryColorLight = greenTertiaryLight,
        primaryColorDark = greenPrimaryDark,
        secondaryColorDark = greenSecondaryDark,
        tertiaryColorDark = greenTertiaryDark
    ),
    GREEN(
        primaryColorLight = greenPrimaryLight,
        secondaryColorLight = greenSecondaryLight,
        tertiaryColorLight = greenTertiaryLight,
        primaryColorDark = greenPrimaryDark,
        secondaryColorDark = greenSecondaryDark,
        tertiaryColorDark = greenTertiaryDark
    ),
    LIGHT_BLUE(
        primaryColorLight = greenPrimaryLight,
        secondaryColorLight = greenSecondaryLight,
        tertiaryColorLight = greenTertiaryLight,
        primaryColorDark = greenPrimaryDark,
        secondaryColorDark = greenSecondaryDark,
        tertiaryColorDark = greenTertiaryDark
    ),
    BLUE(
        primaryColorLight = greenPrimaryLight,
        secondaryColorLight = greenSecondaryLight,
        tertiaryColorLight = greenTertiaryLight,
        primaryColorDark = greenPrimaryDark,
        secondaryColorDark = greenSecondaryDark,
        tertiaryColorDark = greenTertiaryDark
    ),
    PURPLE(
        primaryColorLight = greenPrimaryLight,
        secondaryColorLight = greenSecondaryLight,
        tertiaryColorLight = greenTertiaryLight,
        primaryColorDark = greenPrimaryDark,
        secondaryColorDark = greenSecondaryDark,
        tertiaryColorDark = greenTertiaryDark
    )
}