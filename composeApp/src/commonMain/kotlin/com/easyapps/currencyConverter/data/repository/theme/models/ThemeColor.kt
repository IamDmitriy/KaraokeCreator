package com.easyapps.currencyConverter.data.repository.theme.models

import androidx.compose.ui.graphics.Color
import com.easyapps.currencyConverter.ui.theme.colors.palette.bluePrimaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.bluePrimaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.blueSecondaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.blueSecondaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.blueTertiaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.blueTertiaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenPrimaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenPrimaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSecondaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSecondaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenTertiaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenTertiaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.lightBluePrimaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.lightBluePrimaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.lightBlueSecondaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.lightBlueSecondaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.lightBlueTertiaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.lightBlueTertiaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.orangePrimaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.orangePrimaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.orangeSecondaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.orangeSecondaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.orangeTertiaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.orangeTertiaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.purplePrimaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.purplePrimaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.purpleSecondaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.purpleSecondaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.purpleTertiaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.purpleTertiaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redPrimaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redPrimaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSecondaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSecondaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redTertiaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redTertiaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowPrimaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowPrimaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSecondaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSecondaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowTertiaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowTertiaryLight

enum class ThemeColor(
    val primaryColorLight: Color,
    val secondaryColorLight: Color,
    val tertiaryColorLight: Color,
    val primaryColorDark: Color,
    val secondaryColorDark: Color,
    val tertiaryColorDark: Color
) {
    RED(
        primaryColorLight = redPrimaryLight,
        secondaryColorLight = redSecondaryLight,
        tertiaryColorLight = redTertiaryLight,
        primaryColorDark = redPrimaryDark,
        secondaryColorDark = redSecondaryDark,
        tertiaryColorDark = redTertiaryDark
    ),
    ORANGE(
        primaryColorLight = orangePrimaryLight,
        secondaryColorLight = orangeSecondaryLight,
        tertiaryColorLight = orangeTertiaryLight,
        primaryColorDark = orangePrimaryDark,
        secondaryColorDark = orangeSecondaryDark,
        tertiaryColorDark = orangeTertiaryDark
    ),
    YELLOW(
        primaryColorLight = yellowPrimaryLight,
        secondaryColorLight = yellowSecondaryLight,
        tertiaryColorLight = yellowTertiaryLight,
        primaryColorDark = yellowPrimaryDark,
        secondaryColorDark = yellowSecondaryDark,
        tertiaryColorDark = yellowTertiaryDark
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
        primaryColorLight = lightBluePrimaryLight,
        secondaryColorLight = lightBlueSecondaryLight,
        tertiaryColorLight = lightBlueTertiaryLight,
        primaryColorDark = lightBluePrimaryDark,
        secondaryColorDark = lightBlueSecondaryDark,
        tertiaryColorDark = lightBlueTertiaryDark
    ),
    BLUE(
        primaryColorLight = bluePrimaryLight,
        secondaryColorLight = blueSecondaryLight,
        tertiaryColorLight = blueTertiaryLight,
        primaryColorDark = bluePrimaryDark,
        secondaryColorDark = blueSecondaryDark,
        tertiaryColorDark = blueTertiaryDark
    ),
    PURPLE(
        primaryColorLight = purplePrimaryLight,
        secondaryColorLight = purpleSecondaryLight,
        tertiaryColorLight = purpleTertiaryLight,
        primaryColorDark = purplePrimaryDark,
        secondaryColorDark = purpleSecondaryDark,
        tertiaryColorDark = purpleTertiaryDark
    )
}