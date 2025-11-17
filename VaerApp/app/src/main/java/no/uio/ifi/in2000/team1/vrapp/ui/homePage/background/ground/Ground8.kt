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

val Ground8: ImageVector
    get() {
        if (ground8 != null) {
            return ground8!!
        }
        ground8 = Builder(name = "Bakke8", defaultWidth = Dp.Unspecified, defaultHeight = Dp.Unspecified,
                viewportWidth = 1440.0f, viewportHeight = 2600.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF40668d)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(1462.2f, 1606.81f)
                    lineToRelative(-14.4f, -325.48f)
                    lineToRelative(-31.69f, 8.65f)
                    lineToRelative(-9.6f, -18.25f)
                    lineToRelative(-28.8f, -14.4f)
                    lineToRelative(-16.32f, 0.0f)
                    lineToRelative(-22.08f, -4.8f)
                    lineToRelative(-29.77f, 36.49f)
                    lineToRelative(-38.4f, 10.98f)
                    lineToRelative(-23.04f, -12.9f)
                    lineToRelative(-22.08f, 20.16f)
                    lineToRelative(-21.13f, 3.84f)
                    lineToRelative(-5.76f, 11.52f)
                    lineToRelative(-42.24f, 1.92f)
                    lineToRelative(-48.97f, 38.4f)
                    lineToRelative(-12.48f, 21.12f)
                    lineToRelative(-61.44f, 15.37f)
                    lineToRelative(-23.04f, 16.32f)
                    lineToRelative(-42.25f, 3.84f)
                    lineToRelative(-19.2f, 24.96f)
                    lineToRelative(-59.53f, 25.92f)
                    lineToRelative(-48.96f, -2.88f)
                    lineToRelative(-43.21f, 27.84f)
                    lineToRelative(-50.88f, 1.93f)
                    lineToRelative(-50.88f, 12.48f)
                    lineToRelative(-71.05f, 0.0f)
                    lineToRelative(-48.97f, 26.88f)
                    lineToRelative(67.7f, 83.82f)
                    lineToRelative(818.47f, -13.73f)
                    close()
                }
            }
        }
        .build()
        return ground8!!
    }

private var ground8: ImageVector? = null
