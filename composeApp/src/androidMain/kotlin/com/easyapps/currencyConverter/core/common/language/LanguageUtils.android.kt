package com.easyapps.currencyConverter.core.common.language

import java.util.Locale


actual fun setPlatformLanguage(code: String) {
    Locale.setDefault(Locale(code))
}