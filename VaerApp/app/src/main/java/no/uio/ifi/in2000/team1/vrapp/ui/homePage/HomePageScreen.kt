@file:Suppress("NAME_SHADOWING")

package no.uio.ifi.in2000.team1.vrapp.ui.homePage

import android.annotation.SuppressLint
import android.content.res.Resources
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.zIndex
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import kotlinx.coroutines.delay
import no.uio.ifi.in2000.team1.vrapp.R
import no.uio.ifi.in2000.team1.vrapp.data.repository.PreferencesRepository
import no.uio.ifi.in2000.team1.vrapp.model.funfacts.FunFacts
import no.uio.ifi.in2000.team1.vrapp.model.funfacts.findFatherCat
import no.uio.ifi.in2000.team1.vrapp.model.locationforecastData.Data
import no.uio.ifi.in2000.team1.vrapp.model.metalertsData.Properties
import no.uio.ifi.in2000.team1.vrapp.utilities.NetworkConnectivityService
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

/**
 * Displays the main home page screen and handling UI states.
 * @param navController Controls navigation between composables.
 * @param snackbarHostState Manages snackbar notifications.
 * @param netWork Provides network connectivity checks.
 * @param viewModel Holds and manages UI-related data .
 */
@Composable
fun HomePageScreen(
    navController: NavController,
    snackbarHostState: SnackbarHostState,
    netWork: NetworkConnectivityService,
    viewModel: HomePageViewModel = viewModel(factory = HomePageViewModelFactory(netWork))
) {
    val lat by viewModel.lat.collectAsState()
    val lon by viewModel.lon.collectAsState()
    //val last by SettingsRepository.lastUpdated.collectAsState() // date of last update
    val weather by viewModel.allWeather.collectAsState() // All weather data in the future
    //val testAlert by viewModel.allCurrentAlerts.collectAsState()
    val funFacts by viewModel.factsState.collectAsState()
    val fact by remember { mutableStateOf(funFacts[0]) }
    val nowAlert by viewModel.currentAlerts.collectAsState()
    val sunRise = viewModel.sunRise.collectAsState()
    val sunSet = viewModel.sunSet.collectAsState()
    val errors by viewModel.error.collectAsState()
    val isLoading = remember { mutableStateOf(false) }

    LaunchedEffect(lat, lon) {
        viewModel.getAllVaer(listOf(lat, lon))
    }
    LaunchedEffect(errors) {
        if (errors != 0) {
            viewModel.showSnackBar(snackbarHostState)
        } else {
            viewModel.getAllVaer(listOf(lat, lon))
            viewModel.getCurrentAlerts()
        }
    }

    if (weather.isNotEmpty()) {
        val translator = Translator(
            sunRise.value,
            sunSet.value,
            (LocalDateTime.parse(
                weather.keys.toList()[0],
                DateTimeFormatter.ISO_DATE_TIME
            ).hour).toFloat() * 10f
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .zIndex(99f)
        ) {
            // SwipeableWeatherBox as the background content
            SwipeableWeatherBox(
                vaer = weather,
                fact = fact,
                nowAlret = nowAlert,
                navController = navController,
                translator = translator,
                viewModel = viewModel
            )

            // Refresh Button Box aligned to the top center
            AnimatedVisibility(
                visible = errors != 0, // Adjust based on your visibility logic
                enter = slideInVertically(
                    // Slide in from the top
                    initialOffsetY = { -40 }
                ),
                exit = slideOutVertically(
                    // Slide out to the top
                    targetOffsetY = { -40 }
                ),
                modifier = Modifier.align(Alignment.TopCenter)
            ) {

                Button(
                    modifier = Modifier
                        .padding(top = 62.dp)
                        .width(120.dp)
                        .height(35.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xff008000)),
                    onClick = {
                        isLoading.value = true
                        viewModel.getAllVaer()
                    }
                ) {
                    if (isLoading.value) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp), // Adjust size to your needs
                            color = Color.White
                        )
                    } else {
                        Text("Oppdater", color = Color.White)
                    }
                }

                if (isLoading.value) {
                    LaunchedEffect(key1 = isLoading.value) {
                        delay(3000)
                        isLoading.value = false
                        if (errors != 0) {
                            viewModel.showSnackBar(snackbarHostState)
                        }
                    }
                }
            }
        }
    } else {
        viewModel.getAllVaer(listOf(59.91273f, 10.74609f))
    }
}


