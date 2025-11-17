package no.uio.ifi.in2000.team1.vrapp.data.dataSources

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.serialization.gson.gson
import no.uio.ifi.in2000.team1.vrapp.model.sunRiseData.SunData
import no.uio.ifi.in2000.team1.vrapp.data.Apikey
import java.time.LocalDateTime


/**
 * data source for the sunrise API
 * @property fetchDataSunRise: takes in a list of coordinates and a day and returns a list of sunrise data
 *
 */
object SunriseDataSource {

    private val apiKey = Apikey.Key.k

    private val client = HttpClient(CIO) {
        install(ContentNegotiation) {
            gson()
        }
        defaultRequest {
            header("X-Gravitee-API-Key", apiKey)
            url("https://gw-uio.intark.uh-it.no/in2000/")

        }
    }

    suspend fun fetchDataSunRise(
        cord: List<Any> = listOf(60.10f, 9.58f),
        day: Int = 0
    ): List<SunData> {
        /*
        this method takes a cord (coordinate) and a day parameter.
        if the day parameter is not set, in this case is 0, the code will return a list of one element containing data for the current date.
        if the day parameter is set, the code will return a list of one element containing data of the day that is X days from the current Date.
         */

        val (lat, lon) = cord
        var theUrl = "weatherapi/sunrise/3.0/sun?lat=$lat&lon=$lon&date=${
            LocalDateTime.now().toString().split("T")[0]
        }&offset=+01:00"

        if (day > 0) {
            theUrl = "weatherapi/sunrise/3.0/sun?lat=$lat&lon=$lon&date=${
                LocalDateTime.now().plusDays(day.toLong()).toString().split("T")[0]
            }&offset=+01:00"
        }
        return try {
            val response = client.get(theUrl)
            if (response.status.value >= 400) {
                return emptyList()
            }

            listOf(response.body<SunData>())

        } catch (e: Exception) {
            emptyList()
        }
    }

}
