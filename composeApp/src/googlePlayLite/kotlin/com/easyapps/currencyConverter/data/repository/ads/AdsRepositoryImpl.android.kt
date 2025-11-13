package com.easyapps.currencyConverter.data.repository.ads

// Stub реализация для googlePlayLite flavor (без рекламы)
actual fun platformInitYandexAdsSdk(
    onCompeted: () -> Unit,
    debugIndicatorEnabled: Boolean
) {
    // Не инициализируем SDK, так как реклама отключена для этого flavor
    // Вызываем callback сразу, чтобы не блокировать инициализацию
    onCompeted()
}

