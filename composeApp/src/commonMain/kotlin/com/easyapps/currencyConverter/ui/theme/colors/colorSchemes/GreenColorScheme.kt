import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenBackgroundDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenBackgroundLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenErrorContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenErrorContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenErrorDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenErrorLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenInverseOnSurfaceDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenInverseOnSurfaceLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenInversePrimaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenInversePrimaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenInverseSurfaceDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenInverseSurfaceLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOnBackgroundDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOnBackgroundLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOnErrorContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOnErrorContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOnErrorDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOnErrorLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOnPrimaryContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOnPrimaryContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOnPrimaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOnPrimaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOnSecondaryContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOnSecondaryContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOnSecondaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOnSecondaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOnSurfaceDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOnSurfaceLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOnSurfaceVariantDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOnSurfaceVariantLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOnTertiaryContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOnTertiaryContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOnTertiaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOnTertiaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOutlineDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOutlineLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOutlineVariantDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenOutlineVariantLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenPrimaryContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenPrimaryContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenPrimaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenPrimaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenScrimDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenScrimLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSecondaryContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSecondaryContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSecondaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSecondaryLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSurfaceBrightDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSurfaceBrightLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSurfaceContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSurfaceContainerHighDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSurfaceContainerHighLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSurfaceContainerHighestDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSurfaceContainerHighestLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSurfaceContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSurfaceContainerLowDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSurfaceContainerLowLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSurfaceContainerLowestDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSurfaceContainerLowestLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSurfaceDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSurfaceDimDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSurfaceDimLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSurfaceLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSurfaceVariantDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenSurfaceVariantLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenTertiaryContainerDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenTertiaryContainerLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenTertiaryDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.greenTertiaryLight

val greenLightScheme = lightColorScheme(
    primary = greenPrimaryLight,
    onPrimary = greenOnPrimaryLight,
    primaryContainer = greenPrimaryContainerLight,
    onPrimaryContainer = greenOnPrimaryContainerLight,
    secondary = greenSecondaryLight,
    onSecondary = greenOnSecondaryLight,
    secondaryContainer = greenSecondaryContainerLight,
    onSecondaryContainer = greenOnSecondaryContainerLight,
    tertiary = greenTertiaryLight,
    onTertiary = greenOnTertiaryLight,
    tertiaryContainer = greenTertiaryContainerLight,
    onTertiaryContainer = greenOnTertiaryContainerLight,
    error = greenErrorLight,
    onError = greenOnErrorLight,
    errorContainer = greenErrorContainerLight,
    onErrorContainer = greenOnErrorContainerLight,
    background = greenBackgroundLight,
    onBackground = greenOnBackgroundLight,
    surface = greenSurfaceLight,
    onSurface = greenOnSurfaceLight,
    surfaceVariant = greenSurfaceVariantLight,
    onSurfaceVariant = greenOnSurfaceVariantLight,
    outline = greenOutlineLight,
    outlineVariant = greenOutlineVariantLight,
    scrim = greenScrimLight,
    inverseSurface = greenInverseSurfaceLight,
    inverseOnSurface = greenInverseOnSurfaceLight,
    inversePrimary = greenInversePrimaryLight,
    surfaceDim = greenSurfaceDimLight,
    surfaceBright = greenSurfaceBrightLight,
    surfaceContainerLowest = greenSurfaceContainerLowestLight,
    surfaceContainerLow = greenSurfaceContainerLowLight,
    surfaceContainer = greenSurfaceContainerLight,
    surfaceContainerHigh = greenSurfaceContainerHighLight,
    surfaceContainerHighest = greenSurfaceContainerHighestLight,
)

val greenDarkScheme = darkColorScheme(
    primary = greenPrimaryDark,
    onPrimary = greenOnPrimaryDark,
    primaryContainer = greenPrimaryContainerDark,
    onPrimaryContainer = greenOnPrimaryContainerDark,
    secondary = greenSecondaryDark,
    onSecondary = greenOnSecondaryDark,
    secondaryContainer = greenSecondaryContainerDark,
    onSecondaryContainer = greenOnSecondaryContainerDark,
    tertiary = greenTertiaryDark,
    onTertiary = greenOnTertiaryDark,
    tertiaryContainer = greenTertiaryContainerDark,
    onTertiaryContainer = greenOnTertiaryContainerDark,
    error = greenErrorDark,
    onError = greenOnErrorDark,
    errorContainer = greenErrorContainerDark,
    onErrorContainer = greenOnErrorContainerDark,
    background = greenBackgroundDark,
    onBackground = greenOnBackgroundDark,
    surface = greenSurfaceDark,
    onSurface = greenOnSurfaceDark,
    surfaceVariant = greenSurfaceVariantDark,
    onSurfaceVariant = greenOnSurfaceVariantDark,
    outline = greenOutlineDark,
    outlineVariant = greenOutlineVariantDark,
    scrim = greenScrimDark,
    inverseSurface = greenInverseSurfaceDark,
    inverseOnSurface = greenInverseOnSurfaceDark,
    inversePrimary = greenInversePrimaryDark,
    surfaceDim = greenSurfaceDimDark,
    surfaceBright = greenSurfaceBrightDark,
    surfaceContainerLowest = greenSurfaceContainerLowestDark,
    surfaceContainerLow = greenSurfaceContainerLowDark,
    surfaceContainer = greenSurfaceContainerDark,
    surfaceContainerHigh = greenSurfaceContainerHighDark,
    surfaceContainerHighest = greenSurfaceContainerHighestDark,
)
