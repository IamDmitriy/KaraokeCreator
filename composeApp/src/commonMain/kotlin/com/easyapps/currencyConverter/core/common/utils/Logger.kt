@file:Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")

package com.easyapps.currencyConverter.core.common.utils

const val LOGGER_TAG = "LOGGER_TAG"

expect fun log(message: Any?, tag: String = LOGGER_TAG)
