package com.easyapps.currencyConverter.ui.main

import com.easyapps.currencyConverter.core.ui.list.BaseListCallback
import com.easyapps.currencyConverter.ui.main.components.menuItem.MenuItem

interface MainListener : MenuItemListener

interface MenuItemListener : BaseListCallback {

    fun onClicked(item: MenuItem)

}

