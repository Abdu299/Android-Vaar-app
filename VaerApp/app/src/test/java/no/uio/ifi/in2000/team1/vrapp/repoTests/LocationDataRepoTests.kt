package no.uio.ifi.in2000.team1.vrapp.repoTests

import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import no.uio.ifi.in2000.team1.vrapp.model.locationforecastData.Data
import no.uio.ifi.in2000.team1.vrapp.model.locationforecastData.Geometry
import no.uio.ifi.in2000.team1.vrapp.model.locationforecastData.Instant
import no.uio.ifi.in2000.team1.vrapp.model.locationforecastData.InstantDetails
import no.uio.ifi.in2000.team1.vrapp.model.locationforecastData.Locationforecast
import no.uio.ifi.in2000.team1.vrapp.model.locationforecastData.Meta
import no.uio.ifi.in2000.team1.vrapp.model.locationforecastData.Properties
import no.uio.ifi.in2000.team1.vrapp.model.locationforecastData.TimeSeries
import no.uio.ifi.in2000.team1.vrapp.model.locationforecastData.Units
import no.uio.ifi.in2000.team1.vrapp.data.dataSources.LocationforecastDataSource
import no.uio.ifi.in2000.team1.vrapp.data.repository.LocationDataRepository
import org.junit.Before
import org.junit.Test

class LocationDataRepoTests {

    private val ds = mockk<LocationforecastDataSource>(relaxed = true)
    private lateinit var repo: LocationDataRepository

    @Before
    fun setUp() {
        coEvery { ds.fetchData(any()) } returns listOf(
            Locationforecast(
                "type",
                Geometry("type", listOf(0.0, 0.0)),
                Properties(
                    Meta("string", Units("a", "a", "b", "c", "d", "e", "e")),
                    listOf(
                        TimeSeries(
                            "time",
                            Data(
                                Instant(InstantDetails(0.0, 0.0, 0.0, 0.0, 0.0, 0.0)),
                                null, null, null
                            )
                        )
                    )
                )
            ),
            Locationforecast(
                "type",
                Geometry("type", listOf(0.0, 0.0)),
                Properties(
                    Meta("string", Units("a", "a", "b", "c", "d", "e", "e")),
                    listOf(
                        TimeSeries(
                            "time",
                            Data(
                                Instant(InstantDetails(0.0, 0.0, 0.0, 0.0, 0.0, 0.0)),
                                null, null, null
                            )
                        )
                    )
                )
            ),
            Locationforecast(
                "type",
                Geometry("type", listOf(0.0, 0.0)),
                Properties(
                    Meta("string", Units("a", "a", "b", "c", "d", "e", "e")),
                    listOf(
                        TimeSeries(
                            "time",
                            Data(
                                Instant(InstantDetails(0.0, 0.0, 0.0, 0.0, 0.0, 0.0)),
                                null, null, null
                            )
                        )
                    )
                )
            ),
            Locationforecast(
                "type",
                Geometry("type", listOf(0.0, 0.0)),
                Properties(
                    Meta("string", Units("a", "a", "b", "c", "d", "e", "e")),
                    listOf(
                        TimeSeries(
                            "time",
                            Data(
                                Instant(InstantDetails(0.0, 0.0, 0.0, 0.0, 0.0, 0.0)),
                                null, null, null
                            )
                        )
                    )
                )
            ),
            Locationforecast(
                "type",
                Geometry("type", listOf(0.0, 0.0)),
                Properties(
                    Meta("string", Units("a", "a", "b", "c", "d", "e", "e")),
                    listOf(
                        TimeSeries(
                            "time",
                            Data(
                                Instant(InstantDetails(0.0, 0.0, 0.0, 0.0, 0.0, 0.0)),
                                null, null, null
                            )
                        )
                    )
                )
            ),

            )
        repo = LocationDataRepository()
    }

    @Test
    fun testRunning() {
        runBlocking {
            repo.locationSearch("where")
            repo.getDetails()
            repo.reversedLocation(listOf(0f, 0f))
            assert(true)
        }

    }
}