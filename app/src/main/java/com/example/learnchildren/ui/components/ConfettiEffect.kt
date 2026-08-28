package com.example.learnchildren.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import kotlin.random.Random

private data class Particle(
    val xRatio: Float,
    val initialSpeedY: Float,
    val speedX: Float,
    val size: Float,
    val color: Color,
    val rotationSpeed: Float
)

@Composable
fun ConfettiEffect(
    modifier: Modifier = Modifier,
    durationMillis: Int = 2200
) {
    val progress = remember { Animatable(0f) }

    val colors = listOf(
        Color(0xFFFF6B6B),
        Color(0xFFFFD93D),
        Color(0xFF6BCB77),
        Color(0xFF4D96FF),
        Color(0xFFFF6BD6),
        Color(0xFFFF9F43)
    )

    val particles = remember {
        List(60) {
            Particle(
                xRatio = Random.nextFloat(),
                initialSpeedY = Random.nextFloat() * 0.8f + 0.4f,
                speedX = (Random.nextFloat() - 0.5f) * 0.4f,
                size = Random.nextFloat() * 14f + 8f,
                color = colors.random(),
                rotationSpeed = (Random.nextFloat() - 0.5f) * 720f
            )
        }
    }

    LaunchedEffect(Unit) {
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = durationMillis, easing = LinearEasing)
        )
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val t = progress.value

        particles.forEach { p ->
            val startY = -h * 0.1f
            val currentY = startY + (h * 1.2f) * (t * p.initialSpeedY)
            val currentX = (p.xRatio * w) + (p.speedX * w * t)
            val rotation = t * p.rotationSpeed

            rotate(rotation, Offset(currentX, currentY)) {
                drawRect(
                    color = p.color.copy(alpha = (1f - t * 0.3f).coerceIn(0f, 1f)),
                    topLeft = Offset(currentX - p.size / 2, currentY - p.size / 2),
                    size = Size(p.size, p.size * 0.6f)
                )
            }
        }
    }
}
