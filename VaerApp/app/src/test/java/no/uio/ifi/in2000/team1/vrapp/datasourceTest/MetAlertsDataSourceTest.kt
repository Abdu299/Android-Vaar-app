package no.uio.ifi.in2000.team1.vrapp.datasourceTest

import kotlinx.coroutines.runBlocking
import no.uio.ifi.in2000.team1.vrapp.data.dataSources.MetalertsDataSource
import org.junit.Test

class MetAlertsDataSourceTest {
    //This test checks if the datasource crashes when given illegal coordinates
    @Test
    fun testInvalidInputs() {
        val datasource = MetalertsDataSource
        runBlocking {
            assert(datasource.getWeather(cord = listOf(Float.NaN, Float.NaN))?.isEmpty() ?: true)
            assert(
                datasource.getWeather(cord = listOf(500.0f, 500.0f))?.isEmpty() ?: true
            ) // ulovlig verdi

        }
    }


    // check if program crashes when given proper coordinates
    @Test
    fun testvalidInputs() {
        val datasource = MetalertsDataSource
        runBlocking {
            assert(
                datasource.getWeather(subDir = "all", cord = listOf(0.0f, 0.0f))?.isEmpty() ?: true
            ) //Null island
            assert(
                datasource.getWeather(subDir = "all", cord = listOf(-79.40631f, 0.3149312f))
                    ?.isEmpty() ?: true
            ) //Antartica
            assert(
                datasource.getWeather(subDir = "all", cord = listOf(59.91333f, 10.73897f))
                    ?.isNotEmpty() ?: true
            ) //oslo
        }
    }

}