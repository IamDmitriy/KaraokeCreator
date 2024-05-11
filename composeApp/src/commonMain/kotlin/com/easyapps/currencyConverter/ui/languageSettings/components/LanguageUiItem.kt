package com.easyapps.currencyConverter.ui.languageSettings.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.core.common.language.Language
import com.easyapps.currencyConverter.core.ui.list.BaseListCallback
import com.easyapps.currencyConverter.core.ui.list.BaseListItem
import com.easyapps.currencyConverter.ui.languageSettings.LanguageScreenListener

data class LanguageItemUiState(
    val language: Language,
    val isSelected: Boolean
) : BaseListItem() {

    override val itemId: Any = language.code

    @Composable
    override fun Component(
        callback: BaseListCallback?,
        modifier: Modifier
    ) {
        LanguageItemContent(
            uiState = this,
            listener = callback as? LanguageScreenListener
        )
    }

}