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

val Ground9: ImageVector
    get() {
        if (ground9 != null) {
            return ground9!!
        }
        ground9 = Builder(name = "Bakke9", defaultWidth = Dp.Unspecified, defaultHeight = Dp.Unspecified,
                viewportWidth = 1440.0f, viewportHeight = 2600.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF395d81)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(-18.65f, 1385.91f)
                    lineToRelative(97.72f, -65.55f)
                    lineToRelative(340.14f, 194.18f)
                    lineToRelative(-484.88f, 40.24f)
                    lineToRelative(47.02f, -168.87f)
                    close()
                }
            }
        }
        .build()
        return ground9!!
    }

private var ground9: ImageVector? = null
