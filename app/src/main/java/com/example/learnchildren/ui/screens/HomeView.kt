package com.example.learnchildren.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.People
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learnchildren.data.ProgressManager
import com.example.learnchildren.data.WordsRepository
import com.example.learnchildren.ui.components.CategoryCard
import com.example.learnchildren.ui.components.CuteSun

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.widthIn

@Composable
fun HomeView(
    progressManager: ProgressManager,
    onSelectCategory: (String) -> Unit,
    onOpenParent: () -> Unit,
    modifier: Modifier = Modifier
) {
    val progressState by progressManager.progress.collectAsState()

    val totalLearned = WordsRepository.WORDS.count { progressManager.isWordLearned(it.id) }
    val totalWords = WordsRepository.WORDS.size

    BoxWithConstraints(
        contentAlignment = Alignment.TopCenter,
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFFFF8F0))
    ) {
        val screenWidth = maxWidth
        val isCompactWidth = screenWidth < 360.dp
        val isLargeScreen = screenWidth >= 600.dp

        val horizontalPadding = when {
            isCompactWidth -> 12.dp
            isLargeScreen -> 24.dp
            else -> 16.dp
        }
        val gridItemSpacing = if (isCompactWidth) 10.dp else 14.dp

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = if (isCompactWidth) 135.dp else 150.dp),
            contentPadding = PaddingValues(
                start = horizontalPadding,
                end = horizontalPadding,
                top = if (isLargeScreen) 24.dp else 16.dp,
                bottom = 40.dp
            ),
            horizontalArrangement = Arrangement.spacedBy(gridItemSpacing),
            verticalArrangement = Arrangement.spacedBy(gridItemSpacing),
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp)
        ) {
            // Header Section (Span all columns)
            item(span = { GridItemSpan(maxLineSpan) }) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                ) {
                    CuteSun(size = if (isCompactWidth) 90.dp else if (isLargeScreen) 130.dp else 110.dp)

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Öğrenelim!",
                        fontSize = if (isCompactWidth) 34.sp else if (isLargeScreen) 48.sp else 42.sp,
                        fontWeight = FontWeight.Black,
                        color = Color(0xFFFF6B6B),
                        textAlign = TextAlign.Center,
                        letterSpacing = (-0.5).sp
                    )

                    Text(
                        text = "Nesnelerin Türkçe ve İngilizce adlarını eğlenerek öğren!",
                        fontSize = if (isCompactWidth) 13.sp else 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF78716C),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = 4.dp, start = 12.dp, end = 12.dp)
                    )
                }
            }

        // Global Progress Banner (if learned > 0)
        if (totalLearned > 0) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFEF3C7)),
                    border = androidx.compose.foundation.BorderStroke(2.dp, Color(0xFFFCD34D)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "⭐", fontSize = 28.sp)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "$totalLearned / $totalWords Kelime",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Color(0xFF292524)
                                )
                                Text(
                                    text = "Öğrenme yolculuğun harika gidiyor!",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF78716C)
                                )
                            }
                        }

                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = Color(0xFFF59E0B),
                            modifier = Modifier.size(26.dp)
                        )
                    }
                }
            }
        }

        // Categories Header Title
        item(span = { GridItemSpan(maxLineSpan) }) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp, bottom = 4.dp, start = 4.dp, end = 4.dp)
            ) {
                Text(
                    text = "Kategoriler",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Black,
                    color = Color(0xFF292524)
                )
                Text(
                    text = "${WordsRepository.CATEGORIES.size} Bölüm",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Black,
                    color = Color(0xFFA8A29E)
                )
            }
        }

        // Category Cards Grid
        items(WordsRepository.CATEGORIES, key = { it.id }) { cat ->
            val unlocked = progressManager.isCategoryUnlocked(cat.id)
            val wordsInCat = WordsRepository.getWordsByCategory(cat.id)
            val learnedInCat = wordsInCat.count { progressManager.isWordLearned(it.id) }

            CategoryCard(
                category = cat,
                unlocked = unlocked,
                learnedCount = learnedInCat,
                totalCount = wordsInCat.size,
                onClick = { onSelectCategory(cat.id) }
            )
        }

        // Parent Area Entry Button (Span all columns)
        item(span = { GridItemSpan(maxLineSpan) }) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp, bottom = 16.dp)
            ) {
                Button(
                    onClick = onOpenParent,
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFE7E5E4),
                        contentColor = Color(0xFF44403C)
                    ),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
                    contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.People,
                        contentDescription = "Ebeveyn Alanı",
                        tint = Color(0xFF57534E),
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "👨‍👩‍👧 Ebeveyn Alanı",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
}
