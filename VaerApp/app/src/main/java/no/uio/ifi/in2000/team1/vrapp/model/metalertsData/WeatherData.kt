package no.uio.ifi.in2000.team1.vrapp.model.metalertsData

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WeatherData(
    val geometry: Geometry,
    val properties: Properties,
    val type: String,
    @SerialName("when")
    val whenX: When
)
