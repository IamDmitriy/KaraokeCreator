package com.easyapps.currencyConverter.ui.main.components.menuItem

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.core.ui.list.BaseListCallback
import com.easyapps.currencyConverter.core.ui.list.BaseListItem
import com.easyapps.currencyConverter.ui.main.MainScreenEvent
import com.easyapps.currencyConverter.ui.main.MenuItemListener
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource


data class MenuItem @OptIn(ExperimentalResourceApi::class) constructor(
    override val itemId: String,
    val icon: DrawableResource,
    val label: StringResource,
    val isSelected: Boolean,
    val menuItemEvent: MainScreenEvent
) : BaseListItem() {

    @OptIn(ExperimentalResourceApi::class)
    @Composable
    override fun Component(callback: BaseListCallback?, modifier: Modifier) {
        NavigationDrawerItem(
            modifier = modifier,
            icon = {
                Icon(
                    painter = painterResource(resource = icon),
                    contentDescription = null
                )
            },
            label = {
                Text(
                    text = stringResource(resource = label)
                )
            },
            selected = isSelected,
            onClick = {
                (callback as? MenuItemListener)?.onClicked(
                    item = this
                )
            }
        )
    }
}

