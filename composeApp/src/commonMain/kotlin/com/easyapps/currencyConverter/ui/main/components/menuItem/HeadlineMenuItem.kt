package com.easyapps.currencyConverter.ui.main.components.menuItem

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.core.common.textWrapper.TextWrapper
import com.easyapps.currencyConverter.core.ui.list.BaseListCallback
import com.easyapps.currencyConverter.core.ui.list.BaseListItem

data class HeadlineMenuItem(
    override val itemId: Int = 0,
    val textTW: TextWrapper
) : BaseListItem() {

    @Composable
    override fun Component(callback: BaseListCallback?, modifier: Modifier) {
        DrawerHeadline(
            text = textTW.unwrap()
        )
    }
}