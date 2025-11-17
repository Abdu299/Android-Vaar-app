package no.uio.ifi.in2000.team1.vrapp.repoTests

import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import no.uio.ifi.in2000.team1.vrapp.model.metalertsData.Geometry
import no.uio.ifi.in2000.team1.vrapp.model.metalertsData.Properties
import no.uio.ifi.in2000.team1.vrapp.model.metalertsData.Resource
import no.uio.ifi.in2000.team1.vrapp.model.metalertsData.When
import no.uio.ifi.in2000.team1.vrapp.model.metalertsData.WeatherData
import no.uio.ifi.in2000.team1.vrapp.data.dataSources.MetalertsDataSource
import no.uio.ifi.in2000.team1.vrapp.data.repository.MetalertsRepository
import org.junit.Before
import org.junit.Test

class MetAlertsRepoTest {
    private val ds = mockk<MetalertsDataSource>(relaxed = true)
    private lateinit var repo: MetalertsRepository

    @Before
    fun setUp() {
        val res = Resource("", "", "")
        val probs = Properties(
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            listOf("", ""),
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            listOf(res, res),
            "",
            "",
            "",
            "",
            ""
        )
        val whn = When(listOf("", ""))
        val geo = Geometry(listOf(listOf(listOf(2.0, 2.0))), "")
        val wDat = WeatherData(geo, probs, "", whn)
        coEvery { ds.getWeather(any()) } returns listOf(wDat, wDat)
        repo = MetalertsRepository()
    }

    @Test
    fun testCrash() {
        runBlocking {
            repo.getAlerts()
            repo.getAlertsHappendToday()
            repo.getAlerts(listOf(2.0f, 1.0f))
            assert(true)
        }
    }

}