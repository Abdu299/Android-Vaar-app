package no.uio.ifi.in2000.team1.vrapp.ui.homePage

import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import no.uio.ifi.in2000.team1.vrapp.model.funfacts.FunFacts
import no.uio.ifi.in2000.team1.vrapp.model.locationSearch.LocationSearchByCord
import no.uio.ifi.in2000.team1.vrapp.model.locationSearch.LocationSearchByName
import no.uio.ifi.in2000.team1.vrapp.model.locationforecastData.Data
import no.uio.ifi.in2000.team1.vrapp.model.metalertsData.Properties
import no.uio.ifi.in2000.team1.vrapp.data.repository.FunFactsRepository
import no.uio.ifi.in2000.team1.vrapp.data.repository.LocationDataRepository
import no.uio.ifi.in2000.team1.vrapp.data.repository.MetalertsRepository
import no.uio.ifi.in2000.team1.vrapp.data.repository.PreferencesRepository
import no.uio.ifi.in2000.team1.vrapp.data.repository.SunRiseRepository
import no.uio.ifi.in2000.team1.vrapp.utilities.GlobalStorageManager
import no.uio.ifi.in2000.team1.vrapp.utilities.NetworkConnectivityService
import no.uio.ifi.in2000.team1.vrapp.utilities.PreferencesManager
import no.uio.ifi.in2000.team1.vrapp.utilities.StorageType


@Suppress("UNCHECKED_CAST")
class HomePageViewModelFactory(netWork: NetworkConnectivityService) :
    ViewModelProvider.Factory {
    private val net = netWork
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return HomePageViewModel(net) as T
    }
}

/**
 * ViewModel for HomePpageScreen
 */
