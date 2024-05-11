import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.model.TEXT_WRAPPER_DEBUG_TAG
import com.easyapps.currencyConverter.ui.rates.RatesScreen
import com.easyapps.currencyConverter.ui.theme.MainTheme
import currencyconverter.composeapp.generated.resources.Res
import currencyconverter.composeapp.generated.resources.app_name
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalResourceApi::class)
@Composable
fun App() {
    log("В компоуз функции: ${stringResource(Res.string.app_name)}", TEXT_WRAPPER_DEBUG_TAG)

    ComposeBridge.create()

    MainTheme {
        RatesScreen()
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