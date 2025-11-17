package no.uio.ifi.in2000.team1.vrapp.datasourceTest

import kotlinx.coroutines.runBlocking
import no.uio.ifi.in2000.team1.vrapp.data.dataSources.LocationSearchDataSource
import org.junit.Test

class LocationSearchDataSourceTest {
    @Test
    fun searchbyName() {
        val datasource = LocationSearchDataSource
        runBlocking {
            assert(datasource.fetchByName("Blindern").isNotEmpty())
            assert(datasource.fetchByName("Høvik").isNotEmpty())
            assert(datasource.fetchByName("باشتيهتبهصبه").isEmpty()) // skal ikke krasje
            assert(
                datasource.fetchByName("北京").isEmpty()
            ) // skal ikke søke uten for Norge eller krasje

        }
    }

    @Test
    fun searchbyCord() {
        val datasource = LocationSearchDataSource
        runBlocking {
            assert(datasource.fetchByCord(listOf(60.0f, 10.0f)).isNotEmpty())
            assert(datasource.fetchByCord(listOf(30000.0f, -30000.0f)).isNotEmpty())
        }
    }

}