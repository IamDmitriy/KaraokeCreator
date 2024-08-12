package com.easyapps.updaterModule.remoteDataSource.rateCurrencyApiImpl.builder

import com.easyapps.updaterModule.LocalConstants
import com.easyapps.updaterModule.remoteDataSource.rateCurrencyApiImpl.impl.RatesRDSCurApiImpl
import com.easyapps.updaterModule.remoteDataSource.ratesInterface.RatesRDS
import io.ktor.client.HttpClient
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging

class RatesRDSCurApiBuilder {

    fun build(): RatesRDS {

        val httpClient = HttpClient {
            install(Logging) {
                logger = object : Logger {
                    override fun log(message: String) {
                        println("HttpClient: $message")
                    }
                }
                level = LogLevel.BODY
            }
        }

        return RatesRDSCurApiImpl(
            httpClient = httpClient,
            apiKey = LocalConstants.CURRENCY_API_API_KEY
        )
    }

}