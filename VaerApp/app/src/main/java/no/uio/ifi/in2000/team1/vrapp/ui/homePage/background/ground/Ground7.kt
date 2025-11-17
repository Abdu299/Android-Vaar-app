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

val Ground7: ImageVector
    get() {
        if (ground7 != null) {
            return ground7!!
        }
        ground7 = Builder(name = "Bakke7", defaultWidth = Dp.Unspecified, defaultHeight = Dp.Unspecified,
                viewportWidth = 1440.0f, viewportHeight = 2600.0f).apply {
            path(fill = SolidColor(Color(0xFF395d81)), stroke = null, strokeLineWidth = 0.0f,
                    strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                    pathFillType = NonZero) {
                moveTo(1373.03f, 1686.5f)
                lineToRelative(-10.42f, -198.86f)
                lineToRelative(-27.27f, -60.94f)
                lineToRelative(-119.47f, -46.51f)
                lineToRelative(-75.38f, 17.64f)
                lineToRelative(-56.93f, 29.67f)
                lineToRelative(-68.16f, 11.23f)
                lineToRelative(-67.35f, 35.28f)
                lineToRelative(-49.72f, 1.6f)
                lineToRelative(-16.04f, 21.65f)
                lineToRelative(-36.88f, -1.6f)
                lineToRelative(-70.56f, 24.86f)
                lineToRelative(-67.36f, 4.81f)
                lineToRelative(-85.98f, 25.79f)
                lineToRelative(0.0f, 175.77f)
                lineToRelative(751.52f, -40.39f)
                close()
            }
        }
        .build()
        return ground7!!
    }

private var ground7: ImageVector? = null
