package no.uio.ifi.in2000.team1.vrapp.model.locationforecastData

import com.google.gson.annotations.SerializedName


data class Locationforecast(
    val type: String,
    val geometry: Geometry,
    val properties: Properties
)

data class Geometry(
    val type: String,
    val coordinates: List<Double>
)

data class Properties(
    val meta: Meta,
    val timeseries: List<TimeSeries>
)

data class Meta(
    @SerializedName("updated_at") val updatedAt: String,
    val units: Units
)

data class Units(
    @SerializedName("air_pressure_at_sea_level") val airPressureAtSeaLevel: String,
    @SerializedName("air_temperature") val airTemperature: String,
    @SerializedName("cloud_area_fraction") val cloudAreaFraction: String,
    @SerializedName("precipitation_amount") val precipitationAmount: String,
    @SerializedName("relative_humidity") val relativeHumidity: String,
    @SerializedName("wind_from_direction") val windFromDirection: String,
    @SerializedName("wind_speed") val windSpeed: String
)

data class TimeSeries(
    val time: String,
    val data: Data
)

data class Data(
    val instant: Instant,
    @SerializedName("next_12_hours") val next12Hours: Next12Hours?,
    @SerializedName("next_1_hours") val next1Hours: Next1Hours?,
    @SerializedName("next_6_hours") val next6Hours: Next6Hours?
)

data class Instant(
    val details: InstantDetails
)

data class InstantDetails(
    @SerializedName("air_pressure_at_sea_level") val airPressureAtSeaLevel: Double,
    @SerializedName("air_temperature") val airTemperature: Double,
    @SerializedName("cloud_area_fraction") val cloudAreaFraction: Double,
    @SerializedName("relative_humidity") val relativeHumidity: Double,
    @SerializedName("wind_from_direction") val windFromDirection: Double,
    @SerializedName("wind_speed") val windSpeed: Double
)

data class Next12Hours(
    val summary: Summary,
    val details: Map<String, Any> = emptyMap()
)

data class Next1Hours(
    val summary: Summary,
    val details: Details
)

data class Next6Hours(
    val summary: Summary,
    val details: Details
)

data class Summary(
    @SerializedName("symbol_code")  val symbolCode: String
)

data class Details(
    @SerializedName("precipitation_amount") val precipitationAmount: Double?
)
