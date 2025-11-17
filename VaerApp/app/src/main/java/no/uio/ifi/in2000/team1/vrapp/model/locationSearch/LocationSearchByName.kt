package no.uio.ifi.in2000.team1.vrapp.model.locationSearch

import com.google.gson.annotations.SerializedName


data class LocationSearchByName(
    @SerializedName("display_name") val displayName: String,
    val lat: String,
    val lon: String,
    val name: String,
    @SerializedName("place_id") val placeId: Int,
    val type: String
)