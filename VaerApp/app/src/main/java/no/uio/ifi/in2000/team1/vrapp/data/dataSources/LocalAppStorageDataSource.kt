package no.uio.ifi.in2000.team1.vrapp.data.dataSources

import com.google.gson.Gson
import no.uio.ifi.in2000.team1.vrapp.model.locationforecastData.Locationforecast

/**
 * A datasource for reading/writing locally stoed Locationforecast data
 * @property fetchData: takes a string and returns a list of Locationforecast
 */
object LocalAppStorageDataSource {
    private val gson = Gson()
    fun fetchData(strBody: String): List<Locationforecast> {
        return try {

            val response: Locationforecast = gson.fromJson(strBody, Locationforecast::class.java)


            listOf(response)
        } catch (_: Exception) {
            emptyList()
        }
    }
}