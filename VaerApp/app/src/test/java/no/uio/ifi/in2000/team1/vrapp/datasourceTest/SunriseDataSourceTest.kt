package no.uio.ifi.in2000.team1.vrapp.datasourceTest

import kotlinx.coroutines.runBlocking
import no.uio.ifi.in2000.team1.vrapp.data.dataSources.SunriseDataSource
import org.junit.Test

class SunriseDataSourceTest {
    @Test
    fun testInputs() {
        val datasource = SunriseDataSource
        runBlocking {
            assert(datasource.fetchDataSunRise(listOf(0.0f, 0.0f)).isNotEmpty()) //Null island
            assert(datasource.fetchDataSunRise(listOf(2.32342336E8f, 2.22222213E10f)).isEmpty())
            assert(datasource.fetchDataSunRise(listOf(59.91333f, 10.73897f), -100).isNotEmpty())
        }
    }

}