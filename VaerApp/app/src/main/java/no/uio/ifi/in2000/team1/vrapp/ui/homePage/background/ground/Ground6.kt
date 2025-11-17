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

val Ground6: ImageVector
    get() {
        if (ground6 != null) {
            return ground6!!
        }
        ground6 = Builder(name = "Bakke6", defaultWidth = Dp.Unspecified, defaultHeight = Dp.Unspecified,
                viewportWidth = 1440.0f, viewportHeight = 2600.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF36587c)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(-28.22f, 1493.41f)
                    lineToRelative(55.43f, -12.79f)
                    lineToRelative(60.54f, 20.46f)
                    lineToRelative(92.09f, 16.21f)
                    lineToRelative(41.79f, -18.34f)
                    lineToRelative(55.42f, 0.0f)
                    lineToRelative(44.35f, -18.33f)
                    lineToRelative(49.45f, 4.26f)
                    lineToRelative(46.05f, 27.29f)
                    lineToRelative(62.25f, -5.97f)
                    lineToRelative(30.7f, 11.09f)
                    lineToRelative(86.97f, 7.67f)
                    lineToRelative(118.53f, 33.26f)
                    lineToRelative(63.95f, 28.14f)
                    lineToRelative(59.51f, 35.23f)
                    lineToRelative(35.36f, 15.62f)
                    lineToRelative(51.8f, 30.43f)
                    lineToRelative(22.21f, 37.0f)
                    lineToRelative(-1029.41f, 0.0f)
                    lineToRelative(53.01f, -211.23f)
                    close()
                }
            }
        }
        .build()
        return ground6!!
    }

private var ground6: ImageVector? = null
