package com.easyapps.currencyConverter.data.remoteDataSource.rates.impl

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import kotlinx.serialization.json.Json
import com.easyapps.currencyConverter.data.remoteDataSource.rates.RatesRDS
import com.easyapps.currencyConverter.data.remoteDataSource.rates.dto.RateInfoResponse
import com.easyapps.currencyConverter.data.remoteDataSource.rates.mapper.toRemote
import com.easyapps.currencyConverter.data.remoteDataSource.rates.models.RateInfoRemote

class RatesRDSImpl(
    private val httpClient: HttpClient
) : RatesRDS {

    private val jsonConverter = Json {
        ignoreUnknownKeys = true
    }

    override suspend fun getCurrencyInfo(): RateInfoRemote {
        val httpResponse = httpClient.get("daily_json.js")
        val json = httpResponse.bodyAsText()
        val rateInfoResponse = jsonConverter.decodeFromString<RateInfoResponse>(
            string = json
        )
        return rateInfoResponse.toRemote()
    }

}