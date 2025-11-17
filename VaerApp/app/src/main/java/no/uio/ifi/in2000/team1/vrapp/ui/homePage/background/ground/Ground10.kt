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

val Ground10: ImageVector
    get() {
        if (ground10 != null) {
            return ground10!!
        }
        ground10 = Builder(name = "Bakke10", defaultWidth = Dp.Unspecified, defaultHeight = Dp.Unspecified,
                viewportWidth = 1440.0f, viewportHeight = 2600.0f).apply {
            path(fill = SolidColor(Color(0xFF40668d)), stroke = null, strokeLineWidth = 0.0f,
                    strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                    pathFillType = NonZero) {
                moveTo(171.23f, 1387.46f)
                lineToRelative(81.18f, -30.53f)
                lineToRelative(22.9f, 15.26f)
                lineToRelative(13.87f, 29.14f)
                lineToRelative(20.82f, 0.0f)
                lineToRelative(7.63f, 22.9f)
                lineToRelative(36.08f, 0.0f)
                lineToRelative(21.51f, 37.47f)
                lineToRelative(47.19f, 15.96f)
                lineToRelative(36.08f, 34.69f)
                lineToRelative(-326.81f, 27.76f)
                lineToRelative(39.55f, -152.65f)
                close()
            }
        }
        .build()
        return ground10!!
    }

private var ground10: ImageVector? = null
