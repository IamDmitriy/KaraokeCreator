package com.easyapps.updaterModule.remoteDataSource.rateCurrencyApiImpl.impl

import com.easyapps.updaterModule.remoteDataSource.rateCurrencyApiImpl.dto.RateInfoResponse
import com.easyapps.updaterModule.remoteDataSource.rateCurrencyApiImpl.mapper.toRemote
import com.easyapps.updaterModule.remoteDataSource.ratesInterface.RatesRDS
import com.easyapps.updaterModule.remoteDataSource.ratesInterface.models.RateInfoRemote
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import kotlinx.serialization.json.Json

class RatesRDSCurApiImpl(
    private val httpClient: HttpClient,
    private val apiKey: String
) : RatesRDS {

    private val jsonConverter = Json {
        ignoreUnknownKeys = true
    }

    override suspend fun getRateInfo(): RateInfoRemote {
        val httpResponse = httpClient.get(
            "https://api.currencyapi.com/v3/latest?apikey=$apiKey"
        )
        val json = httpResponse.bodyAsText()
        val rateInfoResponse = jsonConverter.decodeFromString<RateInfoResponse>(
            string = json
        )
        return rateInfoResponse.toRemote()
    }

}