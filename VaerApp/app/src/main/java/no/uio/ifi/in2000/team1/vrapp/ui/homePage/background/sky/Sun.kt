package no.uio.ifi.in2000.team1.vrapp.ui.homePage.background.sky

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush.Companion.radialGradient
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType.Companion.NonZero
import androidx.compose.ui.graphics.StrokeCap.Companion.Butt
import androidx.compose.ui.graphics.StrokeJoin.Companion.Miter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.ImageVector.Builder
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Sun: ImageVector
    get() {
        if (solmidt != null) {
            return solmidt!!
        }
        solmidt = Builder(name = "Sol", defaultWidth = 1440.0.dp, defaultHeight = 2600.0.dp,
                viewportWidth = 1440.0f, viewportHeight = 2600.0f).apply {
            path(fill = radialGradient(0.24f to Color(0xE5FCCA04), 0.26f to Color(0xDDFCCA04), 0.47f
                    to Color(0x91FCCA04), 0.65f to Color(0x51FCCA04), 0.81f to Color(0x26FCCA04),
                    0.93f to Color(0x0AFCCA04), 1.0f to Color(0x00FCCA04), center =
                    Offset(720.0f,1300.0f), radius = 388.25f), stroke = null, strokeLineWidth =
                    0.0f, strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                    pathFillType = NonZero) {
                moveTo(720.0f, 1300.0f)
                moveToRelative(-388.25f, 0.0f)
                arcToRelative(388.25f, 388.25f, 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    dx1 = 776.5f,
                    dy1 = 0.0f
                )
                arcToRelative(388.25f, 388.25f, 0.0f,
                    isMoreThanHalf = true,
                    isPositiveArc = true,
                    dx1 = -776.5f,
                    dy1 = 0.0f
                )
            }
        }
        .build()
        return solmidt!!
    }

private var solmidt: ImageVector? = null
