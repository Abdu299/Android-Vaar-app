package no.uio.ifi.in2000.team1.vrapp.model.metalertsData

import kotlinx.serialization.Serializable

@Serializable
data class Geometry(
    val coordinates:List<List<List<Double>>>, //remember to get the first element of the first list in ApiManage!
    val type: String
)