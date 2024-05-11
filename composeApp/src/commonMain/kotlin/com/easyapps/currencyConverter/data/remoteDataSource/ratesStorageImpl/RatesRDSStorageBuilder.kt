package com.easyapps.currencyConverter.data.remoteDataSource.ratesStorageImpl

import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.data.remoteDataSource.ratesInterface.RatesRDS
import dev.gitlive.firebase.storage.FirebaseStorage
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.Json

class RatesRDSStorageBuilder {

    @OptIn(ExperimentalSerializationApi::class)
    fun build(
        firebaseStorage: FirebaseStorage
    ): RatesRDS {
        return RatesRDSStorageImpl(
            client = HttpClient {
                install(ContentNegotiation) {
                    json(
                        json = Json {
                            isLenient = true
                            prettyPrint = true
                            ignoreUnknownKeys = true
                            explicitNulls = false
                        }
                    )
                }
                install(Logging) {
                    logger = object : Logger {
                        override fun log(message: String) {
                            log(message, "HTTP_CLIENT")
                        }
                    }
                    level = LogLevel.ALL
                }
            },
            firebaseStorage = firebaseStorage
        )
    }

}