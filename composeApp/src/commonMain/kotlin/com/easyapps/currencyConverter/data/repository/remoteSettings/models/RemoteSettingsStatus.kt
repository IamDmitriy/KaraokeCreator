package com.easyapps.currencyConverter.data.repository.remoteSettings.models

enum class RemoteSettingsStatus(
    val allowedNext: Boolean
) {
    LOADING(allowedNext = false),
    REFRESH(allowedNext = true),
    ERROR(allowedNext = true),
    SUCCESS(allowedNext = true)
}