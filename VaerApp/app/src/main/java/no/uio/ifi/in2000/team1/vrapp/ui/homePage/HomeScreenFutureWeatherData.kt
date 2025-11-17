package no.uio.ifi.in2000.team1.vrapp.ui.homePage


import android.annotation.SuppressLint
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import no.uio.ifi.in2000.team1.vrapp.model.locationforecastData.Data
import java.time.LocalDateTime
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

/**
 * Displays a table with weather data entries.
 * Each entry shows time, temperature, and an icon representing the weather condition.
 *
 * @param map A nullable map of string keys to Data objects representing weather data.
 *            If null, no content is displayed.
 */
@Composable
fun ShowWeatherTable(map: Map<String, Data>?) {

    if (map != null) {
        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color.Transparent,
            ), shape = RoundedCornerShape(4.dp)
        ) {


            LazyColumn(modifier = Modifier.padding(8.dp)) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(1.dp)
                            .height(60.dp),

                        elevation = CardDefaults.cardElevation(4.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFD9E4EB),
                        ),
                        shape = RoundedCornerShape(4.dp)
                    ) {


                        Column(
                            modifier = Modifier
                                .fillMaxSize() // Make sure the Column fills the Card
                                .padding(8.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // Header Row
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Tid",
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(start = 5.dp),
                                    textAlign = TextAlign.Left,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = "Temperatur",
                                    style = MaterialTheme.typography.bodyMedium,
                                    // modifier = Modifier.padding(end= 5.dp),
                                    textAlign = TextAlign.Center,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = "Vær",
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(end = 25.dp),
                                    textAlign = TextAlign.Right,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
                items(map.size) { index ->
                    val entry = map.entries.elementAt(index)
                    val time = entry.key
                    val details = entry.value
                    val dataTime = ZonedDateTime.parse(time, DateTimeFormatter.ISO_DATE_TIME)


                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(1.dp)
                            .height(60.dp),

                        elevation = CardDefaults.cardElevation(4.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xffE7F2F8),
                        ),
                        shape = RoundedCornerShape(4.dp)
                    ) {


                        Column(
                            modifier = Modifier
                                .fillMaxSize() // Make sure the Column fills the Card
                                .padding(8.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // Header Row
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 8.dp, top = 8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "${dataTime.hour}:00",
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(start = 5.dp, end = 13.dp),
                                    textAlign = TextAlign.Left
                                )
                                Text(
                                    text = "${details.instant.details.airTemperature}°",
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.weight(1f),
                                    textAlign = TextAlign.Center
                                )

                                DynamicDrawableImage(
                                    details.next1Hours?.summary?.symbolCode ?: "cloudy"
                                )


                            }
                        }
                    }

                }
            }
        }
    }
}

/**
 * Creates a segmented control UI element, allowing the user to toggle between two different modes.
 * The selected mode is highlighted, and clicking on an unselected mode will update the selection.
 *
 * @param selectedMode The currently selected mode, used to determine which segment should be highlighted.
 * @param onModeSelect A lambda function that is triggered when a new mode is selected, passing the new mode as a parameter.
 */
