package com.easyapps.currencyConverter.core.common.resource


data class Resource<T>(
    var data: T?,
    val error: Throwable?,
    val status: ResourceStatus
) {

    fun requireData(): T {
        return data!!
    }

    fun requireError(): Throwable {
        return error!!
    }

    override fun toString(): String {
        return "Resource(status=$status, data = $data, error=$error)"
    }

    companion object {
        fun <T> error(throwable: Throwable, data: T? = null): Resource<T> {
            return Resource(
                status = ResourceStatus.ERROR,
                data = data,
                error = throwable
            )
        }

        fun <T> loading(data: T? = null, error: Throwable? = null): Resource<T> {
            return Resource(
                status = ResourceStatus.LOADING,
                data = data,
                error = error
            )
        }

        fun <T> success(data: T): Resource<T> {
            return Resource(
                status = ResourceStatus.SUCCESS,
                data = data,
                error = null
            )
        }

        fun <T> init(data: T? = null): Resource<T> {
            return Resource(
                status = ResourceStatus.SUCCESS,
                data = data,
                error = null
            )
        }
    }
}

