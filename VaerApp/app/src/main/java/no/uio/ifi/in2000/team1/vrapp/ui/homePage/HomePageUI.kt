package no.uio.ifi.in2000.team1.vrapp.ui.homePage

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import no.uio.ifi.in2000.team1.vrapp.R

import no.uio.ifi.in2000.team1.vrapp.ui.homePage.background.ground.Ground1
import no.uio.ifi.in2000.team1.vrapp.ui.homePage.background.ground.Ground10
import no.uio.ifi.in2000.team1.vrapp.ui.homePage.background.ground.Ground11
import no.uio.ifi.in2000.team1.vrapp.ui.homePage.background.ground.Ground2
import no.uio.ifi.in2000.team1.vrapp.ui.homePage.background.ground.Ground3
import no.uio.ifi.in2000.team1.vrapp.ui.homePage.background.ground.Ground4
import no.uio.ifi.in2000.team1.vrapp.ui.homePage.background.ground.Ground5
import no.uio.ifi.in2000.team1.vrapp.ui.homePage.background.ground.Ground6
import no.uio.ifi.in2000.team1.vrapp.ui.homePage.background.ground.Ground7
import no.uio.ifi.in2000.team1.vrapp.ui.homePage.background.ground.Ground8
import no.uio.ifi.in2000.team1.vrapp.ui.homePage.background.ground.Ground9
import no.uio.ifi.in2000.team1.vrapp.ui.homePage.background.sky.Sun
import kotlin.math.cos
import kotlin.math.sin

/**
 * Generates a list of shades of a base color.
 * @param baseColor The color to shade.
 * @param numberOfShades The number of shades to generate.
 * @return A list of shaded colors.
 */
fun getShadesOfColor(baseColor: Color, numberOfShades: Int): List<Color> {
    val shades = mutableListOf<Color>()
    val darkenFactor = 0.05f
    for (i in 0 until numberOfShades) {
        val red = (baseColor.red * 255 * (1 - i * darkenFactor)).coerceIn(0f, 255f).toInt()
        val green = (baseColor.green * 255 * (1 - i * darkenFactor)).coerceIn(0f, 255f).toInt()
        val blue = (baseColor.blue * 255 * (1 - i * darkenFactor)).coerceIn(0f, 255f).toInt()

        shades.add(Color(red, green, blue))
    }

    return shades
}

/**
 * Renders a sun that orbits based on a given angle.
 * @param angle The rotation angle to calculate the position of the sun or moon.
 */
@Composable
fun OrbitingSun(angle: Float) {
    // Define the orbit radius and the rotation speed
    val orbitRadius = 200
    val rotationAngle = 360f - (angle / 240f) * 360f

    // Calculate the position of the sun based on the current rotation angle
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp
    val screenHeight = LocalConfiguration.current.screenHeightDp.dp
    val sunSize = 400.dp // Adjust size as per your image

    val centerX = (screenWidth - sunSize) / 2
    val centerY = (screenHeight - sunSize) / 2

    val sunPositionX = centerX + (orbitRadius * cos(Math.toRadians(rotationAngle.toDouble()))).dp
    val sunPositionY = centerY + (orbitRadius * sin(Math.toRadians(rotationAngle.toDouble()))).dp

    val moonAngle = (rotationAngle + 180) % 360
    val moonPositionX = centerX + (orbitRadius * cos(Math.toRadians(moonAngle.toDouble()))).dp
    val moonPositionY = centerY + (orbitRadius * sin(Math.toRadians(moonAngle.toDouble()))).dp

    // Compose the images based on the rotation angle
    if (rotationAngle >= 170) {
        Image(
            imageVector = Sun,
            contentDescription = "Sun",
            modifier = Modifier
                .size(sunSize)
                .offset(x = sunPositionX.value.dp, y = sunPositionY.value.dp)
        )
    } else {
        Image(
            painterResource(R.drawable.mane),
            contentDescription = "Moon",
            modifier = Modifier
                .size(sunSize)
                .offset(x = moonPositionX.value.dp, y = moonPositionY.value.dp)
        )
    }
}

/**
 * Draws a background with multiple layers of images each with a color based on specified colors.
 * @param colors A list of base colors for the bottom image layers.
 * @param other A list of tint colors for the top image layers.
 */
