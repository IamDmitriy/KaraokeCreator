import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.di.KoinHelper
import com.easyapps.currencyConverter.model.TEXT_WRAPPER_DEBUG_TAG
import com.easyapps.currencyConverter.ui.root.RootScreen
import com.easyapps.currencyConverter.ui.theme.theme.MainThemeCompose
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun App() {
    // TODO Подумать на этим костыликом и в целом надо работой TextWrapper
    // ComposeBridge.create()

    val themeRepository = KoinHelper.getThemeRepository()

    // TODO может создать viewModel для приложения?
    MainThemeCompose(
        darkMode = themeRepository.darkModeStateFlow.collectAsState().value,
        themeColor = themeRepository.themeColorStateFlow.collectAsState().value,
        isDynamicColorEnabled = themeRepository.isDynamicColorEnabledStateFlow.collectAsState().value
    ) { systemUIPaddingValues, onSystemUIStateChanged ->
        RootScreen(
            systemUIPaddingValues = systemUIPaddingValues,
            onSystemUIStateChanged = onSystemUIStateChanged
        )
    }
}


object ComposeBridge {

    @OptIn(ExperimentalResourceApi::class)
    val stringResorceState: MutableState<StringResource?> = mutableStateOf(null)

    val stringValue: MutableState<String?> = mutableStateOf(null)

    @OptIn(ExperimentalResourceApi::class)
    @Composable
    fun create() {
        val strRes by stringResorceState
        val string = strRes?.let { stringResource(it) } ?: ""
        stringValue.value = string
        log("В бридже strRes = $strRes и stringValue = $stringValue", TEXT_WRAPPER_DEBUG_TAG)
    }

}