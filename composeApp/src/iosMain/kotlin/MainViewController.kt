import androidx.compose.ui.window.ComposeUIViewController
import com.easyapps.currencyConverter.app.initAppIOS

fun MainViewController() = ComposeUIViewController(
    configure = {
        // TODO тут по идее можно проинить как минимум койн
        initAppIOS()
    }
) {
    App()
}