/**
 * Displays a swipeable box containing weather information, alerts, and a fun fact.
 * @param vaer Map of date-time strings to weather data.
 * @param fact Represents a fun fact.
 * @param nowAlret List of current weather alerts.
 * @param navController Controls navigation between composables.
 * @param translator Helper for time conversions.
 * @param viewModel Holds and manages UI-related data.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SwipeableWeatherBox(
    vaer: Map<String, Data>,
    fact: FunFacts,
    nowAlret: List<Properties>,
    navController: NavController,
    translator: Translator,
    viewModel: HomePageViewModel
) {
    var canScroll by remember { mutableStateOf(true) }
    var showStoredSug by remember { mutableStateOf(true) }
    val storedSuggestion by viewModel.localSuggestion.collectAsState()
    var itemIndex by remember { mutableIntStateOf(0) }
    var itemPos by remember { mutableFloatStateOf(0f) }
    var mode by remember { mutableStateOf("Himmel") }
    var color by remember { mutableStateOf(Color(Color.Black.toArgb())) }
    val items = vaer.keys.toList()
    val suggestion by viewModel.locationSuggestion.collectAsState()
    val name by viewModel.locationName.collectAsState()
    var fontColor by remember { mutableStateOf(Color(Color.DarkGray.toArgb())) }
    val lagretSted by PreferencesRepository.storedPlace.collectAsState()
    var query by remember { mutableStateOf("") }
    var placeholder by remember {
        mutableStateOf("")
    }
    var isActive by remember { mutableStateOf(false) }
    Box {
        itemPos = scrollingGradientBackground(translator, canScroll = canScroll)
        itemIndex = (itemPos / 10).toInt()

        Box(
            modifier = Modifier
                .fillMaxSize()
        ) {
            val windSpeed = vaer[items[itemIndex]]!!.instant.details.windSpeed
            val wind = when {
                windSpeed <= 0.2 -> "Stille"
                windSpeed <= 1.5 -> "Flau vind"
                windSpeed <= 3.3 -> "Svak vind"
                windSpeed <= 5.4 -> "Lett bris"
                windSpeed <= 7.9 -> "Laber bris"
                windSpeed <= 10.7 -> "Frisk bris"
                windSpeed <= 13.8 -> "Liten kuling"
                windSpeed <= 17.1 -> "Stiv kuling"
                windSpeed <= 20.7 -> "Sterk kuling"
                windSpeed <= 24.4 -> "Liten storm"
                windSpeed <= 28.4 -> "Full storm"
                windSpeed <= 32.6 -> "Sterk storm"
                else -> "Orkan"
            }
            color = Color(0xFFB0DBF8)
            fontColor = when {
                vaer[items[itemIndex]]!!.instant.details.airTemperature <= 3 -> Color.DarkGray
                vaer[items[itemIndex]]!!.instant.details.airTemperature <= 10 -> Color.DarkGray
                else -> Color.White
            }




            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally

            ) {
                SearchBar(
                    modifier = if (!isActive) {
                        Modifier
                            .height(48.dp)
                            .padding(0.dp, 0.dp, 0.dp, 0.dp)
                    } else {
                        Modifier.padding(0.dp, 0.dp, 0.dp, 0.dp)
                    },
                    placeholder = {
                        Text(color = Color.Gray,
                            style = MaterialTheme.typography.bodyMedium,

                            text = placeholder.ifBlank {
                                if (name.isNotEmpty()) {
                                    if (name[0].name != "") {
                                        name[0].name
                                    } else {
                                        PreferencesRepository.setStoredPlace(
                                            extractBeforeFourthComma(
                                                name[0].displayName
                                            )
                                        )
                                        extractBeforeFourthComma(name[0].displayName)
                                    }
                                } else {
                                    lagretSted
                                }

                            }
                        )
                    },
                    query = query,
                    onQueryChange = {
                        query = it
                        showStoredSug = if (query.length >= 2) {
                            viewModel.getSuggestion(query)
                            false
                        } else {
                            true
                        }
                    },
                    onSearch = {
                        if (suggestion.isNotEmpty()) {
                            viewModel.getAllVaer(
                                listOf(
                                    suggestion[0].lat.toFloat(),
                                    suggestion[0].lon.toFloat()
                                )
                            )
                            query = ""
                            isActive = !isActive
                            placeholder = suggestion[0].name.ifBlank {
                                suggestion[0].displayName
                            }
                        }
                    },
                    active = isActive,
                    onActiveChange = {
                        isActive = it

                    },
                    leadingIcon = {
                        Icon(imageVector = Icons.Default.Search, contentDescription = "Seach icon")
                    },
                    trailingIcon = {
                        if (isActive) {
                            Icon(
                                modifier = Modifier.clickable(onClickLabel = "Trykk for å søke") {
                                    if (query.isNotEmpty()) {
                                        query = ""
                                    } else {
                                        isActive = false
                                    }
                                },
                                imageVector = Icons.Default.Close, contentDescription = "Seach icon"
                            )
                        }
                    }
                ) {

                    Box(modifier = Modifier.zIndex(100f)) {

                        LazyColumn {
                            if (showStoredSug || query.length < 2) {
                                items(storedSuggestion) {
                                    val (name, lat, lon) = it.split(";")
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(40.dp)

                                    ) {
                                        Row(

                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(start = 20.dp, top = 6.dp, bottom = 5.dp)
                                        ) {
                                            Text(text = extractBeforeFourthComma(name).replace(
                                                "-",
                                                ","
                                            ),
                                                style = MaterialTheme.typography.bodyMedium,
                                                modifier = Modifier
                                                    .clickable(onClickLabel = "Trykk for å velge sted") {

                                                        viewModel.getAllVaer(
                                                            listOf(
                                                                lat.toFloat(),
                                                                lon.toFloat()
                                                            )
                                                        )
                                                        query = ""
                                                        isActive = !isActive
                                                        placeholder =
                                                            extractBeforeFourthComma(name).replace(
                                                                "-",
                                                                ","
                                                            )
                                                        viewModel.removeSuggestion(it)
                                                        viewModel.storeSuggestion(it)
                                                    }
                                                    .weight(1f))
                                            IconButton(
                                                onClick = {
                                                    viewModel.removeSuggestion(it)
                                                }
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Close,
                                                    contentDescription = "Close Icon",
                                                    modifier = Modifier.size(20.dp)  // Set size of the icon if needed
                                                )
                                            }

                                        }
                                    }
                                    HorizontalDivider(
                                        thickness = 1.dp,
                                        color = Color.LightGray
                                    ) // Add a thin line between items
                                }
                            } else {
                                items(suggestion) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(40.dp)
                                            .clickable(onClickLabel = "Trykk for å velge sted") {
                                                viewModel.storeSuggestion(
                                                    "${
                                                        extractBeforeFourthComma(
                                                            it.displayName
                                                        ).replace(",", "-")
                                                    };${it.lat};${it.lon}"
                                                )
                                                viewModel.getAllVaer(
                                                    listOf(
                                                        it.lat.toFloat(),
                                                        it.lon.toFloat()
                                                    )
                                                )
                                                query = ""
                                                isActive = !isActive
                                                placeholder = it.name.ifBlank {
                                                    it.displayName
                                                }
                                                showStoredSug = true
                                            }
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(start = 20.dp, top = 11.dp)
                                        ) {
                                            Text(
                                                text = extractBeforeFourthComma(it.displayName),
                                                style = MaterialTheme.typography.bodyMedium,
                                                modifier = Modifier.weight(1f)
                                            )
                                        }
                                    }

                                    HorizontalDivider(
                                        thickness = 1.dp,
                                        color = Color.LightGray
                                    ) // Add a thin line between items
                                }
                            }
                        }
                    }
                }

                VisFareVarsler(nowAlret)
                Row(
                    modifier = Modifier
                        .padding(8.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {

                    SegmentedControl(selectedMode = mode, onModeSelect = { mode = it })
                }
                when (mode) {
                    "Himmel" -> {
                        canScroll = true

                        Row {

                            TemperatureTimeCard(
                                vaer[items[itemIndex]]!!.instant.details.airTemperature,
                                items[itemIndex],
                                Color.White
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 30.dp, vertical = 10.dp)
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.End,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = wind,
                                        color = Color.White,
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                    DynamicDrawableImage(
                                        vaer[items[itemIndex]]?.next1Hours?.summary?.symbolCode
                                            ?: "cloudy"
                                    )

                                }

                            }

                        }
                        MyBoxWithConditionalIcon(itemIndex)

                    }

                    "Tabell" -> {
                        canScroll = false
                        WeatherForecastScreen(vaer)
                    }
                }

            }

        }


        // Overlay Box, shown on top of LazyRow
        if (!isActive && canScroll) {
            LinearProgressIndicator(
                progress = { itemPos / 240f },
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .height(4.dp)
                    .zIndex(99f),
                color = Color.Gray,
                trackColor = Color.DarkGray
            )
            BottomExpandableCard(
                modifier = Modifier.align(Alignment.BottomCenter),
                fact,
                color,
                navController
            )
        }

    }
}

/**
 * Displays a card showing temperature and time information.
 * @param temperature The temperature value to display.
 * @param currentTime The current time in ISO8601 string format.
 * @param fontColor Color to use for text displaying.
 */
