package no.uio.ifi.in2000.team1.vrapp.data.dataSources

import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.header
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import no.uio.ifi.in2000.team1.vrapp.model.metalertsData.ApiManage
import no.uio.ifi.in2000.team1.vrapp.model.metalertsData.Geometry
import no.uio.ifi.in2000.team1.vrapp.model.metalertsData.Properties
import no.uio.ifi.in2000.team1.vrapp.model.metalertsData.When
import no.uio.ifi.in2000.team1.vrapp.model.metalertsData.WeatherData
import no.uio.ifi.in2000.team1.vrapp.data.Apikey

/**
 * Data source for fetching data from the MetAlerts API.
 * @property getWeather: takes in a subdir that's either current or all, and a list of coordinates and returns a list of weather data.
 *
 */

object MetalertsDataSource {
    private val jsonn = Json {
        ignoreUnknownKeys = true // Configure Json to ignore unknown keys
    }
    private val apiKey = Apikey.Key.k

    private val client = HttpClient(CIO) {
        install(ContentNegotiation) {
            jsonn
        }
        defaultRequest {
            header("X-Gravitee-API-Key", apiKey)
            url("https://gw-uio.intark.uh-it.no/in2000/")

        }
    }

    suspend fun getWeather(
        subDir: String = "current",
        cord: List<Float>? = null
    ): List<WeatherData>? {
        val url = if (cord == null) {
            "weatherapi/metalerts/2.0/$subDir.json"
        } else {
            val (lat, lon) = cord
            "weatherapi/metalerts/2.0/$subDir.json?lat=${lat}&lon=${lon}"
        }
        val weatherArray =
            ApiManage.featuresArray(client, url) ?: return null // Here we have data after feature
        return try {
            weatherArray.mapNotNull { part -> //Part is the part of the geometry to the other geometry; that is, it takes every element in the big array

                val geometry: Geometry? = ApiManage.returnGeo(part.jsonObject["geometry"])
                val type: String? = part.jsonObject["type"]?.jsonPrimitive?.content
                val whenVal: When? = ApiManage.returnWhen(part.jsonObject["when"])
                val properties: Properties? =
                    ApiManage.returnProperties(part.jsonObject["properties"])
                if (geometry != null && type != null && whenVal != null && properties != null) {
                    WeatherData(geometry, properties, type, whenVal)
                } else {
                    null
                }

            }
        } catch (e: Exception) {
            return null
        }
    }

}