class HomePageViewModel(
    private val netWork: NetworkConnectivityService,
    private val locationRepo: LocationDataRepository = LocationDataRepository(),
    private val alertsRepo: MetalertsRepository = MetalertsRepository(),
    private val sunrise: SunRiseRepository = SunRiseRepository(),
    private val funfactRepo: FunFactsRepository = FunFactsRepository()
) : ViewModel() {

    private var _allWeather: MutableStateFlow<Map<String, Data>> = MutableStateFlow(emptyMap())
    var allWeather: StateFlow<Map<String, Data>> = _allWeather

    private var _currentAlerts: MutableStateFlow<List<Properties>> =
        MutableStateFlow(emptyList())
    var currentAlerts: StateFlow<List<Properties>> = _currentAlerts

    private var _allCurrentAlerts: MutableStateFlow<List<Properties>> =
        MutableStateFlow(emptyList())

    private val _factsState: MutableStateFlow<List<FunFacts>> = MutableStateFlow(emptyList())
    var factsState: StateFlow<List<FunFacts>> = _factsState

    private val _locationSuggestion: MutableStateFlow<List<LocationSearchByName>> =
        MutableStateFlow(emptyList())
    var locationSuggestion: StateFlow<List<LocationSearchByName>> = _locationSuggestion


    private var _localSuggestion: MutableStateFlow<MutableList<String>> =
        MutableStateFlow(mutableListOf())
    var localSuggestion: StateFlow<List<String>> = _localSuggestion

    private val _locationName: MutableStateFlow<List<LocationSearchByCord>> =
        MutableStateFlow(emptyList())
    var locationName: StateFlow<List<LocationSearchByCord>> = _locationName

    var lat = MutableStateFlow(59.9414f).asStateFlow()
    var lon = MutableStateFlow(10.72276f).asStateFlow()
    var sunRise = MutableStateFlow(0.0f).asStateFlow()
    var sunSet = MutableStateFlow(120.0f).asStateFlow()

    private val _error: MutableStateFlow<Int> = MutableStateFlow(0)
    var error: StateFlow<Int> = _error

    /**
     * Retrieves stored location suggestions from local storage.
     */
    private fun getStoredSuggestion() {
        viewModelScope.launch {

            val str = GlobalStorageManager.manager.fetchText("Suggestion", StorageType.CACHE)

            _localSuggestion.value =
                locationRepo.getSuggestionStack(str).reversed().toMutableList()
        }
    }

    /**
     * Stores a new suggestion into local storage and updates the suggestion list.
     * If the suggestion is not already in the list it appends the new suggestion.
     * @param line The suggestion text to store.
     */
    fun storeSuggestion(line: String) {
        viewModelScope.launch {
            if (!localSuggestion.value.contains(line)) {
                GlobalStorageManager.manager.appendText(line, "Suggestion", StorageType.CACHE)
                _localSuggestion.value.add(0, line)
            }
        }
    }

    /**
     * Removes a suggestion from local storage and updates the suggestion list.
     * It fetches the current suggestions, filters out the specified line, and updates the list in storage.
     * @param lineToRemove The text that need to be removed.
     */
    fun removeSuggestion(lineToRemove: String) {
        viewModelScope.launch {

            // Fetch the current suggestions from storage
            val currentText =
                GlobalStorageManager.manager.fetchText("Suggestion", StorageType.CACHE)
            val updatedSuggestions =
                locationRepo.getSuggestionStack(currentText).filter { line ->
                    line != lineToRemove
                }.reversed()
            val newText = updatedSuggestions.joinToString(separator = "\n")

            GlobalStorageManager.manager.storeText(
                newText + "\n",
                "Suggestion",
                StorageType.CACHE
            )

            _localSuggestion.value = updatedSuggestions.toMutableList()
        }
    }

    /**
     * Fetches default weather data from local storage while waiting for api call or there no internet.
     */
    private fun getDefault() {
        viewModelScope.launch {
            val str = GlobalStorageManager.manager.fetchJson("VaerData", StorageType.CACHE)

            _allWeather.value = locationRepo.getDetails(jsonStr = str)

        }
    }

    init {
        if (GlobalStorageManager.isInitialized && PreferencesManager.isInitialized) {
            getDefault()
            lat = PreferencesRepository.lat
            lon = PreferencesRepository.lon
            sunRise = PreferencesRepository.sunRise
            sunSet = PreferencesRepository.sunSet
            getStoredSuggestion()
            getAllVaer(listOf(lat.value, lon.value))
            getCurrentAlerts()
            getTestAlerts()
            loadFunFacts()
            getName(listOf(lat.value, lon.value))
            getSunRise(listOf(lat.value, lon.value))
        }

    }

    /**
     * Fetches location suggestions based on a search text.
     * @param text The text input used for location search.
     */
    fun getSuggestion(text: String) {
        viewModelScope.launch {
            _locationSuggestion.value = locationRepo.locationSearch(text)
        }
    }

    /**
     * Retrieves location name from coordinates.
     * @param cord List of coordinates (lat, lon).
     */
    fun getName(cord: List<Float>) {
        viewModelScope.launch {
            _locationName.value = locationRepo.reversedLocation(cord)
        }
    }

    /**
     * Fetches sunrise and sunset times based on coordinates.
     * @param cord List of coordinates (lat, lon).
     */
    private fun getSunRise(cord: List<Float>) {
        viewModelScope.launch {
            sunrise.fetchSunData(cord)
        }
    }

    /**
     * Fetches all weather data for the given coordinates.
     * It checks network and fetches data accordingly, updating error StateFlow based on the return values of the repository.
     * @param cord List of coordinates (lat, lon).
     */
    fun getAllVaer(cord: List<Float> = listOf(lat.value, lon.value)) {
        // henter værdata for både i framtid og nå
        viewModelScope.launch {
            val temp = locationRepo.getDetails(cord = cord)
            if (temp.isNotEmpty()) {
                _allWeather.value = temp
                _error.value = 0
            } else if (!netWork.isInternetAvailable()) {
                _error.value = 1
            } else {
                _error.value = 2
            }

        }
    }

    /**
     * Displays a snackbar for no internet connectivity.
     * @param s The SnackbarHostState to show the snackbar.
     */
    private fun noInternettSnackBar(s: SnackbarHostState) {
        viewModelScope.launch {
            s.showSnackbar(
                message = "Ingen Internett tilkobling",
                duration = SnackbarDuration.Short
            )
        }
    }

    /**
     * Displays a snackbar for a generic error.
     * @param s The SnackbarHostState to show the snackbar.
     */

    private fun errorSnackBar(s: SnackbarHostState) {
        viewModelScope.launch {
            s.showSnackbar(
                message = "Det oppstår en feil. Prøv igjen senere",
                duration = SnackbarDuration.Short
            )
        }
    }

    /**
     * Determines which snackbar to show based on the current error state.
     * @param s The SnackbarHostState to show the snackbar.
     */
    fun showSnackBar(s: SnackbarHostState) {
        if (_error.value == 1) {
            noInternettSnackBar(s)
        } else if (_error.value == 2) {
            errorSnackBar(s)
        }
    }

    /**
     * Fetches current weather alerts based on current location coordinates.
     */
    fun getCurrentAlerts() {
        // henter farevarsler som er aktive i ditt område
        viewModelScope.launch {
            _currentAlerts.value = alertsRepo.getAlertsHappendToday(
                listOf(
                    lat.value,
                    lon.value
                )
            )
        }
    }

    /**
     * Loads and shuffles fun facts data from the repository.
     */
    private fun loadFunFacts() {
        viewModelScope.launch {
            _factsState.value = funfactRepo.getFacts().shuffled()
        }
    }

    /**
     * Fetches test weather alerts.
     */
    private fun getTestAlerts() {
        viewModelScope.launch {
            _allCurrentAlerts.value = alertsRepo.getTestAlerts()
        }
    }

}

