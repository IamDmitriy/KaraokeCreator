@file:Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")

package com.easyapps.currencyConverter.core.common.utils

const val LOGGER_TAG = "LOGGER_TAG"

// TODO для ios нужно выключить логер не дебаг сборке
expect fun log(message: Any?, tag: String = LOGGER_TAG)