@Composable
fun TemperatureTimeCard(temperature: Double, currentTime: String, fontColor: Color) {

    val zone = ZonedDateTime.parse(currentTime)
    val today = LocalDate.now()
    val tomorrow = today.plusDays(1)
    val currentDay = zone.toLocalDate()
    val dayLabel = when (currentDay) {
        today -> "I dag"
        tomorrow -> "I morgen"
        else -> zone.dayOfWeek.getDisplayName(TextStyle.FULL, Locale.getDefault())
    }
    val padding = when (currentDay) {
        today -> 30.dp
        tomorrow -> if (zone.hour >= 10) {
            25.dp
        } else {
            29.dp
        }

        else -> 22.dp
    }
    Box(
        modifier = Modifier
            .background(Color.Transparent)
            .padding(padding, 10.dp)
    ) {

        Column {

            Text(
                text = "$dayLabel ${zone.hour}:00",
                style = MaterialTheme.typography.bodyMedium,
                color = fontColor
            )
            Text(
                text = "${temperature.toInt()}°",
                style = MaterialTheme.typography.displayLarge,
                fontWeight = FontWeight.SemiBold,
                color = fontColor,
                modifier = Modifier.align(Alignment.CenterHorizontally) // Ensure this is always centered
            )

        }
    }
}

