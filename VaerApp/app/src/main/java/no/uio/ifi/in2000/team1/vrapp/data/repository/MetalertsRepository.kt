package no.uio.ifi.in2000.team1.vrapp.data.repository


import no.uio.ifi.in2000.team1.vrapp.data.dataSources.MetalertsDataSource
import no.uio.ifi.in2000.team1.vrapp.model.metalertsData.Properties
import no.uio.ifi.in2000.team1.vrapp.model.metalertsData.When
import java.time.LocalDateTime
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

/**
 * Repository for metalerts
 * @property getAlerts returns a map of time and properties for the given lat and lon and subDir
 * @property getTestAlerts returns a list of test properties for the given lat and lon and subDir
 * @property getAlertsHappendToday returns a list of properties for the given lat and lon and subDir that happened today
 */
class MetalertsRepository {

    //this method returns a map of time and properties for the given lat and lon
    suspend fun getAlerts(
        cord: List<Float>? = null,
        subDir: String = "all"
    ): MutableMap<When, Properties> {
        try {

            val map = mutableMapOf<When, Properties>()

            if (cord == null) {
                return map
            }

            val weatherlist = MetalertsDataSource.getWeather(subDir, cord) ?: return map


            weatherlist.forEach { del ->
                map[del.whenX] = del.properties

            }
            return map
        } catch (e: Exception) {
            return mutableMapOf()
        }
    }


    suspend fun getTestAlerts(
        cord: List<Float>? = null,
        subDir: String = "test"
    ): List<Properties> {
        try {

            val map = mutableListOf<Properties>()


            val weatherlist = MetalertsDataSource.getWeather(subDir, cord) ?: return map


            weatherlist.forEach { del ->
                map.add(del.properties)

            }
            return map
        } catch (e: Exception) {
            return emptyList()
        }
    }

    /*
    this method will return all the alerts that happened in the given lat and lon in the current day.
    this method can retrn all the alerts that happened today in the current hour by setting the hourOn parameter to ture.
     */
    suspend fun getAlertsHappendToday(
        cord: List<Float>? = null,
        hourOn: Boolean = false
    ): List<Properties> {
        try {

            val map = mutableListOf<Properties>()

            val weatherlist = MetalertsDataSource.getWeather(cord = cord) ?: return map
            //println(weatherlist)
            weatherlist.forEach { del ->

                val times =
                    ZonedDateTime.parse(del.whenX.interval[0], DateTimeFormatter.ISO_DATE_TIME)

                if (times.dayOfMonth >= LocalDateTime.now().dayOfMonth) {
                    //println(times.dayOfMonth)
                    if (!hourOn) {
                        map.add(del.properties)
                    } else {
                        if (times.hour == LocalDateTime.now().hour) {
                            map.add(del.properties)
                        }
                    }
                }


            }
            return map
        } catch (e: Exception) {
            return emptyList()
        }
    }

}

suspend fun main() {
    val r = LocationDataRepository()
    println(r.getDetails(jsonStr = "uqihjdasbd"))
}


