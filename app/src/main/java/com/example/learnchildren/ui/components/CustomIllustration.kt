package com.example.learnchildren.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

fun parseHexColor(hex: String?, default: Color = Color(0xFFFF6B6B)): Color {
    if (hex.isNullOrBlank()) return default
    return try {
        val clean = hex.removePrefix("#")
        val colorInt = when (clean.length) {
            6 -> (0xFF000000 or clean.toLong(16)).toInt()
            8 -> clean.toLong(16).toInt()
            else -> default.value.toInt()
        }
        Color(colorInt)
    } catch (e: Exception) {
        default
    }
}

@Composable
fun CustomIllustration(
    type: String,
    colorHex: String? = null,
    size: Dp = 160.dp,
    modifier: Modifier = Modifier
) {
    val drawColor = parseHexColor(colorHex)

    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            val w = this.size.width
            val h = this.size.height
            val center = Offset(w / 2f, h / 2f)

            when (type) {
                "colorCircle" -> {
                    drawCircle(
                        color = drawColor,
                        radius = w * 0.42f,
                        center = center
                    )
                    drawCircle(
                        color = Color(0xFFE0E0E0),
                        radius = w * 0.42f,
                        center = center,
                        style = Stroke(width = w * 0.03f)
                    )
                }
                "circle" -> {
                    drawCircle(
                        color = drawColor,
                        radius = w * 0.42f,
                        center = center
                    )
                }
                "square" -> {
                    val s = w * 0.76f
                    drawRoundRect(
                        color = drawColor,
                        topLeft = Offset((w - s) / 2f, (h - s) / 2f),
                        size = Size(s, s),
                        cornerRadius = CornerRadius(w * 0.10f, w * 0.10f)
                    )
                }
                "rectangle" -> {
                    val rw = w * 0.84f
                    val rh = h * 0.48f
                    drawRoundRect(
                        color = drawColor,
                        topLeft = Offset((w - rw) / 2f, (h - rh) / 2f),
                        size = Size(rw, rh),
                        cornerRadius = CornerRadius(w * 0.08f, w * 0.08f)
                    )
                }
                "triangle" -> {
                    val path = Path().apply {
                        moveTo(w * 0.50f, h * 0.12f)
                        lineTo(w * 0.88f, h * 0.85f)
                        lineTo(w * 0.12f, h * 0.85f)
                        close()
                    }
                    drawPath(path = path, color = drawColor)
                }
                "star" -> {
                    val path = Path().apply {
                        moveTo(w * 0.50f, h * 0.08f)
                        lineTo(w * 0.60f, h * 0.36f)
                        lineTo(w * 0.90f, h * 0.37f)
                        lineTo(w * 0.66f, h * 0.55f)
                        lineTo(w * 0.75f, h * 0.84f)
                        lineTo(w * 0.50f, h * 0.67f)
                        lineTo(w * 0.25f, h * 0.84f)
                        lineTo(w * 0.34f, h * 0.55f)
                        lineTo(w * 0.10f, h * 0.37f)
                        lineTo(w * 0.40f, h * 0.36f)
                        close()
                    }
                    drawPath(path = path, color = drawColor)
                }
                "heart" -> {
                    val path = Path().apply {
                        moveTo(w * 0.50f, h * 0.85f)
                        cubicTo(w * 0.15f, h * 0.60f, w * 0.15f, h * 0.38f, w * 0.15f, h * 0.38f)
                        cubicTo(w * 0.15f, h * 0.25f, w * 0.25f, h * 0.18f, w * 0.35f, h * 0.18f)
                        cubicTo(w * 0.42f, h * 0.18f, w * 0.48f, h * 0.22f, w * 0.50f, h * 0.28f)
                        cubicTo(w * 0.52f, h * 0.22f, w * 0.58f, h * 0.18f, w * 0.65f, h * 0.18f)
                        cubicTo(w * 0.75f, h * 0.18f, w * 0.85f, h * 0.25f, w * 0.85f, h * 0.38f)
                        cubicTo(w * 0.85f, h * 0.60f, w * 0.50f, h * 0.85f, w * 0.50f, h * 0.85f)
                        close()
                    }
                    drawPath(path = path, color = drawColor)
                }
                "pentagon" -> {
                    val path = Path().apply {
                        moveTo(w * 0.50f, h * 0.08f)
                        lineTo(w * 0.90f, h * 0.37f)
                        lineTo(w * 0.75f, h * 0.84f)
                        lineTo(w * 0.25f, h * 0.84f)
                        lineTo(w * 0.10f, h * 0.37f)
                        close()
                    }
                    drawPath(path = path, color = drawColor)
                }
                "hexagon" -> {
                    val path = Path().apply {
                        moveTo(w * 0.50f, h * 0.08f)
                        lineTo(w * 0.86f, h * 0.29f)
                        lineTo(w * 0.86f, h * 0.71f)
                        lineTo(w * 0.50f, h * 0.92f)
                        lineTo(w * 0.14f, h * 0.71f)
                        lineTo(w * 0.14f, h * 0.29f)
                        close()
                    }
                    drawPath(path = path, color = drawColor)
                }
                "peach" -> {
                    // Stem & Leaf
                    val stemPath = Path().apply {
                        moveTo(w * 0.50f, h * 0.10f)
                        quadraticTo(w * 0.48f, h * 0.25f, w * 0.50f, h * 0.30f)
                    }
                    drawPath(stemPath, Color(0xFF5D4037), style = Stroke(width = w * 0.04f))

                    // Leaf
                    val leafPath = Path().apply {
                        moveTo(w * 0.52f, h * 0.20f)
                        quadraticTo(w * 0.75f, h * 0.10f, w * 0.80f, h * 0.25f)
                        quadraticTo(w * 0.65f, h * 0.32f, w * 0.52f, h * 0.22f)
                    }
                    drawPath(leafPath, Color(0xFF38B000))

                    // Peach Body
                    val peachPath = Path().apply {
                        moveTo(w * 0.50f, h * 0.28f)
                        cubicTo(w * 0.20f, h * 0.22f, w * 0.12f, h * 0.55f, w * 0.14f, h * 0.75f)
                        cubicTo(w * 0.16f, h * 0.92f, w * 0.40f, h * 0.96f, w * 0.50f, h * 0.92f)
                        cubicTo(w * 0.60f, h * 0.96f, w * 0.84f, h * 0.92f, w * 0.86f, h * 0.75f)
                        cubicTo(w * 0.88f, h * 0.55f, w * 0.80f, h * 0.22f, w * 0.50f, h * 0.28f)
                        close()
                    }
                    drawPath(peachPath, Color(0xFFFF758F))

                    // Cleft line
                    val cleftPath = Path().apply {
                        moveTo(w * 0.50f, h * 0.30f)
                        quadraticTo(w * 0.48f, h * 0.60f, w * 0.50f, h * 0.90f)
                    }
                    drawPath(cleftPath, Color(0xFFC9184A), style = Stroke(width = w * 0.025f))
                }
                "melon" -> {
                    // Yellow Melon Body
                    drawOval(
                        color = Color(0xFFFFD166),
                        topLeft = Offset(w * 0.12f, h * 0.15f),
                        size = Size(w * 0.76f, h * 0.70f)
                    )
                    // Melon Ribs
                    val rib1 = Path().apply {
                        moveTo(w * 0.48f, h * 0.16f)
                        quadraticTo(w * 0.22f, h * 0.50f, w * 0.48f, h * 0.84f)
                    }
                    drawPath(rib1, Color(0xFFE67700), style = Stroke(width = w * 0.02f))
                    val rib2 = Path().apply {
                        moveTo(w * 0.52f, h * 0.16f)
                        quadraticTo(w * 0.78f, h * 0.50f, w * 0.52f, h * 0.84f)
                    }
                    drawPath(rib2, Color(0xFFE67700), style = Stroke(width = w * 0.02f))
                }
                "apricot" -> {
                    // Golden apricot
                    drawCircle(Color(0xFFFFAA00), radius = w * 0.38f, center = center)
                    // Inner seed
                    drawOval(
                        color = Color(0xFF6F4125),
                        topLeft = Offset(w * 0.42f, h * 0.35f),
                        size = Size(w * 0.16f, h * 0.30f)
                    )
                }
                "plate" -> {
                    // Clean dining plate
                    drawCircle(Color(0xFFE2E8F0), radius = w * 0.44f, center = center)
                    drawCircle(Color.White, radius = w * 0.40f, center = center)
                    drawCircle(Color(0xFFE2E8F0), radius = w * 0.28f, center = center, style = Stroke(width = w * 0.02f))
                }
                "cup" -> {
                    // Clean drinking glass
                    val cupPath = Path().apply {
                        moveTo(w * 0.28f, h * 0.18f)
                        lineTo(w * 0.34f, h * 0.82f)
                        quadraticTo(w * 0.50f, h * 0.88f, w * 0.66f, h * 0.82f)
                        lineTo(w * 0.72f, h * 0.18f)
                        close()
                    }
                    drawPath(cupPath, Color(0xFFBAE6FD))
                    drawPath(cupPath, Color(0xFF0284C7), style = Stroke(width = w * 0.03f))
                }
                "bowl" -> {
                    // Clean porcelain bowl
                    val bowlPath = Path().apply {
                        moveTo(w * 0.15f, h * 0.35f)
                        cubicTo(w * 0.18f, h * 0.75f, w * 0.35f, h * 0.82f, w * 0.50f, h * 0.82f)
                        cubicTo(w * 0.65f, h * 0.82f, w * 0.82f, h * 0.75f, w * 0.85f, h * 0.35f)
                        close()
                    }
                    drawPath(bowlPath, Color(0xFF38BDF8))
                    drawOval(
                        color = Color.White,
                        topLeft = Offset(w * 0.15f, h * 0.25f),
                        size = Size(w * 0.70f, h * 0.22f)
                    )
                    drawOval(
                        color = Color(0xFF0284C7),
                        topLeft = Offset(w * 0.15f, h * 0.25f),
                        size = Size(w * 0.70f, h * 0.22f),
                        style = Stroke(width = w * 0.025f)
                    )
                }
                "pot" -> {
                    // Cooking pot
                    val potPath = Path().apply {
                        moveTo(w * 0.20f, h * 0.40f)
                        lineTo(w * 0.24f, h * 0.80f)
                        quadraticTo(w * 0.50f, h * 0.88f, w * 0.76f, h * 0.80f)
                        lineTo(w * 0.80f, h * 0.40f)
                        close()
                    }
                    drawPath(potPath, Color(0xFFE02424))
                    // Lid
                    val lidPath = Path().apply {
                        moveTo(w * 0.22f, h * 0.40f)
                        quadraticTo(w * 0.50f, h * 0.22f, w * 0.78f, h * 0.40f)
                        close()
                    }
                    drawPath(lidPath, Color(0xFFC81E1E))
                    // Knob
                    drawCircle(Color(0xFF334155), radius = w * 0.06f, center = Offset(w * 0.50f, h * 0.20f))
                }
                else -> {
                    drawCircle(color = drawColor, radius = w * 0.42f, center = center)
                }
            }
        }
    }
}
