package no.uio.ifi.in2000.team1.vrapp.ui.homePage.background.ground

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType.Companion.NonZero
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap.Companion.Butt
import androidx.compose.ui.graphics.StrokeJoin.Companion.Miter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.ImageVector.Builder
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.Dp

val Ground1: ImageVector
    get() {
        if (ground1 != null) {
            return ground1!!
        }
        ground1 = Builder(name = "Ground1", defaultWidth = Dp.Unspecified, defaultHeight = Dp.Unspecified,
                viewportWidth = 1440.0f, viewportHeight = 2600.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF233f5c)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveToRelative(-102.43f, 1996.49f)
                    curveToRelative(-100.06f, 52.51f, -95.5f, 266.05f, -71.73f, 390.8f)
                    curveToRelative(51.79f, 271.77f, 254.56f, 435.8f, 291.86f, 465.0f)
                    curveToRelative(334.06f, 261.56f, 767.11f, 178.35f, 1038.83f, 126.14f)
                    curveToRelative(284.11f, -54.59f, 581.35f, -111.7f, 682.66f, -348.75f)
                    curveToRelative(92.93f, -217.43f, -37.89f, -448.43f, -51.94f, -472.42f)
                    curveToRelative(-144.24f, -246.24f, -423.63f, -292.8f, -477.37f, -301.75f)
                    curveToRelative(-250.86f, -41.81f, -527.56f, 54.24f, -677.71f, 106.36f)
                    curveToRelative(-30.31f, 10.52f, -104.15f, 37.33f, -207.77f, 54.41f)
                    curveToRelative(-40.82f, 6.73f, -129.9f, 20.92f, -242.39f, 14.84f)
                    curveToRelative(-188.48f, -10.19f, -225.55f, -65.53f, -284.44f, -34.63f)
                    close()
                }
            }
        }
        .build()
        return ground1!!
    }

private var ground1: ImageVector? = null