@Composable
@SuppressLint("DiscouragedApi")
fun DynamicDrawableImage(resourceName: String) {
    val context = LocalContext.current
    val resources: Resources = context.resources
    val packageName: String = context.packageName
    val resourceId: Int = resources.getIdentifier(resourceName, "drawable", packageName)

    if (resourceId != 0) { // Resource found
        Image(
            painter = painterResource(id = resourceId),
            contentDescription = resourceName.replace("_", " "),
            modifier = Modifier.size(75.dp) // Set specific width and height
        )
    } else {
        Image(
            painter = painterResource(
                id = resources.getIdentifier(
                    resourceName,
                    "drawable",
                    "cloudy"
                )
            ), contentDescription = "No Data"
        )
    }
}

@Composable
fun rememberArrowForwardIos(): ImageVector {
    return remember {
        ImageVector.Builder(
            name = "arrow_forward_ios",
            defaultWidth = 40.0.dp,
            defaultHeight = 40.0.dp,
            viewportWidth = 40.0f,
            viewportHeight = 40.0f
        ).apply {
            path(
                fill = SolidColor(Color.Black),
                fillAlpha = 1f,
                stroke = null,
                strokeAlpha = 1f,
                strokeLineWidth = 1.0f,
                strokeLineCap = StrokeCap.Butt,
                strokeLineJoin = StrokeJoin.Miter,
                strokeLineMiter = 1f,
                pathFillType = PathFillType.NonZero
            ) {
                moveTo(11.75f, 35.125f)
                quadToRelative(-0.5f, -0.5f, -0.5f, -1.208f)
                quadToRelative(0f, -0.709f, 0.5f, -1.209f)
                lineToRelative(12.792f, -12.75f)
                lineTo(11.75f, 7.167f)
                quadToRelative(-0.5f, -0.5f, -0.5f, -1.188f)
                quadToRelative(0f, -0.687f, 0.5f, -1.229f)
                quadToRelative(0.5f, -0.5f, 1.208f, -0.521f)
                quadToRelative(0.709f, -0.021f, 1.209f, 0.521f)
                lineToRelative(14.291f, 14.292f)
                quadToRelative(0.209f, 0.208f, 0.313f, 0.416f)
                quadToRelative(0.104f, 0.209f, 0.104f, 0.5f)
                quadToRelative(0f, 0.25f, -0.104f, 0.48f)
                quadToRelative(-0.104f, 0.229f, -0.313f, 0.437f)
                lineTo(14.167f, 35.167f)
                quadToRelative(-0.5f, 0.5f, -1.209f, 0.479f)
                quadToRelative(-0.708f, -0.021f, -1.208f, -0.521f)
                close()
            }
        }.build()
    }
}

