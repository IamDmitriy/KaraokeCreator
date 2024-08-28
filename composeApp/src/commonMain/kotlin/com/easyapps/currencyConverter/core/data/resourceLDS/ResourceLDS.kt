package com.easyapps.currencyConverter.core.data.resourceLDS

data class ResourceLDS<T>(
    val status: ResourceLDSStatus,
    val data: T?
) {

    companion object {
        fun <T> init() = ResourceLDS<T>(
            data = null,
            status = ResourceLDSStatus.INIT
        )

        fun <T> success(data: T?) = ResourceLDS(
            status = ResourceLDSStatus.SUCCESS,
            data = data
        )
    }

    fun requireData() = data!!
}