@Composable
fun DrawBackground(colors: List<Color>, other: List<Color>) {
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp  // Get the screen width in dp
    val imagePainter = painterResource(R.drawable.blader_sommer)



    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Image(
            painterResource(R.drawable.blader_sommer),

            contentDescription = "Tree Leaves",
            colorFilter = ColorFilter.tint(lerp(other[9], Color(0xFF35D11D), 0.4f)),
            modifier = Modifier
                .fillMaxWidth()  // Fill the width of the container
                .aspectRatio(
                    imagePainter.intrinsicSize.width / imagePainter.intrinsicSize.height,
                    matchHeightConstraintsFirst = false
                )  // Maintain the aspect ratio
                .zIndex(14f)
                .align(Alignment.BottomCenter)
        )
        Image(
            painterResource(R.drawable.tre),

            contentDescription = "Tree",
            colorFilter = ColorFilter.tint(colors[13]),
            modifier = Modifier
                .fillMaxWidth()  // Fill the width of the container
                .aspectRatio(
                    painterResource(R.drawable.tre).intrinsicSize.width / painterResource(R.drawable.tre).intrinsicSize.height,
                    matchHeightConstraintsFirst = false
                )
                .zIndex(13f)
                .align(Alignment.BottomCenter)

        )
        Image(
            imageVector = Ground1,

            contentDescription = "Ground laye 1",
            colorFilter = ColorFilter.tint(colors[9]),
            modifier = Modifier
                .fillMaxWidth()
                .zIndex(12f)
                .align(Alignment.BottomCenter)
                .width(screenWidth)
        )
        Image(
            imageVector = Ground2,

            contentDescription = "Ground laye 2",
            colorFilter = ColorFilter.tint(colors[9]),
            modifier = Modifier
                .fillMaxWidth()
                .zIndex(11f)
                .align(Alignment.BottomCenter)
                .width(screenWidth)
        )

        Image(
            imageVector = Ground3,
            contentDescription = "Ground laye 3",
            colorFilter = ColorFilter.tint(colors[8]),
            modifier = Modifier
                .fillMaxWidth()
                .zIndex(10f)
                .align(Alignment.BottomCenter)
                .width(screenWidth)

        )
        Image(
            imageVector = Ground4,
            contentDescription = "Ground laye 4",
            colorFilter = ColorFilter.tint(colors[7]),
            modifier = Modifier
                .zIndex(9f)
                .align(Alignment.BottomCenter)
                .width(screenWidth)

        )
        Image(
            imageVector = Ground5,
            contentDescription = "Ground laye 5",
            colorFilter = ColorFilter.tint(colors[6]),
            modifier = Modifier
                .zIndex(8f)
                .align(Alignment.BottomCenter)
                .width(screenWidth)

        )
        Image(
            imageVector = Ground6,
            contentDescription = "Ground laye 6",
            colorFilter = ColorFilter.tint(colors[5]),
            modifier = Modifier
                .zIndex(7f)
                .align(Alignment.BottomCenter)
                .width(screenWidth)

        )
        Image(
            imageVector = Ground7,
            contentDescription = "Ground laye 7",
            colorFilter = ColorFilter.tint(colors[4]),
            modifier = Modifier
                .zIndex(6f)
                .align(Alignment.BottomCenter)
                .width(screenWidth)

        )
        Image(
            imageVector = Ground8,
            contentDescription = "Ground laye 8",
            colorFilter = ColorFilter.tint(colors[3]),
            modifier = Modifier
                .zIndex(5f)
                .align(Alignment.BottomCenter)
                .width(screenWidth)

        )
        Image(
            imageVector = Ground9,
            contentDescription = "Ground laye 9",
            colorFilter = ColorFilter.tint(colors[2]),
            modifier = Modifier
                .zIndex(4f)
                .align(Alignment.BottomCenter)
                .width(screenWidth)

        )
        Image(
            imageVector = Ground10,

            contentDescription = "Ground laye 10",
            colorFilter = ColorFilter.tint(colors[1]),
            modifier = Modifier
                .zIndex(3f)
                .align(Alignment.BottomCenter)
                .width(screenWidth)

        )
        Image(
            imageVector = Ground11,

            contentDescription = "Ground laye 11",
            colorFilter = ColorFilter.tint(colors[0]),
            modifier = Modifier
                .zIndex(2f)
                .align(Alignment.BottomCenter)
                .width(screenWidth)

        )

    }

}

/**
 * Represents a translator for converting time into a position or color gradient based on sunrise and sunset times.
 * @param sunrise Time of sunrise.
 * @param sunset Time of sunset.
 * @param startTime Start time offset.
 */
