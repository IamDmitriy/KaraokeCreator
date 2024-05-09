package com.easyapps.currencyConverter.core.common

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.Json

@OptIn(ExperimentalSerializationApi::class)
val jsonSerializer = Json {
    ignoreUnknownKeys = true
    isLenient = true
    prettyPrint = true
    explicitNulls = false
}