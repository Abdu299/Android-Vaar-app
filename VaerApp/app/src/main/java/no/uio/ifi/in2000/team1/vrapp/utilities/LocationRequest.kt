package no.uio.ifi.in2000.team1.vrapp.utilities

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.location.Location
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.google.android.gms.location.FusedLocationProviderClient

interface LocationCallback {

    fun onLocationResult(locationResult: List<Double>?)
    fun onPermissionDenied()
}

/**
 * Provides utilities for requesting and obtaining location data.
 * This object handles requesting location permissions and fetching the last known location.
 */
object LocationRequest {
    private const val CODE = 1000
    fun fetchLocation(
        activity: Activity,
        fusedLocationClient: FusedLocationProviderClient,
        callback: LocationCallback
    ) {
        if (ContextCompat.checkSelfPermission(
                activity,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                activity,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                CODE
            )
        } else {
            fusedLocationClient.lastLocation.addOnSuccessListener { location: Location? ->
                location?.let {
                    val lat = it.latitude
                    val lon = it.longitude
                    callback.onLocationResult(listOf(lat, lon))
                } ?: run {
                    callback.onLocationResult(null)
                }
            }
        }
    }
}