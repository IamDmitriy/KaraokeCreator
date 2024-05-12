package com.easyapps.updaterModule.remoteDataSource.rateCurrencyApiImpl.impl

import com.easyapps.updaterModule.remoteDataSource.rateCurrencyApiImpl.builder.RatesRDSCurApiBuilder
import kotlinx.coroutines.runBlocking
import org.junit.jupiter.api.Test

class RatesRDSCurApiImplTest {

    private val rds = RatesRDSCurApiBuilder().build()

    @Test
    fun test(): Unit = runBlocking {
        val info = rds.getRateInfo()
        println(info)
    }

}