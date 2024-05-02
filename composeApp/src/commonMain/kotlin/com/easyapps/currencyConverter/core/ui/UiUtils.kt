package com.easyapps.currencyConverter.core.ui

import com.ionspin.kotlin.bignum.decimal.RoundingMode
import com.ionspin.kotlin.bignum.decimal.toBigDecimal
import kotlinx.coroutines.delay

suspend fun commonMinDelay() = delay(timeMillis = COMMON_MIN_DELAY_MS)

fun Double.toUi(): String {
    return toBigDecimal().roundToDigitPositionAfterDecimalPoint(
        digitPosition = 2,
        roundingMode = RoundingMode.ROUND_HALF_CEILING
    ).toPlainString()
}
