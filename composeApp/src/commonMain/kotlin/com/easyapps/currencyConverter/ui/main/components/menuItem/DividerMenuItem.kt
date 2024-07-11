package com.easyapps.currencyConverter.ui.main.components.menuItem

import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.core.ui.list.BaseListCallback
import com.easyapps.currencyConverter.core.ui.list.BaseListItem

data class DividerMenuItem(
    override val itemId: Int,
) : BaseListItem() {

    @Composable
    override fun Component(callback: BaseListCallback?, modifier: Modifier) {
        HorizontalDivider()
    }
}