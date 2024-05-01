package com.easyapps.currencyConverter.data.remoteDataSource.rates.builder

import io.ktor.client.HttpClient
import io.ktor.client.plugins.defaultRequest
import com.easyapps.currencyConverter.data.remoteDataSource.rates.RatesRDS
import com.easyapps.currencyConverter.data.remoteDataSource.rates.impl.RatesRDSImpl

class RatesRDSBuilder(
    private val baseUrl: String = "https://www.cbr-xml-daily.ru/"
) {

    fun build(): RatesRDS {

        val httpClient = HttpClient {
            // TODO странно что декодер не работает из коробки
            /*        install(ContentNegotiation) {
                        json(
                            json = Json {
                                prettyPrint = true
                                isLenient = true
                                ignoreUnknownKeys = true
                            }
                        )
                   }*/

            defaultRequest {
                url(baseUrl)
            }

       }

        return RatesRDSImpl(
            httpClient = httpClient
        )
    }

}