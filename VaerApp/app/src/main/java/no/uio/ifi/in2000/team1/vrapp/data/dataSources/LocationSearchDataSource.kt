package no.uio.ifi.in2000.team1.vrapp.data.dataSources

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.gson.gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import no.uio.ifi.in2000.team1.vrapp.model.locationSearch.LocationSearchByCord
import no.uio.ifi.in2000.team1.vrapp.model.locationSearch.LocationSearchByName
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

/**
 * A data source for fetching coordinates of locations from the openstreetmap api
 * @property fetchByName: takes in location name and returns a list of locationSearchByName objects
 * @property fetchByCord: takes in a list of coordinates and returns a list of locationSearchByCord objects
 */
object LocationSearchDataSource {
    private val client =
        HttpClient {
            install(ContentNegotiation) {
                gson()
            }
        }

    suspend fun fetchByName(arg: String): List<LocationSearchByName> {
        val encodedName = withContext(Dispatchers.IO) {
            URLEncoder.encode(arg, StandardCharsets.UTF_8.toString())
        }
        val url =
            "https://nominatim.openstreetmap.org/search?q=$encodedName&format=json&countrycodes=NO"
        return try {
            val response = client.get(url)
            if (response.status.value >= 400) {
                return emptyList()
            }
            response.body<List<LocationSearchByName>>()

        } catch (e: Exception) {
            emptyList()
        }
    }

    //LocationSearchByCord
    suspend fun fetchByCord(
        cord: List<Float> = listOf(
            59.9127f,
            10.746f
        )
    ): List<LocationSearchByCord> {
        val url = "https://nominatim.openstreetmap.org/reverse?lat=${
            String.format(
                "%.3f",
                cord[0]
            )
        }&lon=${String.format("%.3f", cord[1])}&format=json"
        return try {
            val response = client.get(url)
            listOf(response.body<LocationSearchByCord>())

        } catch (e: Exception) {
            emptyList()
        }
    }
}

