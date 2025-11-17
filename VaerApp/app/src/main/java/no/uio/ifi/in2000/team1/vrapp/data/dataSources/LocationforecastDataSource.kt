package no.uio.ifi.in2000.team1.vrapp.data.dataSources

import com.google.gson.Gson
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.statement.bodyAsText
import no.uio.ifi.in2000.team1.vrapp.model.locationforecastData.Locationforecast
import no.uio.ifi.in2000.team1.vrapp.data.Apikey
import no.uio.ifi.in2000.team1.vrapp.data.repository.PreferencesRepository
import no.uio.ifi.in2000.team1.vrapp.utilities.GlobalStorageManager
import no.uio.ifi.in2000.team1.vrapp.utilities.PreferencesManager
import no.uio.ifi.in2000.team1.vrapp.utilities.StorageType
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * A datasource for location forecast data.
 * fetches data from the api
 * @property fetchData: takes in coordinates and returns a list of location forecast data and caches it
 *
 */
object LocationforecastDataSource {

    private val gson = Gson()
    private val apiKey = Apikey.Key.k
    private val client =
        HttpClient {
            install(ContentNegotiation) {
                gson
            }
            defaultRequest {
                header("X-Gravitee-API-Key", apiKey)
                url("https://gw-uio.intark.uh-it.no/in2000/")

            }
        }

    suspend fun fetchData(cord: List<Float> = listOf(60.10f, 9.58f)): List<Locationforecast> {
        val (lat, lon) = cord
        return try {

            val response = client.get("weatherapi/locationforecast/2.0/compact?lat=$lat&lon=$lon")

            if (response.status.value >= 400) {
                return emptyList()
            }

            if (GlobalStorageManager.isInitialized && response.status.value in 200..299) {
                GlobalStorageManager.manager.storeJson(
                    response.bodyAsText(),
                    "VaerData",
                    StorageType.CACHE
                )
            }
            val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
            if (PreferencesManager.isInitialized) {
                PreferencesRepository.setLastUpdetedTime(dateFormat.format(Date()))
            }

            val test: Locationforecast =
                gson.fromJson(response.bodyAsText(), Locationforecast::class.java)

            listOf(test)
        } catch (_: Exception) {
            emptyList()
        }
    }
}



