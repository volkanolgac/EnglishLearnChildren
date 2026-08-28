package com.example.learnchildren.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learnchildren.data.model.Word

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.ui.unit.coerceIn
import androidx.compose.ui.unit.min

@Composable
fun WordCard(
    word: Word,
    bouncing: Boolean = false,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val offsetY = remember { Animatable(0f) }

    LaunchedEffect(bouncing) {
        if (bouncing) {
            offsetY.animateTo(
                targetValue = -30f,
                animationSpec = tween(durationMillis = 150, easing = FastOutSlowInEasing)
            )
            offsetY.animateTo(
                targetValue = 0f,
                animationSpec = tween(durationMillis = 150, easing = FastOutSlowInEasing)
            )
            offsetY.animateTo(
                targetValue = -15f,
                animationSpec = tween(durationMillis = 100, easing = FastOutSlowInEasing)
            )
            offsetY.animateTo(
                targetValue = 0f,
                animationSpec = tween(durationMillis = 100, easing = FastOutSlowInEasing)
            )
        }
    }

    val cardBg = parseHexColor(word.bgColor, Color(0xFFFFE8E8))
    val interactionSource = remember { MutableInteractionSource() }

    Card(
        shape = RoundedCornerShape(36.dp),
        colors = CardDefaults.cardColors(containerColor = cardBg),
        border = BorderStroke(4.dp, Color.White.copy(alpha = 0.9f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        modifier = modifier
            .fillMaxWidth(0.85f)
            .widthIn(max = 340.dp)
            .aspectRatio(1f)
            .offset(y = offsetY.value.dp)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            contentAlignment = Alignment.Center
        ) {
            val minDim = min(maxWidth, maxHeight)
            val illustSize = (minDim * 0.72f).coerceIn(90.dp, 210.dp)
            val emojiSize = (minDim.value * 0.44f).coerceIn(60f, 120f).sp

            if (!word.illustration.isNullOrBlank()) {
                CustomIllustration(
                    type = word.illustration,
                    colorHex = word.color,
                    size = illustSize
                )
            } else {
                Text(
                    text = word.emoji,
                    fontSize = emojiSize,
                    lineHeight = emojiSize * 1.1f,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
