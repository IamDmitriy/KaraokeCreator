import androidx.compose.ui.window.ComposeUIViewController
import com.easyapps.currencyConverter.app.initAppIOS
import com.easyapps.currencyConverter.core.common.utils.log

var isDevIOS: Boolean = false

fun MainViewController(isDev: Boolean) = ComposeUIViewController(
    configure = {
        isDevIOS = isDev
        log("isDevIOS = $isDev")
        initAppIOS()
    }
) {
    App()
}
