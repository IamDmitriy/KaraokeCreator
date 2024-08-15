import androidx.compose.ui.window.ComposeUIViewController
import com.easyapps.currencyConverter.app.initAppIOS

fun MainViewController() = ComposeUIViewController(
    configure = {
        initAppIOS()
    }
) {
    App()
}
