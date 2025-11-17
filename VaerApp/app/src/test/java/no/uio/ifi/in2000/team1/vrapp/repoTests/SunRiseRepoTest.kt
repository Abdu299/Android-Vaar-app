package no.uio.ifi.in2000.team1.vrapp.repoTests

import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import no.uio.ifi.in2000.team1.vrapp.model.sunRiseData.Geometry
import no.uio.ifi.in2000.team1.vrapp.model.sunRiseData.Properties
import no.uio.ifi.in2000.team1.vrapp.model.sunRiseData.Solarmidnight
import no.uio.ifi.in2000.team1.vrapp.model.sunRiseData.Solarnoon
import no.uio.ifi.in2000.team1.vrapp.model.sunRiseData.SunData
import no.uio.ifi.in2000.team1.vrapp.model.sunRiseData.Sunrise
import no.uio.ifi.in2000.team1.vrapp.model.sunRiseData.Sunset
import no.uio.ifi.in2000.team1.vrapp.model.sunRiseData.When
import no.uio.ifi.in2000.team1.vrapp.data.dataSources.SunriseDataSource
import no.uio.ifi.in2000.team1.vrapp.data.repository.SunRiseRepository
import org.junit.Before
import org.junit.Test

class SunRiseRepoTest {
    private val ds = mockk<SunriseDataSource>(relaxed = true)
    private lateinit var repo: SunRiseRepository

    @Before
    fun setUp() {
        val midn = Solarmidnight(1.0, "", true)
        val snoon = Solarnoon(2.0, "", true)
        val snri = Sunrise(3.0, "")
        val snst = Sunset(2.0, "")
        val sunprops = Properties("", midn, snoon, snri, snst)
        val geo = Geometry(listOf(2.0, 3.0), "")
        val whn = When(listOf("", ""))
        val sundat = SunData("", geo, "", sunprops, "", whn)
        coEvery { ds.fetchDataSunRise(any()) } returns listOf(sundat, sundat)
        repo = SunRiseRepository()
    }

    @Test
    fun testCrashing() {
        runBlocking {
            repo.fetchSunData()
            repo.fetchSunData(listOf(1.0E8f, 9.9999998E10f))
            assert(true)
        }
    }
}