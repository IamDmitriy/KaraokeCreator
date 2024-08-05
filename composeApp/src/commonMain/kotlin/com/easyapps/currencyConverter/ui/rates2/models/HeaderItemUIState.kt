package com.easyapps.currencyConverter.ui.rates2.models

import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.ExperimentalResourceApi

data class HeaderItemUIState @OptIn(ExperimentalResourceApi::class) constructor(
    val textTW: TextWrapper,
    val iconRes: DrawableResource
) : BaseRatesListItem() {
    override val id: Any = textTW.toString()
}