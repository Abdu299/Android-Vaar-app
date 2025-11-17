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

val Ground5: ImageVector
    get() {
        if (ground5 != null) {
            return ground5!!
        }
        ground5 = Builder(name = "Bakke5",defaultWidth = Dp.Unspecified, defaultHeight = Dp.Unspecified,
                viewportWidth = 1440.0f, viewportHeight = 2600.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF335476)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(1206.08f, 1471.46f)
                    lineToRelative(-157.68f, 39.97f)
                    lineToRelative(-47.24f, -3.63f)
                    lineToRelative(-164.95f, 43.6f)
                    lineToRelative(-43.59f, 0.0f)
                    lineToRelative(-33.43f, -12.36f)
                    lineToRelative(-44.33f, 12.36f)
                    lineToRelative(-52.32f, 4.36f)
                    lineToRelative(-55.95f, 31.24f)
                    lineToRelative(-27.26f, 21.62f)
                    lineToRelative(-65.6f, 23.35f)
                    lineToRelative(-30.03f, 26.69f)
                    lineToRelative(-25.57f, 0.0f)
                    lineToRelative(-86.73f, 51.14f)
                    lineToRelative(1085.6f, 0.0f)
                    lineToRelative(-250.92f, -238.34f)
                    close()
                }
            }
        }
        .build()
        return ground5!!
    }

private var ground5: ImageVector? = null
