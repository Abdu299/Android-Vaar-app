package no.uio.ifi.in2000.team1.vrapp.model.sunRiseData

import com.google.gson.annotations.SerializedName

data class SunData(
    val copyright: String?,
    val geometry: Geometry?,
    val licenseURL: String?,
    val properties: Properties?,
    val type: String?,
    val `when`: When?
)

data class Geometry(
    val coordinates: List<Double>?,
    val type: String?
)
data class Properties(
    val body: String?,
    val solarmidnight: Solarmidnight?,
    val solarnoon: Solarnoon?,
    val sunrise: Sunrise?,
    val sunset: Sunset?
)
data class Solarmidnight(
    @SerializedName("disc_centre_elevation") val discCentreElevation: Double?,
    val time: String?,
    val visible: Boolean?
)
data class Solarnoon(
    @SerializedName("disc_centre_elevation") val discCentreElevation: Double?,
    val time: String?,
    val visible: Boolean?
)
data class Sunrise(
    val azimuth: Double?,
    val time: String?
)
data class Sunset(
    val azimuth: Double?,
    val time: String?
)
data class When(
    val interval: List<String>?
)