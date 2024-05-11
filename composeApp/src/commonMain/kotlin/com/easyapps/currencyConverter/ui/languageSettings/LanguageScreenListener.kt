package com.easyapps.currencyConverter.ui.languageSettings

import com.easyapps.currencyConverter.core.ui.list.BaseListCallback

interface LanguageScreenListener : BaseListCallback {
    fun selectLanguge(code: String)
}