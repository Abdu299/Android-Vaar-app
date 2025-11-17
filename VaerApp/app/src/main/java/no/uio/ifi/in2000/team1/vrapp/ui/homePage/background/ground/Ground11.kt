package no.uio.ifi.in2000.team1.vrapp.ui.homePage.background.ground

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType.Companion.NonZero
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap.Companion.Butt
import androidx.compose.ui.graphics.StrokeJoin.Companion.Miter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.ImageVector.Builder
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.Dp

val Ground11: ImageVector
    get() {
        if (ground11 != null) {
            return ground11!!
        }
        ground11 = Builder(name = "Bakke11",defaultWidth = Dp.Unspecified, defaultHeight = Dp.Unspecified,
                viewportWidth = 1440.0f, viewportHeight = 2600.0f).apply {
            path(fill = SolidColor(Color(0xFF47709b)), stroke = null, strokeLineWidth = 0.0f,
                    strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                    pathFillType = NonZero) {
                moveTo(242.01f, 1541.07f)
                lineToRelative(67.33f, -132.49f)
                lineToRelative(12.16f, -7.39f)
                lineToRelative(16.07f, 0.0f)
                lineToRelative(16.51f, -10.86f)
                lineToRelative(15.64f, 0.0f)
                lineToRelative(14.77f, -19.98f)
                lineToRelative(9.56f, 9.12f)
                lineToRelative(17.81f, -39.09f)
                lineToRelative(20.85f, 0.0f)
                lineToRelative(14.33f, -14.34f)
                lineToRelative(23.89f, 8.26f)
                lineToRelative(18.68f, -16.07f)
                lineToRelative(12.16f, 2.17f)
                lineToRelative(3.48f, -5.22f)
                lineToRelative(22.15f, 13.91f)
                lineToRelative(12.6f, -2.18f)
                lineToRelative(9.99f, 4.35f)
                lineToRelative(32.15f, -31.26f)
                lineToRelative(43.44f, -42.59f)
                lineToRelative(25.62f, -16.94f)
                lineToRelative(3.91f, -8.69f)
                lineToRelative(6.52f, 0.0f)
                lineToRelative(7.38f, 10.43f)
                lineToRelative(8.26f, 5.64f)
                lineToRelative(14.33f, 24.76f)
                lineToRelative(9.12f, -0.43f)
                lineToRelative(11.3f, -14.33f)
                lineToRelative(7.98f, 6.08f)
                lineToRelative(6.35f, 0.0f)
                lineToRelative(4.0f, -3.65f)
                lineToRelative(43.32f, 51.92f)
                lineToRelative(12.88f, 19.82f)
                lineToRelative(8.42f, 4.46f)
                lineToRelative(12.39f, -2.48f)
                lineToRelative(6.44f, -8.42f)
                lineToRelative(12.88f, 8.92f)
                lineToRelative(8.91f, 0.0f)
                lineToRelative(2.48f, 5.94f)
                lineToRelative(20.81f, 0.99f)
                lineToRelative(6.94f, 7.43f)
                lineToRelative(8.91f, 1.99f)
                lineToRelative(10.41f, -5.45f)
                lineToRelative(113.45f, 74.31f)
                lineToRelative(19.65f, 149.35f)
                lineToRelative(-776.23f, -27.99f)
                close()
            }
        }
        .build()
        return ground11!!
    }

private var ground11: ImageVector? = null