/**
 * Creates a box that display arrows based on the scroll position.
 * @param firstVisibleItemIndex Index of the first visible item .
 */
@Composable
fun MyBoxWithConditionalIcon(firstVisibleItemIndex: Int) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        if (firstVisibleItemIndex == 0) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {
                Icon(
                    imageVector = rememberArrowForwardIos(),
                    contentDescription = "Forward Arrow",
                    tint = Color(0xFFB1B1A0)
                )
            }
        } else if (firstVisibleItemIndex >= 22) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {
                Icon(
                    imageVector = rememberArrowForwardIos(),
                    contentDescription = "Back Arrow",
                    tint = Color(0xFFB1B1A0),
                    modifier = Modifier.graphicsLayer(
                        rotationZ = 180f
                    )
                )
            }
        } else {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {
                Icon(
                    imageVector = rememberArrowForwardIos(),
                    contentDescription = "Back Arrow",
                    tint = Color(0xFFB1B1A0),
                    modifier = Modifier.graphicsLayer(
                        rotationZ = 180f
                    )
                )
                // Assuming you want another icon or composable here to justify the use of SpaceBetween
                Icon(
                    imageVector = rememberArrowForwardIos(),
                    contentDescription = "Forward Arrow",
                    tint = Color(0xFFB1B1A0)
                )
            }
        }
    }
}

