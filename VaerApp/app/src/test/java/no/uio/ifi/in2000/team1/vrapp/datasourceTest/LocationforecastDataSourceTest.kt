package no.uio.ifi.in2000.team1.vrapp.datasourceTest

import kotlinx.coroutines.runBlocking
import no.uio.ifi.in2000.team1.vrapp.data.dataSources.LocationforecastDataSource
import org.junit.Test

class LocationforecastDataSourceTest {
    //This test checks if the datasource crashes when given illegal coordinates
    @Test
    fun testInvalidInputs() {
        val datasource = LocationforecastDataSource
        runBlocking {
            assert(datasource.fetchData(listOf(Float.NaN, Float.NaN)).isEmpty())
            assert(datasource.fetchData(listOf(500.0f, 500.0f)).isEmpty()) // ulovlig verdi
        }
    }


    // check if program crashes when given coordinates outside norway
    @Test
    fun testvalidInputs() {
        val datasource = LocationforecastDataSource
        runBlocking {
            assert(datasource.fetchData(listOf(0.0f, 0.0f)).isNotEmpty()) //Null island
            assert(datasource.run { fetchData(listOf(-79.40631f, 0.3149312f)).isNotEmpty() }) //Antartica
            assert(datasource.fetchData(listOf(59.91333f, 10.73897f)).isNotEmpty()) //oslo
        }
    }

}
