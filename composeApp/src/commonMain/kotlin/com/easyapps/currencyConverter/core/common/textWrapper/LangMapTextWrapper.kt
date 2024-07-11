package com.easyapps.currencyConverter.core.common.textWrapper

import androidx.compose.runtime.Composable
import com.easyapps.currencyConverter.core.common.language.getLanguageValue
import com.easyapps.currencyConverter.di.KoinHelper
import kotlinx.serialization.Serializable

@Serializable
data class LangMapTextWrapper(private val langMap: Map<String, String>) : TextWrapper() {

    @Composable
    override fun unwrap(): String {
        val curLang = KoinHelper.getLanguageRepository().getCurLanguage()
        return langMap.getLanguageValue(language = curLang) ?: ""
    }
}
