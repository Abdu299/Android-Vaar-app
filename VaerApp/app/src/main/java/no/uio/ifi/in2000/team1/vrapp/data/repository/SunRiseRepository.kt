package no.uio.ifi.in2000.team1.vrapp.data.repository

import no.uio.ifi.in2000.team1.vrapp.data.dataSources.SunriseDataSource.fetchDataSunRise
import no.uio.ifi.in2000.team1.vrapp.utilities.PreferencesManager
import java.time.OffsetDateTime

/**
 * Repository for sunrise and sunset data
 * @property extractHourAndMinute extracts hour and minute from given string and return them a s a pair of int
 * @property fetchSunData fetches sunrise and sunset data of a coordinate from sunrise data source. changed stored sunrise/sunset data
 */
class SunRiseRepository {

    private fun extractHourAndMinute(isoDateTime: String): Pair<Int, Int> {
        val dateTime = OffsetDateTime.parse(isoDateTime)
        return Pair(dateTime.hour, dateTime.minute)
    }


    suspend fun fetchSunData(cord: List<Float> = listOf(60.10f, 9.58f)): List<Float> {
        val sunDataList = fetchDataSunRise(cord)
        if (sunDataList.isEmpty()) {
            return emptyList()
        }
        val sunsetS = sunDataList[0].properties?.sunset?.time ?: return listOf()
        val sunriseS = sunDataList[0].properties?.sunrise?.time ?: return listOf()

        val (hourSet, minuteSet) = extractHourAndMinute(sunsetS)
        val sunSetF = "$hourSet.$minuteSet".toFloat()

        val (hourRise, minuteRise) = extractHourAndMinute(sunriseS)
        val sunRiseF = "$hourRise.$minuteRise".toFloat()

        if (PreferencesManager.isInitialized) {
            PreferencesRepository.setSunReise(sunRiseF * 10)
            PreferencesRepository.setSunSet(sunSetF * 10)
        }

        return listOf(sunRiseF, sunSetF)
    }
}