/**
 * Displays alert information .
 * @param naaAlert List of current alerts to be displayed.
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun VisFareVarsler(naaAlert: List<Properties>) {
    BoxWithConstraints(
        modifier = Modifier.fillMaxWidth()
    ) {
        val screenWidth = maxWidth
        val itemWidth = (LocalConfiguration.current.screenWidthDp - 80).dp
        val initialPadding = (screenWidth - itemWidth) / 2

        val state = rememberLazyListState()

        Box(modifier = Modifier.fillMaxWidth()) {
            if (naaAlert.isNotEmpty()) {
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    state = state,
                    contentPadding = PaddingValues(start = initialPadding, end = initialPadding),
                    flingBehavior = rememberSnapFlingBehavior(lazyListState = state),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    items(naaAlert) { alert ->
                        ExpandableCard(alert)
                    }
                }
            } else {
                Box(
                    modifier = Modifier
                        .padding(14.dp)
                        .graphicsLayer(alpha = 0f)
                ) {
                    Text(
                        text = "Ingen farevarsler i min område nå",
                        fontSize = 18.sp,
                    )
                }
            }
        }
    }
}

fun extractBeforeFourthComma(input: String): String {
    val parts = input.split(",")
    return if (parts.size >= 4) {
        parts.take(3)
            .joinToString(",")  // Take the first four elements and join them, excluding the part after the fourth comma
    } else {
        input  // Return the original string if there are fewer than four commas
    }
}

/**
 * Displays an expandable card with a fun fact .
 * @param modifier Modifiers to adjust the composable's layout and behavior.
 * @param funFact The fun fact to display.
 * @param color Background color for the card.
 * @param navController Controls navigation between composables.
 */

@Composable
fun BottomExpandableCard(
    modifier: Modifier = Modifier,
    funFact: FunFacts,
    color: Color = MaterialTheme.colorScheme.primaryContainer,
    navController: NavController
) {
    var isVisible by remember { mutableStateOf(true) }
    val rotationAngle by animateFloatAsState(targetValue = if (isVisible) 180f else 0f, label = "")
    val animationDuration = 300 // animation duration
    val interactionSource = remember { MutableInteractionSource() }
    val category = findFatherCat(funFact.cat)
    var expandedText by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight(align = Alignment.Bottom)
            .padding(vertical = 8.dp, horizontal = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                // Increase the size here for a larger hitbox, but keep the Canvas size the same
                .size(width = 45.dp, height = 25.dp)
                .graphicsLayer {
                    rotationZ = rotationAngle
                }
                .clickable(
                    onClickLabel = "Trykk for å sjule fun facten",
                    indication = null,
                    interactionSource = interactionSource
                ) { isVisible = !isVisible },
            contentAlignment = Alignment.Center
        ) {
            // Keeping the original Canvas size
            Canvas(
                modifier = Modifier.size(30.dp, 15.dp),
                contentDescription = "vis eller skjul funfact"
            ) { // Original canvas size
                val path = Path().apply {
                    moveTo(x = size.width / 2, y = 0f)
                    lineTo(x = size.width, y = size.height)
                    lineTo(x = 0f, y = size.height)
                    close()
                }
                drawPath(path, color = Color(0xFFB1B1A0))
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        AnimatedVisibility(
            visible = isVisible,
            enter = expandVertically(animationSpec = tween(durationMillis = animationDuration)),
            exit = shrinkVertically(animationSpec = tween(durationMillis = animationDuration))
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Transparent)
                    .padding(8.dp),
                colors = CardDefaults.cardColors(color),
                shape = RoundedCornerShape(6.dp),
                elevation = CardDefaults.cardElevation(8.dp),

                ) {
                val color = Color.Black
                Column(modifier = Modifier.padding(2.dp)) {

                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.Start,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(R.drawable.lightbulb_funfact),
                            contentDescription = "Light Bulb",
                            alignment = Alignment.CenterStart,
                            modifier = Modifier
                                .size(70.dp)
                                .padding(4.dp)
                        )
                        Spacer(modifier = Modifier.padding(horizontal = 8.dp))
                        //Text(text = "${funFact.tema}")
                        Column(
                            horizontalAlignment = Alignment.Start,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "Fun fact!",
                                style = MaterialTheme.typography.headlineMedium,
                                color = color,

                                )
                            val displayedText =
                                if (expandedText) funFact.content else funFact.content.take(50) + "..."
                            //This code is for making the fact text and see more text as a one text where clicking the latter or the former causes different action
                            Column {
                                // First segment box
                                Box(
                                    modifier = Modifier
                                        .clickable(onClickLabel = " klikk for å utvid fun facten ") {
                                            expandedText = !expandedText
                                        }  // Toggle the expanded text
                                        .align(Alignment.CenterHorizontally)
                                ) {
                                    Text(
                                        text = displayedText,
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }

                                // Second segment box
                                if (expandedText) {
                                    Box(
                                        modifier = Modifier
                                            .height(48.dp)
                                            .clickable(onClickLabel = "Gå til ${category} fun facts") {
                                                // Perform navigation

                                                navController.navigate("CategoryScreen/${category}")
                                            }
                                    ) {
                                        Text(
                                            text = "Se flere fun facts!",
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.Bold

                                        )
                                    }
                                }
                            }
                        }
                    }


                }
            }
        }
    }
}

