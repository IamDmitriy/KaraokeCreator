package com.easyapps.currencyConverter.core.common.conditions.conditions

import com.easyapps.currencyConverter.core.common.models.Platform
import com.easyapps.currencyConverter.data.repository.appVersion.AppVersion

class ConditionsCheckParams(
    val appVersion: AppVersion,
    val platform: Platform
)