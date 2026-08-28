package com.example.learnchildren.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProgressDots(
    trFilled: Int,
    enFilled: Int,
    max: Int = 3,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = Color.White.copy(alpha = 0.85f),
        shadowElevation = 2.dp,
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFEF3C7)),
        modifier = modifier.padding(horizontal = 4.dp, vertical = 2.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
        ) {
            // Turkish Dots
            Text(
                text = "TR",
                fontSize = 11.sp,
                fontWeight = FontWeight.Black,
                color = Color(0xFFB45309)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                for (i in 0 until max) {
                    val active = i < trFilled
                    val dotColor by animateColorAsState(
                        if (active) Color(0xFFFBBF24) else Color(0xFFE7E5E4),
                        label = "TrDotColor"
                    )
                    val scale by animateFloatAsState(
                        if (active) 1.15f else 1.0f,
                        label = "TrDotScale"
                    )

                    Box(
                        modifier = Modifier
                            .scale(scale)
                            .size(10.dp)
                            .background(dotColor, CircleShape)
                            .then(
                                if (active) {
                                    Modifier.border(1.5.dp, Color(0xFFFDE68A), CircleShape)
                                } else Modifier
                            )
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))
            Box(
                modifier = Modifier
                    .width(1.dp)
                    .height(14.dp)
                    .background(Color(0xFFD6D3D1))
            )
            Spacer(modifier = Modifier.width(12.dp))

            // English Dots
            Text(
                text = "EN",
                fontSize = 11.sp,
                fontWeight = FontWeight.Black,
                color = Color(0xFF0369A1)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                for (i in 0 until max) {
                    val active = i < enFilled
                    val dotColor by animateColorAsState(
                        if (active) Color(0xFF38BDF8) else Color(0xFFE7E5E4),
                        label = "EnDotColor"
                    )
                    val scale by animateFloatAsState(
                        if (active) 1.15f else 1.0f,
                        label = "EnDotScale"
                    )

                    Box(
                        modifier = Modifier
                            .scale(scale)
                            .size(10.dp)
                            .background(dotColor, CircleShape)
                            .then(
                                if (active) {
                                    Modifier.border(1.5.dp, Color(0xFFBAE6FD), CircleShape)
                                } else Modifier
                            )
                    )
                }
            }
        }
    }
}
