package no.uio.ifi.in2000.team1.vrapp.data.repository

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import no.uio.ifi.in2000.team1.vrapp.utilities.PreferencesManager

/**
 * repository for Android preferences
 * @property _lat: stored latitude
 * @property _lon: stored longitude
 * @property _sunRise: stored sunrise time
 * @property _storedPlace: stored location
 * @property setStoredPlace: set the location
 * @property setLastUpdetedTime: set the last updated time
 * @property setLat: set the latitude
 * @property setLon: set the longitude
 * @property setSunReise: set the sunrise time
 * @property setSunSet: set the sunset time
 */
object PreferencesRepository {
    /*
    Example of how to add settings and use them:
    Important: Create StateFlows for each setting and create methods to change them.
    Retrieve the StateFlows by calling the variables themselves in the ViewModels (e.g., SettingRepository.usernameStateFlow).

    // *************Example*************
    private val _username = MutableStateFlow(PreferencesManager.getValue("username","User"))
    val username: StateFlow<String> = _username

    fun setUsername(username: String) {
        // Important: remember to cahnge both stateflow and the setting in settings
        PreferencesManager.setValue("username",username) // like this
        _username.value = username
    }

     */
    // *************Example*************

    private val _lastUpdated = MutableStateFlow(PreferencesManager.getValue("lastUpdated", "None"))

    //val lastUpdated: StateFlow<String> = _lastUpdated // if its used
    private val _lat = MutableStateFlow(PreferencesManager.getValue("lat", 59.9414f))
    val lat: StateFlow<Float> = _lat
    private val _lon = MutableStateFlow(PreferencesManager.getValue("lon", 10.72276f))
    val lon: StateFlow<Float> = _lon

    private val _sunRise = MutableStateFlow(PreferencesManager.getValue("sunRise", 0f))
    private val _sunSet = MutableStateFlow(PreferencesManager.getValue("sunSet", 120f))
    val sunRise: StateFlow<Float> = _sunRise
    val sunSet: StateFlow<Float> = _sunSet
    private val _storedPlace =
        MutableStateFlow(PreferencesManager.getValue("lagretSted", "Not available"))
    val storedPlace: StateFlow<String> = _storedPlace

    fun setStoredPlace(time: String) {
        PreferencesManager.setValue("lagretSted", time)
        _storedPlace.value = time
    }

    fun setLastUpdetedTime(time: String) {

        PreferencesManager.setValue("lastUpdated", time)
        _lastUpdated.value = time
    }

    fun setLat(lat: Float) {
        PreferencesManager.setValue("lat", lat) // like this
        _lat.value = lat
    }

    fun setLon(lon: Float) {
        PreferencesManager.setValue("lon", lon) // like this
        _lon.value = lon
    }

    fun setSunReise(sunRise: Float) {
        PreferencesManager.setValue("sunRise", sunRise)
        _sunRise.value = sunRise
    }

    fun setSunSet(sunSet: Float) {
        PreferencesManager.setValue("sunSet", sunSet)
        _sunSet.value = sunSet
    }
}