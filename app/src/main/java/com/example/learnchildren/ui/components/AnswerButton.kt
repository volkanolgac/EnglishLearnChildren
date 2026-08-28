package com.example.learnchildren.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

enum class ButtonVisualState {
    IDLE, CORRECT, WRONG
}

fun formatButtonLabel(text: String, lang: String): String {
    return if (lang == "tr") {
        text.uppercase(Locale.forLanguageTag("tr-TR"))
    } else {
        text.uppercase(Locale.US)
    }
}

@Composable
fun AnswerButton(
    label: String,
    lang: String,
    state: ButtonVisualState,
    done: Boolean = false,
    disabled: Boolean = false,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val formatted = formatButtonLabel(label, lang)

    val scale by animateFloatAsState(
        targetValue = if (state == ButtonVisualState.CORRECT) 1.05f else 1.0f,
        animationSpec = tween(durationMillis = 200, easing = FastOutSlowInEasing),
        label = "ButtonScale"
    )

    val (bgColor, borderColor, textColor, tagBg, tagText) = when {
        state == ButtonVisualState.CORRECT -> Tuple5(
            Color(0xFF10B981),
            Color(0xFF059669),
            Color.White,
            Color(0xFF047857),
            Color.White
        )
        state == ButtonVisualState.WRONG -> Tuple5(
            Color(0xFFF43F5E),
            Color(0xFFE11D48),
            Color.White,
            Color(0xFFBE123C),
            Color.White
        )
        done -> Tuple5(
            Color(0xFFECFDF5),
            Color(0xFF34D399),
            Color(0xFF065F46),
            Color(0xFFA7F3D0),
            Color(0xFF065F46)
        )
        else -> Tuple5(
            Color.White,
            Color(0xFFFDE68A),
            Color(0xFF292524),
            Color(0xFFFEF3C7),
            Color(0xFF92400E)
        )
    }

    val animatedBg by animateColorAsState(bgColor, label = "BgColor")
    val animatedBorder by animateColorAsState(borderColor, label = "BorderColor")

    val fontSize = when {
        formatted.length <= 5 -> 22.sp
        formatted.length <= 8 -> 18.sp
        formatted.length <= 11 -> 15.sp
        else -> 13.sp
    }

    Card(
        onClick = onClick,
        enabled = !disabled,
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = animatedBg,
            disabledContainerColor = animatedBg.copy(alpha = 0.8f)
        ),
        border = BorderStroke(2.5.dp, animatedBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = modifier
            .scale(scale)
            .heightIn(min = 68.dp, max = 90.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = formatted,
                    fontSize = fontSize,
                    fontWeight = FontWeight.Black,
                    color = textColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.width(4.dp))
                if (done) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Öğrenildi",
                        tint = if (state == ButtonVisualState.CORRECT) Color.White else Color(0xFF059669),
                        modifier = Modifier.size(20.dp)
                    )
                } else {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Dinle",
                        tint = textColor.copy(alpha = 0.6f),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = tagBg,
                modifier = Modifier.padding(horizontal = 4.dp)
            ) {
                Text(
                    text = if (lang == "tr") "TR" else "EN",
                    color = tagText,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                )
            }
        }
    }
}

private data class Tuple5<A, B, C, D, E>(
    val a: A, val b: B, val c: C, val d: D, val e: E
)
