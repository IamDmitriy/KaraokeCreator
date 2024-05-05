package com.easyapps.updaterModule.remoteDataSource.ratesCBRImpl.builder

import com.easyapps.updaterModule.remoteDataSource.ratesCBRImpl.impl.RatesRDSCBRImpl
import com.easyapps.updaterModule.remoteDataSource.ratesInterface.RatesRDS
import io.ktor.client.HttpClient

class RatesRDSCBRBuilder {

    fun build(): RatesRDS {

        val httpClient = HttpClient()

        return RatesRDSCBRImpl(
            httpClient = httpClient
        )
    }

}