class Translator(
    private val sunrise: Float,
    private val sunset: Float,
    private val startTime: Float
) {
    private val gradientSunrise: Float = 0f
    private val gradientSunset: Float = 120f


    private var dayProsent: Float = 1f
    private var nightProsent: Float = 1f

    init {
        calculateProportions()
    }

    private fun calculateProportions() {
        val cycleLength = 240f
        val totalDayLength = sunset - sunrise
        val totalNightLength = cycleLength - totalDayLength


        dayProsent = cycleLength / 2 / totalDayLength
        nightProsent = cycleLength / 2 / totalNightLength
    }

    fun translate(index: Float): Float {

        val cycleLength = 240f
        val pos = (startTime + index) % cycleLength  // Wraps around at 240

        // Calculate adjustments based on day or night, handling wrap-around
        return if (pos in sunrise..sunset) {
            // Day time calculation
            val dayTimeValue = gradientSunrise + (pos - sunrise) * dayProsent
            dayTimeValue % cycleLength
        } else {
            // Night time calculation
            val effectivePos = if (pos > sunset) pos else pos + cycleLength
            val nightTimeValue = gradientSunset + (effectivePos - sunset) * nightProsent
            nightTimeValue % cycleLength
        }
    }
}

/**
 * Creates a scrolling background effect with a LazyRow.
 * @param translator An instance of Oversetter to translate scroll positions into background state.
 * @param canScroll Boolean to enable or disable user scrolling.
 * @return The current scroll progress as a floating point number.
 */
@Composable
fun scrollingGradientBackground(translator: Translator, canScroll: Boolean = true): Float {
    val listState = rememberLazyListState()
    val scrollProgress = remember {
        derivedStateOf {
            val scrollIndexProgress =
                listState.firstVisibleItemIndex + (listState.firstVisibleItemScrollOffset / 50f)
            scrollIndexProgress
        }
    }
    val size = 240f
    var number = scrollProgress.value


    number = translator.translate(number)
    NumberDependentGradientBackground(number = number, size)
    // Content that scrolls horizontally
    LazyRow(state = listState, modifier = Modifier.fillMaxSize(), userScrollEnabled = canScroll) {
        items(size.toInt() + 16) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .width((size / 10).dp)
                    .background(Color.Transparent)

            ) {
            }
        }
    }
    return scrollProgress.value
}

/**
 * Generates a background color gradient that changes dynamically based on a given number.
 * @param number A float value representing the current state or position used to determine the gradient.
 * @param size The total range or size for the background cycling.
 */
@Composable
fun NumberDependentGradientBackground(number: Float, size: Float) {
    val colorSets = listOf(
        listOf(
            Color(0xFF36426F),
            Color(0xFFA85D63),
            Color(0xFFD98342)
        ),
        listOf(
            Color(0xFF147399),
            Color(0xFF7CB4C0),
            Color(0xFFEBC375)
        ),
        listOf(
            Color(0xFF2C5B92),
            Color(0xFFA0D9EC),
            Color(0xFFE7DEA2)
        ),
        listOf(
            Color(0xFF2463AD),
            Color(0xFFADD6EB),
            Color(0xFFE9E4C3)
        ),
        listOf(
            Color(0xFF2C5B92),
            Color(0xFFA0D9EC),
            Color(0xFFA0D9EC)
        ),
        listOf(
            Color(0xFF416C9F),
            Color(0xFF82BFC2),
            Color(0xFFBCC7B5)
        ),
        listOf(
            Color(0xFF36426F),
            Color(0xFFA85D63),
            Color(0xFFD97142)
        ),
        listOf(
            Color(0xFF21294E),
            Color(0xFF7E5664),
            Color(0xFFB87254)
        ),
        listOf(
            Color(0xFF101639),
            Color(0xFF464664),
            Color(0xFF866E61)
        ),
        listOf(
            Color(0xFF0D1238),
            Color(0xFF2D4754),
            Color(0xFF2B7456)
        ),
        listOf(
            Color(0xFF0D1238),
            Color(0xFF2D4754),
            Color(0xFF807F4F)
        ),
        listOf(
            Color(0xFF21294E),
            Color(0xFF976B7A),
            Color(0xFFC08268)
        ),
        listOf(
            Color(0xFF36426F),
            Color(0xFFA85D63),
            Color(0xFFD97142)
        ),


        )
    val modNumber = number % size

    val numberOfSets = colorSets.size
    val setIndex =
        ((modNumber / size) * (numberOfSets - 1)).toInt().coerceIn(0, numberOfSets - 2)

    val progress = (modNumber / size * (numberOfSets - 1)) % 1

    val currentColors = colorSets[setIndex]
    val nextColors = colorSets[setIndex + 1]
    val interpolatedColors = currentColors.zip(nextColors) { current, next ->
        lerp(current, next, progress)
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height((LocalConfiguration.current.screenHeightDp - 200).dp)
            .background(
                brush = Brush.verticalGradient(
                    colors = interpolatedColors
                )
            )
    ) {
        OrbitingSun(number)

    }

    DrawBackground(
        getShadesOfColor(interpolatedColors[0], 15),
        getShadesOfColor(interpolatedColors[1], 12)
    )
}

