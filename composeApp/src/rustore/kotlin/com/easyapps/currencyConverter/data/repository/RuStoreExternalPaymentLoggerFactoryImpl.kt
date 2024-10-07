package com.easyapps.currencyConverter.data.repository

import ru.rustore.sdk.billingclient.provider.logger.ExternalPaymentLogger
import ru.rustore.sdk.billingclient.provider.logger.ExternalPaymentLoggerFactory

class RuStoreExternalPaymentLoggerFactoryImpl : ExternalPaymentLoggerFactory {
    override fun create(tag: String): ExternalPaymentLogger {
        return RuStoreExternalPaymentLoggerImpl()
    }
}