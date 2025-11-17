package no.uio.ifi.in2000.team1.vrapp.model.metalertsData

import kotlinx.serialization.Serializable

@Serializable
data class Resource(
    val description: String,
    val mimeType: String,
    val uri: String
)