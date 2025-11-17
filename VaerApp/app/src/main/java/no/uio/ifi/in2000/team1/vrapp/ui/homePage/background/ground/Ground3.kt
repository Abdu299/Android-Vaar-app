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

val Ground3: ImageVector
    get() {
        if (ground3 != null) {
            return ground3!!
        }
        ground3 = Builder(name = "Bakke3", defaultWidth = Dp.Unspecified, defaultHeight = Dp.Unspecified,
                viewportWidth = 1440.0f, viewportHeight = 2600.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF2a4867)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveToRelative(1520.41f, 1603.09f)
                    curveToRelative(-39.52f, -39.89f, -93.94f, -42.81f, -164.57f, -46.6f)
                    curveToRelative(-179.54f, -9.64f, -326.23f, 65.54f, -326.23f, 65.54f)
                    curveToRelative(-46.67f, 23.92f, -78.62f, 48.44f, -138.36f, 55.34f)
                    curveToRelative(-42.76f, 4.94f, -56.48f, -4.14f, -117.97f, -5.83f)
                    curveToRelative(-7.27f, -0.2f, -81.73f, -1.82f, -164.57f, 16.02f)
                    curveToRelative(-90.17f, 19.42f, -167.19f, 36.01f, -184.96f, 80.1f)
                    curveToRelative(-27.53f, 68.3f, 89.76f, 196.13f, 204.83f, 263.71f)
                    curveToRelative(313.52f, 184.12f, 832.82f, 51.46f, 920.8f, -193.14f)
                    curveToRelative(22.96f, -63.83f, 30.77f, -174.83f, -28.98f, -235.14f)
                    close()
                }
            }
        }
        .build()
        return ground3!!
    }

private var ground3: ImageVector? = null