@Composable
fun ExpandableCard(alert: Properties) {
    var showDialog by remember { mutableStateOf(false) } // Use showDialog to manage Dialog visibility
    var fontColor = Color.Black
    val color = getColor(alert)
    if (color == Color(0xFFc2171a)) {
        fontColor = Color(0xFFE7E7E7)
    }
    // The compact view of your card
    Card(
        modifier = Modifier
            .width((LocalConfiguration.current.screenWidthDp - 80).dp)
            .padding(8.dp)
            .clickable(onClickLabel = "klikk for å les mer") {
                showDialog = true
            },
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(getColor(alert))
    ) {
        Row(
            modifier = Modifier.padding(12.dp, 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            // Add the danger icon here

            Text(
                text = alert.title.split(",")[0],
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleSmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
                color = fontColor
            )
            Spacer(modifier = Modifier.width(4.dp)) // Add space between text and icon
            Image(
                painter = painterResource(id = R.drawable.ic_warning_black),
                contentDescription = "Alert Icon",
                modifier = Modifier.size(24.dp),
                colorFilter = ColorFilter.tint(fontColor)

            )
        }
    }

    // Show the dialog if showDialog is true
    if (showDialog) {


        AlertDialog(
            onDismissRequest = { showDialog = false }, // Dismiss dialog when user taps outside
            title = {
                Text(text = alert.title, color = fontColor)
            },
            containerColor = color,
            text = {
                LazyColumn {
                    item {
                        Text(
                            text = "Alvorlighetsgrad: ${alert.awarenessSeriousness}",
                            color = fontColor
                        )
                    }
                    item { Text(text = "Beskrivelse: ${alert.description}", color = fontColor) }
                    item { Text(text = "Konsekvenser: ${alert.consequences}", color = fontColor) }
                }
            },
            confirmButton = {
                // Optionally, handle confirm action
            },
            dismissButton = {
                Button(onClick = { showDialog = false }) {
                    Text("Close")
                }
            },
            properties = DialogProperties(dismissOnBackPress = true, dismissOnClickOutside = true)
        )
    }
}

fun getColor(alert: Properties): Color {
    return when (alert.riskMatrixColor) {
        "Orange" -> Color(0xFFf3a536)
        "Yellow" -> Color(0xFFf8e63b)
        "Green" -> Color(0xff228B22)
        "Red" -> Color(0xFFc2171a)
        else -> {
            Color.White

        }
    }
}
/*
fun findIconForFunFact(funFactTema: String): Int {
    val childCategoryIconMap = mapOf(
        ChildCategory.SOL to R.drawable.sun,
        ChildCategory.OVERSKYET to R.drawable.cloudicon,
        ChildCategory.REGN to R.drawable.heavyrain,
        ChildCategory.SNO to R.drawable.snowicon,
        ChildCategory.LYN to R.drawable.lightningicon,
        ChildCategory.VIND to R.drawable.fog,
        ChildCategory.KALDT to R.drawable.snowicon,
        ChildCategory.VARMT to R.drawable.clearsky_day

    )

    Categories.entries.forEach { category ->
        category.cat.forEach { childCat ->
            if (childCat.tema.equals(funFactTema, ignoreCase = true)) {
                return childCategoryIconMap[childCat]
                    ?: R.drawable.idea // Use a default icon if not found
            }
        }
    }
    return R.drawable.idea // Return a default icon if no match is found
}
*/
