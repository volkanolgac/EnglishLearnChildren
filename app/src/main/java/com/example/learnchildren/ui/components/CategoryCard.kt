package com.example.learnchildren.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learnchildren.data.model.Category

@Composable
fun CategoryCard(
    category: Category,
    unlocked: Boolean,
    learnedCount: Int,
    totalCount: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isComplete = learnedCount >= totalCount && totalCount > 0
    val cardBg = if (unlocked) parseHexColor(category.bgColor, Color.White) else Color(0xFFF5F5F4)

    Card(
        onClick = onClick,
        enabled = unlocked,
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(
            containerColor = cardBg,
            disabledContainerColor = Color(0xFFF5F5F4)
        ),
        border = BorderStroke(
            width = 2.dp,
            color = if (unlocked) Color.White.copy(alpha = 0.9f) else Color(0xFFE7E5E4)
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (unlocked) 6.dp else 0.dp,
            pressedElevation = 2.dp
        ),
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 165.dp, max = 185.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            // Lock or Complete Badges
            if (!unlocked) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .size(26.dp)
                        .background(Color(0xFFE7E5E4), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = "Kilitli",
                        tint = Color(0xFF78716C),
                        modifier = Modifier.size(15.dp)
                    )
                }
            } else if (isComplete) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0xFF10B981),
                    modifier = Modifier.align(Alignment.TopEnd)
                ) {
                    Text(
                        text = "✓ Tamam",
                        color = Color.White,
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Black,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxSize()
            ) {
                Text(
                    text = category.emoji,
                    fontSize = 40.sp,
                    lineHeight = 44.sp,
                    modifier = Modifier.padding(top = 2.dp)
                )

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = category.nameTr,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (unlocked) Color(0xFF292524) else Color(0xFFA8A29E),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = category.nameEn,
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = if (unlocked) Color(0xFF78716C) else Color(0xFFA8A29E),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        textAlign = TextAlign.Center
                    )
                }

                if (unlocked) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        val progress = if (totalCount > 0) (learnedCount.toFloat() / totalCount).coerceIn(0f, 1f) else 0f
                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp)),
                            color = Color(0xFF10B981),
                            trackColor = Color.Black.copy(alpha = 0.08f),
                            strokeCap = StrokeCap.Round
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = "$learnedCount / $totalCount kelime",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF78716C)
                        )
                    }
                } else {
                    Text(
                        text = "🔒 Kilitli",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFA8A29E),
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                }
            }
        }
    }
}
