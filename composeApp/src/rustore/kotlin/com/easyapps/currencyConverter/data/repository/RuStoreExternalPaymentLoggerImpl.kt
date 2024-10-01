package com.easyapps.currencyConverter.data.repository

import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.model.BILLING_DEBUG_TAG
import ru.rustore.sdk.billingclient.provider.logger.ExternalPaymentLogger

class RuStoreExternalPaymentLoggerImpl : ExternalPaymentLogger {
    override fun d(e: Throwable?, message: () -> String) {
        log(message = message(), throwable = e, tag = BILLING_DEBUG_TAG)
    }

    override fun e(e: Throwable?, message: () -> String) {
        log(message = message(), throwable = e, tag = BILLING_DEBUG_TAG)
    }

    override fun i(e: Throwable?, message: () -> String) {
        log(message = message(), throwable = e, tag = BILLING_DEBUG_TAG)
    }

    override fun v(e: Throwable?, message: () -> String) {
        log(message = message(), throwable = e, tag = BILLING_DEBUG_TAG)
    }

    override fun w(e: Throwable?, message: () -> String) {
        log(message = message(), throwable = e, tag = BILLING_DEBUG_TAG)
    }
}