@Composable
fun SegmentedControl(selectedMode: String, onModeSelect: (String) -> Unit) {

    val modes = listOf("Himmel", "Tabell")
    val backgroundColor = Color.White


    // Draw a rounded corner background with selected segment highlighted
    Surface(
        modifier = Modifier.clip(RoundedCornerShape(12.dp)), // Match this to your design's corner radius
        color = backgroundColor
    ) {
        Row(modifier = Modifier.padding(4.dp), Arrangement.Center) { // Spacing between segments
            modes.forEach { mode ->
                val isSelected = selectedMode == mode
                // Animate color changes for smooth transitions
                val segmentColor = animateColorAsState(
                    targetValue = if (isSelected) Color(0xFFB0DBF8) else backgroundColor, label = ""
                )


                Text(
                    text = mode,
                    modifier = Modifier
                        .width(70.dp)
                        .background(
                            color = segmentColor.value, shape = RoundedCornerShape(10.dp)
                        ) // Match this to your design's corner radius
                        .clickable(onClick = { onModeSelect(mode) },
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() })
                        .padding(8.dp),
                    color = Color.Black,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}


fun filterMapByDayAndMonth(
    originalMap: Map<String, Data>, dato: LocalDateTime?
): Map<String, Data> {
    if (dato == null) return emptyMap()

    // Create a formatter for parsing the keys in the map
    val formatter = DateTimeFormatter.ISO_DATE_TIME

    // Filter the map to include only entries where the day and month match `dato`
    return originalMap.filterKeys { key ->
        try {
            val keyDate = LocalDateTime.parse(key, formatter)
            keyDate.dayOfMonth == dato.dayOfMonth && keyDate.month == dato.month
        } catch (e: Exception) {
            false  // In case of parsing error, exclude the key
        }
    }
}

/**
 * Displays a weather forecast screen that allows users to select a day and view weather details
 * for that day using ShowWeatherTable. The details include a scrollable tab row for day selection and an animated
 * transition of weather data table for the selected day.
 *
 * @param forecastMap A map containing string keys that represent date-time information,
 * and Data objects holding weather data associated with these keys.
 */
@SuppressLint("UnusedContentLambdaTargetStateParameter")
@Composable
fun WeatherForecastScreen(forecastMap: Map<String, Data>) {
    val sortedKeys = forecastMap.keys.sorted()
    val currentDateTime =
        sortedKeys.firstOrNull()?.let { LocalDateTime.parse(it, DateTimeFormatter.ISO_DATE_TIME) }
    val days = sortedKeys.map {
        LocalDateTime.parse(
            it, DateTimeFormatter.ISO_DATE_TIME
        ).dayOfWeek.toString()
    }.distinct()

    val backgroundColor = Color(0xFF105C8E)
    var selectedDay by remember { mutableStateOf(days.firstOrNull() ?: "Today") }
    var selectedDate by remember { mutableStateOf(currentDateTime) }


    //val tabColor = Color.Black.copy(alpha = 0.2f).compositeOver(backgroundColor)
    val selectedTabColor =
        Color(0xFFE1E8F9)//Color.Black.copy(alpha = 0.2f).compositeOver(backgroundColor)
    val daysMap = mapOf(
        "MONDAY" to "Mandag",
        "TUESDAY" to "Tirsdag",
        "WEDNESDAY" to "Onsdag",
        "THURSDAY" to "Torsdag",
        "FRIDAY" to "Fredag",
        "SATURDAY" to "Lørdag",
        "SUNDAY" to "Søndag"
    )
    val daysMapIndex = mapOf(
        "MONDAY" to 0,
        "TUESDAY" to 1,
        "WEDNESDAY" to 2,
        "THURSDAY" to 3,
        "FRIDAY" to 4,
        "SATURDAY" to 5,
        "SUNDAY" to 6
    )
    var previousSelectedDayIndex by remember { mutableIntStateOf(daysMapIndex[selectedDay] ?: 0) }
    var currentDayIndex by remember { mutableIntStateOf(daysMapIndex[selectedDay] ?: 0) }



    LaunchedEffect(selectedDay) {
        selectedDate = forecastMap.keys.mapNotNull { key ->
            LocalDateTime.parse(key, DateTimeFormatter.ISO_DATE_TIME)
        }.firstOrNull { it.dayOfWeek.toString() == selectedDay }
    }



    Column {

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 10.dp, end = 10.dp, top = 20.dp, bottom = 7.dp),
            elevation = CardDefaults.cardElevation(4.dp),
            colors = CardDefaults.cardColors(
                containerColor = backgroundColor,
            ),
            shape = RoundedCornerShape(10.dp)
        ) {
            ScrollableTabRow(modifier = Modifier.background(backgroundColor),
                contentColor = contentColorFor(backgroundColor),
                selectedTabIndex = days.indexOf(selectedDay),
                edgePadding = 0.dp,
                indicator = {
                    /*
                    tabPositions ->
                    TabRowDefaults.Indicator(
                        Modifier.tabIndicatorOffset(tabPositions[days.indexOf(selectedDay)]),
                        color = Color.Black  // Use the blue color here
                    )
                     */
                }) {
                days.forEach { day ->
                    Tab(

                        selected = selectedDay == day,
                        onClick = {
                            val newDayIndex = daysMapIndex[day] ?: 0
                            previousSelectedDayIndex = currentDayIndex
                            currentDayIndex = newDayIndex
                            selectedDay = day
                        },
                        modifier = Modifier.background(if (selectedDay == day) selectedTabColor else backgroundColor),
                        text = {
                            Text(
                                text = ((if (day in daysMap) {
                                    daysMap[day]
                                } else {
                                    day
                                }).toString()),
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (selectedDay == day) Color.Black else Color.White
                            )
                        }

                    )
                }
            }
        }


        val mapen = filterMapByDayAndMonth(forecastMap, selectedDate)


        // AnimatedContent to handle transition animation
        AnimatedContent(
            targetState = selectedDate,
            transitionSpec = {
                if (currentDayIndex > previousSelectedDayIndex) {
                    (slideInHorizontally(
                        // Speed up the animation by reducing the duration
                        animationSpec = tween(
                            durationMillis = 200,
                            delayMillis = 0
                        ), // adjust duration as needed
                        initialOffsetX = { fullWidth -> fullWidth }
                    ) + fadeIn(
                        animationSpec = tween(
                            durationMillis = 200,
                            delayMillis = 0
                        )
                    )).togetherWith(
                        slideOutHorizontally(
                            animationSpec = tween(durationMillis = 200, delayMillis = 0),
                            targetOffsetX = { fullWidth -> -fullWidth }
                        ) + fadeOut(animationSpec = tween(durationMillis = 190, delayMillis = 0))
                    )
                } else {
                    (slideInHorizontally(
                        animationSpec = tween(durationMillis = 200, delayMillis = 0),
                        initialOffsetX = { fullWidth -> -fullWidth }
                    ) + fadeIn(
                        animationSpec = tween(
                            durationMillis = 200,
                            delayMillis = 0
                        )
                    )).togetherWith(
                        slideOutHorizontally(
                            animationSpec = tween(durationMillis = 200, delayMillis = 0),
                            targetOffsetX = { fullWidth -> fullWidth }
                        ) + fadeOut(animationSpec = tween(durationMillis = 200, delayMillis = 0))
                    )
                }
            }, label = ""
        ) {
            ShowWeatherTable(mapen)
        }
    }
}