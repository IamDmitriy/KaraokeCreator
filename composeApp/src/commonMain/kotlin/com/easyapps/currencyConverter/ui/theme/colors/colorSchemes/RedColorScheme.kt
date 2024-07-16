import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import com.easyapps.currencyConverter.ui.theme.colors.palette.redBackgroundDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redBackgroundLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redErrorContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redErrorContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redErrorDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redErrorLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redInverseOnSurfaceDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redInverseOnSurfaceLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redInversePrimaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redInversePrimaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redInverseSurfaceDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redInverseSurfaceLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOnBackgroundDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOnBackgroundLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOnErrorContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOnErrorContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOnErrorDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOnErrorLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOnPrimaryContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOnPrimaryContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOnPrimaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOnPrimaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOnSecondaryContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOnSecondaryContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOnSecondaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOnSecondaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOnSurfaceDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOnSurfaceLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOnSurfaceVariantDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOnSurfaceVariantLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOnTertiaryContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOnTertiaryContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOnTertiaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOnTertiaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOutlineDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOutlineLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOutlineVariantDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redOutlineVariantLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redPrimaryContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redPrimaryContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redPrimaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redPrimaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redScrimDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redScrimLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSecondaryContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSecondaryContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSecondaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSecondaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSurfaceBrightDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSurfaceBrightLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSurfaceContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSurfaceContainerHighDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSurfaceContainerHighLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSurfaceContainerHighestDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSurfaceContainerHighestLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSurfaceContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSurfaceContainerLowDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSurfaceContainerLowLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSurfaceContainerLowestDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSurfaceContainerLowestLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSurfaceDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSurfaceDimDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSurfaceDimLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSurfaceLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSurfaceVariantDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redSurfaceVariantLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redTertiaryContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redTertiaryContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.redTertiaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.redTertiaryLight

val redLightScheme = lightColorScheme(
    primary = redPrimaryLight,
    onPrimary = redOnPrimaryLight,
    primaryContainer = redPrimaryContainerLight,
    onPrimaryContainer = redOnPrimaryContainerLight,
    secondary = redSecondaryLight,
    onSecondary = redOnSecondaryLight,
    secondaryContainer = redSecondaryContainerLight,
    onSecondaryContainer = redOnSecondaryContainerLight,
    tertiary = redTertiaryLight,
    onTertiary = redOnTertiaryLight,
    tertiaryContainer = redTertiaryContainerLight,
    onTertiaryContainer = redOnTertiaryContainerLight,
    error = redErrorLight,
    onError = redOnErrorLight,
    errorContainer = redErrorContainerLight,
    onErrorContainer = redOnErrorContainerLight,
    background = redBackgroundLight,
    onBackground = redOnBackgroundLight,
    surface = redSurfaceLight,
    onSurface = redOnSurfaceLight,
    surfaceVariant = redSurfaceVariantLight,
    onSurfaceVariant = redOnSurfaceVariantLight,
    outline = redOutlineLight,
    outlineVariant = redOutlineVariantLight,
    scrim = redScrimLight,
    inverseSurface = redInverseSurfaceLight,
    inverseOnSurface = redInverseOnSurfaceLight,
    inversePrimary = redInversePrimaryLight,
    surfaceDim = redSurfaceDimLight,
    surfaceBright = redSurfaceBrightLight,
    surfaceContainerLowest = redSurfaceContainerLowestLight,
    surfaceContainerLow = redSurfaceContainerLowLight,
    surfaceContainer = redSurfaceContainerLight,
    surfaceContainerHigh = redSurfaceContainerHighLight,
    surfaceContainerHighest = redSurfaceContainerHighestLight,
)

val redDarkScheme = darkColorScheme(
    primary = redPrimaryDark,
    onPrimary = redOnPrimaryDark,
    primaryContainer = redPrimaryContainerDark,
    onPrimaryContainer = redOnPrimaryContainerDark,
    secondary = redSecondaryDark,
    onSecondary = redOnSecondaryDark,
    secondaryContainer = redSecondaryContainerDark,
    onSecondaryContainer = redOnSecondaryContainerDark,
    tertiary = redTertiaryDark,
    onTertiary = redOnTertiaryDark,
    tertiaryContainer = redTertiaryContainerDark,
    onTertiaryContainer = redOnTertiaryContainerDark,
    error = redErrorDark,
    onError = redOnErrorDark,
    errorContainer = redErrorContainerDark,
    onErrorContainer = redOnErrorContainerDark,
    background = redBackgroundDark,
    onBackground = redOnBackgroundDark,
    surface = redSurfaceDark,
    onSurface = redOnSurfaceDark,
    surfaceVariant = redSurfaceVariantDark,
    onSurfaceVariant = redOnSurfaceVariantDark,
    outline = redOutlineDark,
    outlineVariant = redOutlineVariantDark,
    scrim = redScrimDark,
    inverseSurface = redInverseSurfaceDark,
    inverseOnSurface = redInverseOnSurfaceDark,
    inversePrimary = redInversePrimaryDark,
    surfaceDim = redSurfaceDimDark,
    surfaceBright = redSurfaceBrightDark,
    surfaceContainerLowest = redSurfaceContainerLowestDark,
    surfaceContainerLow = redSurfaceContainerLowDark,
    surfaceContainer = redSurfaceContainerDark,
    surfaceContainerHigh = redSurfaceContainerHighDark,
    surfaceContainerHighest = redSurfaceContainerHighestDark,
)
