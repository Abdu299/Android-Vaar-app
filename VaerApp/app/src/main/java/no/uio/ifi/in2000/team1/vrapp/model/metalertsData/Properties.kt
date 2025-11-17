package no.uio.ifi.in2000.team1.vrapp.model.metalertsData

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class Properties(
    val area: String?,
    val awarenessResponse: String,
    val awarenessSeriousness: String?,
    @SerializedName("awareness_level")val awarenessLevel: String,
    @SerializedName("awareness_type") val awarenessType: String?,
    val certainty: String?,
    val consequences: String,
    val county: List<String?>?,
    val description: String,
    val event: String?,
    val eventAwarenessName: String?,
    val eventEndingTime: String?,
    val geographicDomain: String?,
    val id: String,
    val instruction: String?,
    val resources: List<Resource>?,
    val riskMatrixColor: String?,
    val severity: String?,
    val title: String,
    val triggerLevel: String?,
    val type: String?
)