package com.easyapps.currencyConverter.core.common.conditions.conditions

import com.easyapps.currencyConverter.core.common.models.currentPlatform
import com.easyapps.currencyConverter.data.repository.appVersion.AppVersionRepository

class ConditionsCheckParamsProvider(
    private val appVersionRepository: AppVersionRepository
) {

    fun provide(): ConditionsCheckParams {
        return ConditionsCheckParams(
            appVersion = appVersionRepository.appVersion,
            platform = currentPlatform
        )
    }
}
