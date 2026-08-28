package com.example.learnchildren.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun CuteSun(
    modifier: Modifier = Modifier,
    size: Dp = 110.dp
) {
    val infiniteTransition = rememberInfiniteTransition(label = "SunTransition")
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 25000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "SunRotation"
    )

    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        // Rotating Sun Rays Canvas
        Canvas(modifier = Modifier.matchParentSize()) {
            val center = Offset(this.size.width / 2f, this.size.height / 2f)
            val rayWidth = this.size.width * 0.10f
            val rayHeight = this.size.height * 0.18f
            val rayColor = Color(0xFFFFB300)

            rotate(rotation, center) {
                val angles = floatArrayOf(0f, 30f, 60f, 90f, 120f, 150f, 180f, 210f, 240f, 270f, 300f, 330f)
                for (angle in angles) {
                    rotate(angle, center) {
                        drawRoundRect(
                            color = rayColor,
                            topLeft = Offset((this.size.width - rayWidth) / 2f, this.size.height * 0.03f),
                            size = Size(rayWidth, rayHeight),
                            cornerRadius = CornerRadius(rayWidth / 2f, rayWidth / 2f)
                        )
                    }
                }
            }
        }

        // Smiling Face Canvas
        Canvas(modifier = Modifier.matchParentSize()) {
            val w = this.size.width
            val h = this.size.height
            val center = Offset(w / 2f, h / 2f)

            // Outer glow & main face circle
            drawCircle(color = Color(0xFFFFCA28), radius = w * 0.38f, center = center)
            drawCircle(color = Color(0xFFFFD54F), radius = w * 0.35f, center = center)

            // Rosy Cheeks
            val cheekY = h * 0.56f
            drawOval(
                color = Color(0xFFFF8A80).copy(alpha = 0.85f),
                topLeft = Offset(w * 0.26f, cheekY),
                size = Size(w * 0.12f, h * 0.08f)
            )
            drawOval(
                color = Color(0xFFFF8A80).copy(alpha = 0.85f),
                topLeft = Offset(w * 0.62f, cheekY),
                size = Size(w * 0.12f, h * 0.08f)
            )

            // Eyes
            val eyeY = h * 0.46f
            val leftEyeX = w * 0.37f
            val rightEyeX = w * 0.63f
            val eyeRadius = w * 0.045f

            // Left Eye
            drawCircle(color = Color(0xFF2E1C0C), radius = eyeRadius, center = Offset(leftEyeX, eyeY))
            drawCircle(color = Color.White, radius = eyeRadius * 0.45f, center = Offset(leftEyeX - eyeRadius * 0.3f, eyeY - eyeRadius * 0.3f))
            drawCircle(color = Color.White, radius = eyeRadius * 0.2f, center = Offset(leftEyeX + eyeRadius * 0.3f, eyeY + eyeRadius * 0.2f))

            // Right Eye
            drawCircle(color = Color(0xFF2E1C0C), radius = eyeRadius, center = Offset(rightEyeX, eyeY))
            drawCircle(color = Color.White, radius = eyeRadius * 0.45f, center = Offset(rightEyeX - eyeRadius * 0.3f, eyeY - eyeRadius * 0.3f))
            drawCircle(color = Color.White, radius = eyeRadius * 0.2f, center = Offset(rightEyeX + eyeRadius * 0.3f, eyeY + eyeRadius * 0.2f))

            // Sweet Smile Path
            val smilePath = Path().apply {
                moveTo(w * 0.40f, h * 0.58f)
                quadraticTo(w * 0.50f, h * 0.70f, w * 0.60f, h * 0.58f)
            }
            drawPath(
                path = smilePath,
                color = Color(0xFF2E1C0C),
                style = Stroke(width = w * 0.032f, cap = StrokeCap.Round)
            )

            // Tiny cute tongue
            val tonguePath = Path().apply {
                moveTo(w * 0.45f, h * 0.62f)
                quadraticTo(w * 0.50f, h * 0.68f, w * 0.55f, h * 0.62f)
                close()
            }
            drawPath(path = tonguePath, color = Color(0xFFFF5252))
        }
    }
}
