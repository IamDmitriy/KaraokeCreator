package com.easyapps.currencyConverter.data.localDataSource.ads

import com.russhwolf.settings.Settings
import com.russhwolf.settings.set

class AdsLDSImpl(
    private val settings: Settings
) : AdsLDS {

    companion object {
        const val IS_ENABLED_KEY = "ads_lds_impl_is_enabled"
    }

    private var _isEnabledCached = settings.getBoolean(IS_ENABLED_KEY, false)

    override var isEnabled: Boolean
        get() = _isEnabledCached
        set(value) {
            if (value == _isEnabledCached) return
            _isEnabledCached = value
            settings[IS_ENABLED_KEY] = value
        }
}