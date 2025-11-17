package no.uio.ifi.in2000.team1.vrapp.model.locationSearch

import com.google.gson.annotations.SerializedName

data class LocationSearchByCord(
    //val address: Address,
    //val addresstype: String,
    //val boundingbox: List<String>,
    //val `class`: String,
    @SerializedName("display_name") val displayName: String,
    //val importance: Double,
    val lat: String,
    val lon: String,
    val name: String,
    //val osm_id: Int,
    //val osm_type: String,
    @SerializedName("place_id") val placeId: Int,
    //val place_rank: Int,
    val type: String
)

