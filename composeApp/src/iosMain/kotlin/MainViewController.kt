import androidx.compose.ui.window.ComposeUIViewController

fun MainViewController() = ComposeUIViewController(
    configure = {
        // TODO тут по идее можно проинить как минимум койн
        // как максимум - прилу initAppIOS()
    }
) {
    App()
}
