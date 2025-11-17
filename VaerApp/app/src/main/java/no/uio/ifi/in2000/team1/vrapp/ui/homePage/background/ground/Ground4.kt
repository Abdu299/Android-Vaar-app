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

val Ground4: ImageVector
    get() {
        if (ground4 != null) {
            return ground4!!
        }
        ground4 = Builder(name = "Bakke4",defaultWidth = Dp.Unspecified, defaultHeight = Dp.Unspecified,
                viewportWidth = 1440.0f, viewportHeight = 2600.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF2f4f6f)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(1457.94f, 1395.32f)
                    lineToRelative(-96.1f, -18.22f)
                    lineToRelative(-85.47f, 33.24f)
                    lineToRelative(-86.6f, 58.38f)
                    lineToRelative(-154.7f, 169.3f)
                    lineToRelative(-54.48f, 52.54f)
                    lineToRelative(-51.57f, 39.89f)
                    lineToRelative(528.92f, 7.72f)
                    lineToRelative(0.0f, -342.85f)
                    close()
                }
            }
        }
        .build()
        return ground4!!
    }

private var ground4: ImageVector? = null
