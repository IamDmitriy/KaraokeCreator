package com.easyapps.updaterModule.remoteDataSource.ratesCBRImpl.impl

import com.easyapps.updaterModule.remoteDataSource.ratesCBRImpl.dto.RateInfoResponse
import com.easyapps.updaterModule.remoteDataSource.ratesCBRImpl.mapper.toRemote
import com.easyapps.updaterModule.remoteDataSource.ratesInterface.RatesRDS
import com.easyapps.updaterModule.remoteDataSource.ratesInterface.models.RateInfoRemote
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import kotlinx.serialization.json.Json

class RatesRDSCBRImpl(
    private val httpClient: HttpClient
) : RatesRDS {

    private val jsonConverter = Json {
        ignoreUnknownKeys = true
    }

    override suspend fun getRateInfo(): RateInfoRemote {
        val httpResponse = httpClient.get("https://www.cbr-xml-daily.ru/latest.js")
        val json = httpResponse.bodyAsText()
        val rateInfoResponse = jsonConverter.decodeFromString<RateInfoResponse>(
            string = json
        )
        return rateInfoResponse.toRemote()
    }

}