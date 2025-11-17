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
import no.uio.ifi.in2000.team1.vrapp.ui.homePage.background.ground.ground2 as ground2

val Ground2: ImageVector
    get() {
        if (ground2 != null) {
            return ground2!!
        }
        ground2 = Builder(name = "Bakke2", defaultWidth = Dp.Unspecified, defaultHeight = Dp.Unspecified,
                viewportWidth = 1440.0f, viewportHeight = 2600.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF274563)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveToRelative(-196.84f, 1647.57f)
                    curveToRelative(70.92f, -65.22f, 211.49f, -120.62f, 274.93f, -73.72f)
                    curveToRelative(32.13f, 23.75f, 24.3f, 58.83f, 64.51f, 82.94f)
                    curveToRelative(42.34f, 25.39f, 71.41f, -1.29f, 170.49f, -1.54f)
                    curveToRelative(50.17f, -0.13f, 115.02f, 0.43f, 178.17f, 35.33f)
                    curveToRelative(37.34f, 20.64f, 35.36f, 31.88f, 78.33f, 59.9f)
                    curveToRelative(61.2f, 39.91f, 113.19f, 48.39f, 155.13f, 59.9f)
                    curveToRelative(88.59f, 24.31f, 189.62f, 77.86f, 238.07f, 132.09f)
                    curveToRelative(90.24f, 101.01f, 82.98f, 299.45f, 13.82f, 414.7f)
                    curveToRelative(-174.98f, 291.61f, -916.01f, 333.55f, -1176.52f, -30.72f)
                    curveToRelative(-143.97f, -201.31f, -149.63f, -538.47f, 3.07f, -678.88f)
                    close()
                }
            }
        }
        .build()
        return ground2!!
    }

private var ground2: ImageVector? = null
