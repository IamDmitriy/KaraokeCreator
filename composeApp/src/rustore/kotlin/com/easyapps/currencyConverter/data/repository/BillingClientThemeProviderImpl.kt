package com.easyapps.currencyConverter.data.repository

import com.easyapps.currencyConverter.data.repository.theme.ThemeRepository
import ru.rustore.sdk.billingclient.presentation.BillingClientTheme
import ru.rustore.sdk.billingclient.provider.BillingClientThemeProvider

class BillingClientThemeProviderImpl(
    private val themeRepository: ThemeRepository
) : BillingClientThemeProvider {

    override fun provide(): BillingClientTheme {
        return when (themeRepository.isRealDarkTheme) {
            true -> BillingClientTheme.Dark
            false,
            null -> BillingClientTheme.Light
        }
    }

}