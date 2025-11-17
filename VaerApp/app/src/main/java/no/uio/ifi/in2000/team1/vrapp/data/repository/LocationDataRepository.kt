package no.uio.ifi.in2000.team1.vrapp.data.repository

import no.uio.ifi.in2000.team1.vrapp.data.dataSources.LocalAppStorageDataSource
import no.uio.ifi.in2000.team1.vrapp.data.dataSources.LocationSearchDataSource
import no.uio.ifi.in2000.team1.vrapp.data.dataSources.LocationforecastDataSource
import no.uio.ifi.in2000.team1.vrapp.model.locationSearch.LocationSearchByCord
import no.uio.ifi.in2000.team1.vrapp.model.locationSearch.LocationSearchByName
import no.uio.ifi.in2000.team1.vrapp.model.locationforecastData.Data
import java.time.LocalDateTime
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.util.Stack

/**
 * Repository for location data
 * @property getDetails: takes in coordinates, json as a strong, day, hour and returns a map of string and data
 * @property locationSearch: takes in a string and returns a list of location search by name
 * @property reversedLocation: takes in a coordinates and returns a list of location search by cord
 * @property getSuggestionStack: takes in a a partially complete lcoation name and returns a stack of locations that might be it
 */
class LocationDataRepository {
    suspend fun getDetails(
        cord: List<Float> = listOf(60.10f, 9.58f),
        jsonStr: String = "",
        day: Int = LocalDateTime.now().dayOfMonth,
        hour: Int = LocalDateTime.now().hour
    ): Map<String, Data> {
        try {

            val metaDetails = if (jsonStr.isBlank()) {
                LocationforecastDataSource.fetchData(cord)
            } else {
                LocalAppStorageDataSource.fetchData(jsonStr)
            }
            val theMap = mutableMapOf<String, Data>()

            metaDetails.forEach { data ->
                data.properties.timeseries.forEach { timex ->
                    val metaTime = ZonedDateTime.parse(timex.time, DateTimeFormatter.ISO_DATE_TIME)
                    if (!(metaTime.dayOfMonth == day && metaTime.hour < hour)) {
                        theMap[timex.time] = timex.data
                    }
                }
            }
            return theMap
        } catch (e: Exception) {
            return emptyMap()
        }
    }

    suspend fun locationSearch(text: String): List<LocationSearchByName> {
        return LocationSearchDataSource.fetchByName(text.replace(" ", ","))
    }

    suspend fun reversedLocation(cord: List<Float>): List<LocationSearchByCord> {
        return LocationSearchDataSource.fetchByCord(cord)

    }

    fun getSuggestionStack(fileContent: String): Stack<String> {
        val stack = Stack<String>()

        fileContent.lineSequence().forEach { line ->
            if (line.isNotBlank()) {
                stack.push(line)
            }
        }
        return stack
    }

}


suspend fun main() {
    val repository = LocationDataRepository()
    println(repository.getDetails())
}


