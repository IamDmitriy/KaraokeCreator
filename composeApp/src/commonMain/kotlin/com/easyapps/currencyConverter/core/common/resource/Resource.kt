package com.easyapps.currencyConverter.core.common.resource


class Resource<T> private constructor(
    val data: T?,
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

        fun <T> loading(data: T? = null): Resource<T> {
            return Resource(
                status = ResourceStatus.LOADING,
                data = data,
                error = Exception() // TODO Зачем тут был InternetConnectionException
            )
        }

        fun <T> success(data: T): Resource<T> {
            return Resource(
                status = ResourceStatus.SUCCESS,
                data = data,
                error = Exception()
            )
        }
    }
}