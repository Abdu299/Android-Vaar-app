package no.uio.ifi.in2000.team1.vrapp.viewmodelTest

import androidx.arch.core.executor.testing.InstantTaskExecutorRule

import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.setMain
import no.uio.ifi.in2000.team1.vrapp.model.locationSearch.LocationSearchByCord
import no.uio.ifi.in2000.team1.vrapp.model.locationSearch.LocationSearchByName
import no.uio.ifi.in2000.team1.vrapp.model.locationforecastData.Data
import no.uio.ifi.in2000.team1.vrapp.model.locationforecastData.Details
import no.uio.ifi.in2000.team1.vrapp.model.locationforecastData.Instant
import no.uio.ifi.in2000.team1.vrapp.model.locationforecastData.InstantDetails
import no.uio.ifi.in2000.team1.vrapp.model.locationforecastData.Next12Hours
import no.uio.ifi.in2000.team1.vrapp.model.locationforecastData.Next1Hours
import no.uio.ifi.in2000.team1.vrapp.model.locationforecastData.Next6Hours
import no.uio.ifi.in2000.team1.vrapp.model.locationforecastData.Summary
import no.uio.ifi.in2000.team1.vrapp.data.repository.LocationDataRepository
import no.uio.ifi.in2000.team1.vrapp.ui.homePage.HomePageViewModel
import no.uio.ifi.in2000.team1.vrapp.utilities.NetworkConnectivityService
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TestRule

@OptIn(ExperimentalCoroutinesApi::class)
class ProductDetailsViewModelTest {

    private val repository = mockk<LocationDataRepository>(relaxed = true)
    private val netWork = mockk<NetworkConnectivityService>(relaxed = true)

    private lateinit var viewModel: HomePageViewModel

    @get:Rule
    var rule: TestRule = InstantTaskExecutorRule()
    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        coEvery { netWork.isInternetAvailable()  } returns true
        coEvery { repository.locationSearch(any()) } returns listOf(LocationSearchByName("mocked name","10","60","test",1,"idk"))  // Mock the behavior
        coEvery { repository.reversedLocation(any()) } returns listOf(LocationSearchByCord("mocked name","10","60","test",1,"idk"))  // Mock the behavior
        coEvery { repository.getDetails(any()) } returns mapOf("string" to Data(instant= Instant(details= InstantDetails(airPressureAtSeaLevel=1024.0, airTemperature=9.3, cloudAreaFraction=31.6, relativeHumidity=91.3, windFromDirection=163.9, windSpeed=2.0)), next12Hours= Next12Hours(summary= Summary(symbolCode="cloudy"), details= mapOf()), next1Hours= Next1Hours(summary= Summary(symbolCode="fair_night"), details= Details(precipitationAmount=0.0)), next6Hours= Next6Hours(summary= Summary(symbolCode="partlycloudy_night"), details= Details(precipitationAmount=0.0))))
        viewModel = HomePageViewModel(locationRepo = repository,netWork = netWork)
        Dispatchers.setMain(dispatcher)
    }

    @Test
    fun `Test loading cord by name`() {
        viewModel.getSuggestion("hello")
        dispatcher.scheduler.advanceUntilIdle()
        assert(viewModel.locationSuggestion.value.isNotEmpty())
        println("'getSuggestion' : SUCCESS")
    }
    @Test
    fun `Test loading name by cords`() {
        viewModel.getName(listOf(59.91149f,10.757933f))
        dispatcher.scheduler.advanceUntilIdle()
        assert(viewModel.locationName.value.isNotEmpty())
        println("'getName' : SUCCESS")
    }
    @Test
    fun `Test loading weather `() {
        viewModel.getAllVaer(listOf(59.91149f,10.757933f))
        dispatcher.scheduler.advanceUntilIdle()
        assert(viewModel.allWeather.value.isNotEmpty())

        println("'getAllVaer' : SUCCESS")
    }
}