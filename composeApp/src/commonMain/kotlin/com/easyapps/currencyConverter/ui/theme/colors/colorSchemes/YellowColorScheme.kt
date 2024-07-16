import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowBackgroundDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowBackgroundLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowErrorContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowErrorContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowErrorDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowErrorLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowInverseOnSurfaceDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowInverseOnSurfaceLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowInversePrimaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowInversePrimaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowInverseSurfaceDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowInverseSurfaceLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOnBackgroundDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOnBackgroundLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOnErrorContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOnErrorContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOnErrorDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOnErrorLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOnPrimaryContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOnPrimaryContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOnPrimaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOnPrimaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOnSecondaryContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOnSecondaryContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOnSecondaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOnSecondaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOnSurfaceDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOnSurfaceLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOnSurfaceVariantDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOnSurfaceVariantLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOnTertiaryContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOnTertiaryContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOnTertiaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOnTertiaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOutlineDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOutlineLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOutlineVariantDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowOutlineVariantLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowPrimaryContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowPrimaryContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowPrimaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowPrimaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowScrimDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowScrimLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSecondaryContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSecondaryContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSecondaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSecondaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSurfaceBrightDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSurfaceBrightLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSurfaceContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSurfaceContainerHighDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSurfaceContainerHighLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSurfaceContainerHighestDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSurfaceContainerHighestLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSurfaceContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSurfaceContainerLowDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSurfaceContainerLowLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSurfaceContainerLowestDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSurfaceContainerLowestLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSurfaceDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSurfaceDimDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSurfaceDimLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSurfaceLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSurfaceVariantDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowSurfaceVariantLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowTertiaryContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowTertiaryContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowTertiaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.yellowTertiaryLight

val yellowLightScheme = lightColorScheme(
    primary = yellowPrimaryLight,
    onPrimary = yellowOnPrimaryLight,
    primaryContainer = yellowPrimaryContainerLight,
    onPrimaryContainer = yellowOnPrimaryContainerLight,
    secondary = yellowSecondaryLight,
    onSecondary = yellowOnSecondaryLight,
    secondaryContainer = yellowSecondaryContainerLight,
    onSecondaryContainer = yellowOnSecondaryContainerLight,
    tertiary = yellowTertiaryLight,
    onTertiary = yellowOnTertiaryLight,
    tertiaryContainer = yellowTertiaryContainerLight,
    onTertiaryContainer = yellowOnTertiaryContainerLight,
    error = yellowErrorLight,
    onError = yellowOnErrorLight,
    errorContainer = yellowErrorContainerLight,
    onErrorContainer = yellowOnErrorContainerLight,
    background = yellowBackgroundLight,
    onBackground = yellowOnBackgroundLight,
    surface = yellowSurfaceLight,
    onSurface = yellowOnSurfaceLight,
    surfaceVariant = yellowSurfaceVariantLight,
    onSurfaceVariant = yellowOnSurfaceVariantLight,
    outline = yellowOutlineLight,
    outlineVariant = yellowOutlineVariantLight,
    scrim = yellowScrimLight,
    inverseSurface = yellowInverseSurfaceLight,
    inverseOnSurface = yellowInverseOnSurfaceLight,
    inversePrimary = yellowInversePrimaryLight,
    surfaceDim = yellowSurfaceDimLight,
    surfaceBright = yellowSurfaceBrightLight,
    surfaceContainerLowest = yellowSurfaceContainerLowestLight,
    surfaceContainerLow = yellowSurfaceContainerLowLight,
    surfaceContainer = yellowSurfaceContainerLight,
    surfaceContainerHigh = yellowSurfaceContainerHighLight,
    surfaceContainerHighest = yellowSurfaceContainerHighestLight,
)

val yellowDarkScheme = darkColorScheme(
    primary = yellowPrimaryDark,
    onPrimary = yellowOnPrimaryDark,
    primaryContainer = yellowPrimaryContainerDark,
    onPrimaryContainer = yellowOnPrimaryContainerDark,
    secondary = yellowSecondaryDark,
    onSecondary = yellowOnSecondaryDark,
    secondaryContainer = yellowSecondaryContainerDark,
    onSecondaryContainer = yellowOnSecondaryContainerDark,
    tertiary = yellowTertiaryDark,
    onTertiary = yellowOnTertiaryDark,
    tertiaryContainer = yellowTertiaryContainerDark,
    onTertiaryContainer = yellowOnTertiaryContainerDark,
    error = yellowErrorDark,
    onError = yellowOnErrorDark,
    errorContainer = yellowErrorContainerDark,
    onErrorContainer = yellowOnErrorContainerDark,
    background = yellowBackgroundDark,
    onBackground = yellowOnBackgroundDark,
    surface = yellowSurfaceDark,
    onSurface = yellowOnSurfaceDark,
    surfaceVariant = yellowSurfaceVariantDark,
    onSurfaceVariant = yellowOnSurfaceVariantDark,
    outline = yellowOutlineDark,
    outlineVariant = yellowOutlineVariantDark,
    scrim = yellowScrimDark,
    inverseSurface = yellowInverseSurfaceDark,
    inverseOnSurface = yellowInverseOnSurfaceDark,
    inversePrimary = yellowInversePrimaryDark,
    surfaceDim = yellowSurfaceDimDark,
    surfaceBright = yellowSurfaceBrightDark,
    surfaceContainerLowest = yellowSurfaceContainerLowestDark,
    surfaceContainerLow = yellowSurfaceContainerLowDark,
    surfaceContainer = yellowSurfaceContainerDark,
    surfaceContainerHigh = yellowSurfaceContainerHighDark,
    surfaceContainerHighest = yellowSurfaceContainerHighestDark,
)
