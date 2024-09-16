package com.easyapps.currencyConverter.data.localDataSource.premium

import com.russhwolf.settings.Settings
import kotlinx.coroutines.flow.MutableStateFlow

class PremiumLDSImpl(
    private val settings: Settings
) : PremiumLDS {

    companion object {
        const val IS_PREMIUM_KEY = "pldsi_is_premium"
    }

    override val isPremiumStateFlow: MutableStateFlow<Boolean> = MutableStateFlow(
        value = settings.getBoolean(IS_PREMIUM_KEY, false)
    )
    override var isPremium: Boolean
        get() = isPremiumStateFlow.value
        set(value) {
            if (value == isPremiumStateFlow.value) return

            isPremiumStateFlow.value = value
            settings.putBoolean(IS_PREMIUM_KEY, value)
        }


}