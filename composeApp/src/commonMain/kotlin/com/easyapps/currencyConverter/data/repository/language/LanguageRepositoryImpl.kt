package com.easyapps.currencyConverter.data.repository.language

import com.easyapps.currencyConverter.core.common.language.Language
import com.easyapps.currencyConverter.core.common.language.getPlatformLanguageCode

class LanguageRepositoryImpl : LanguageRepository {
    override fun getCurLanguage(): Language {
        // TODO потом уже будем изучать как через конфигу это всё переключать
        return Language(code = getPlatformLanguageCode())
    }
}