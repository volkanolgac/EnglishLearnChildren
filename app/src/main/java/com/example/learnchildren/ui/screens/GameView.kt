package com.example.learnchildren.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learnchildren.audio.SpeechManager
import com.example.learnchildren.data.ProgressManager
import com.example.learnchildren.data.WordsRepository
import com.example.learnchildren.data.model.Word
import com.example.learnchildren.ui.components.AnswerButton
import com.example.learnchildren.ui.components.ButtonVisualState
import com.example.learnchildren.ui.components.CategoryCompleteScreen
import com.example.learnchildren.ui.components.ProgressDots
import com.example.learnchildren.ui.components.RewardScreen
import com.example.learnchildren.ui.components.WordCard
import com.example.learnchildren.ui.components.parseHexColor
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.widthIn

@Composable
fun GameView(
    categoryId: String,
    progressManager: ProgressManager,
    speechManager: SpeechManager,
    onBack: () -> Unit,
    onSelectCategory: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val coroutineScope = rememberCoroutineScope()
    val allWords = remember(categoryId) { WordsRepository.getWordsByCategory(categoryId) }
    val categoryInfo = remember(categoryId) { WordsRepository.CATEGORIES.find { it.id == categoryId } }
    val categoryIndex = remember(categoryId) { WordsRepository.CATEGORIES.indexOfFirst { it.id == categoryId } }
    val nextCategory = remember(categoryIndex) {
        if (categoryIndex in 0 until WordsRepository.CATEGORIES.size - 1) {
            WordsRepository.CATEGORIES[categoryIndex + 1]
        } else null
    }

    val progressState by progressManager.progress.collectAsState()

    var currentIndex by remember { mutableIntStateOf(0) }
    var unlockedCount by remember { mutableIntStateOf(1) }
    var trState by remember { mutableStateOf(ButtonVisualState.IDLE) }
    var enState by remember { mutableStateOf(ButtonVisualState.IDLE) }
    var isCooldown by remember { mutableStateOf(false) }
    var showReward by remember { mutableStateOf(false) }
    var showCategoryComplete by remember { mutableStateOf(false) }
    var bouncing by remember { mutableStateOf(false) }
    var justLearned by remember { mutableStateOf(false) }

    // Calculate unlocked words in this category
    LaunchedEffect(progressState, allWords) {
        var unlocked = 1
        for (i in allWords.indices) {
            if (progressManager.isWordLearned(allWords[i].id)) {
                unlocked = (i + 2).coerceAtMost(allWords.size)
            }
        }
        unlockedCount = unlocked.coerceAtLeast(1)

        val allLearned = allWords.all { progressManager.isWordLearned(it.id) }
        if (allLearned && nextCategory != null) {
            progressManager.unlockCategory(nextCategory.id)
        }
    }

    val availableWords = allWords.take(unlockedCount)
    val currentWord: Word = if (currentIndex in availableWords.indices) {
        availableWords[currentIndex]
    } else {
        allWords.firstOrNull() ?: Word("fallback", "Elma", "Apple", "fruits", emoji = "🍎")
    }

    val trTouches = progressManager.getTrTouches(currentWord.id)
    val enTouches = progressManager.getEnTouches(currentWord.id)
    val trMaxed = trTouches >= ProgressManager.LEARN_THRESHOLD
    val enMaxed = enTouches >= ProgressManager.LEARN_THRESHOLD

    val bgBaseColor = parseHexColor(currentWord.bgColor, Color(0xFFFFF8F0))
    val animatedBg by animateColorAsState(bgBaseColor, label = "ScreenBgColor")

    fun handlePress(lang: String) {
        if (showReward || showCategoryComplete || isCooldown) return

        isCooldown = true
        coroutineScope.launch {
            delay(2000)
            isCooldown = false
        }

        val wasAlreadyLearned = progressManager.isWordLearned(currentWord.id)
        val currentTrT = progressManager.getTrTouches(currentWord.id)
        val currentEnT = progressManager.getEnTouches(currentWord.id)

        if (lang == "tr") {
            speechManager.speakTr(currentWord.tr)
            trState = ButtonVisualState.CORRECT
            enState = ButtonVisualState.IDLE
            progressManager.recordTrTouch(currentWord.id)
        } else {
            speechManager.speakEn(currentWord.en)
            enState = ButtonVisualState.CORRECT
            trState = ButtonVisualState.IDLE
            progressManager.recordEnTouch(currentWord.id)
        }

        bouncing = true

        val newTrTouches = if (lang == "tr") currentTrT + 1 else currentTrT
        val newEnTouches = if (lang == "en") currentEnT + 1 else currentEnT
        val isNowLearned = newTrTouches >= ProgressManager.LEARN_THRESHOLD && newEnTouches >= ProgressManager.LEARN_THRESHOLD

        if (isNowLearned && !wasAlreadyLearned && !justLearned) {
            justLearned = true
            speechManager.playSuccessChime()
            coroutineScope.launch {
                delay(600)
                showReward = true
            }
        } else {
            coroutineScope.launch {
                delay(1200)
                trState = ButtonVisualState.IDLE
                enState = ButtonVisualState.IDLE
                bouncing = false
            }
        }
    }

    fun handleRewardDone() {
        showReward = false
        justLearned = false
        trState = ButtonVisualState.IDLE
        enState = ButtonVisualState.IDLE
        bouncing = false
        isCooldown = false

        val nextIdx = currentIndex + 1
        if (nextIdx < allWords.size) {
            unlockedCount = (unlockedCount + 1).coerceAtMost(allWords.size)
            currentIndex = nextIdx
        } else {
            val allLearned = allWords.all { progressManager.isWordLearned(it.id) }
            if (allLearned) {
                if (nextCategory != null) {
                    progressManager.unlockCategory(nextCategory.id)
                }
                showCategoryComplete = true
            } else {
                onBack()
            }
        }
    }

    fun handleNextCategory() {
        if (nextCategory != null) {
            progressManager.unlockCategory(nextCategory.id)
            onSelectCategory(nextCategory.id)
            showCategoryComplete = false
            currentIndex = 0
            unlockedCount = 1
            trState = ButtonVisualState.IDLE
            enState = ButtonVisualState.IDLE
            justLearned = false
            isCooldown = false
        } else {
            onBack()
        }
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(animatedBg),
        contentAlignment = Alignment.TopCenter
    ) {
        val screenHeight = maxHeight
        val screenWidth = maxWidth
        val isShortScreen = screenHeight < 680.dp
        val isCompactWidth = screenWidth < 360.dp
        val isLargeScreen = screenWidth >= 600.dp

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp)
                .padding(
                    horizontal = if (isCompactWidth) 12.dp else if (isLargeScreen) 24.dp else 16.dp,
                    vertical = if (isShortScreen) 8.dp else 12.dp
                )
        ) {
            // Top Bar Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 2.dp)
            ) {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.85f)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.size(44.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Ana Menü",
                            tint = Color(0xFF292524)
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White.copy(alpha = 0.85f),
                    shadowElevation = 2.dp,
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.6f))
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = categoryInfo?.emoji ?: "",
                            fontSize = if (isShortScreen) 18.sp else 20.sp
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = categoryInfo?.nameTr ?: "",
                            fontSize = if (isShortScreen) 15.sp else 16.sp,
                            fontWeight = FontWeight.Black,
                            color = Color(0xFF292524)
                        )
                    }
                }

                Box(modifier = Modifier.size(44.dp))
            }

            // Word Title & English Subtitle
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(vertical = if (isShortScreen) 2.dp else 4.dp)
            ) {
                Text(
                    text = currentWord.tr,
                    fontSize = if (isShortScreen) 30.sp else if (isLargeScreen) 44.sp else 36.sp,
                    fontWeight = FontWeight.Black,
                    color = Color(0xFF1C1917),
                    textAlign = TextAlign.Center,
                    letterSpacing = (-0.5).sp
                )
                Text(
                    text = currentWord.en,
                    fontSize = if (isShortScreen) 16.sp else 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF57534E),
                    textAlign = TextAlign.Center
                )
            }

            // Central Interactive Card
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = if (isShortScreen) 4.dp else 8.dp)
            ) {
                WordCard(
                    word = currentWord,
                    bouncing = bouncing,
                    onClick = { handlePress("tr") }
                )
            }

            // Bottom Controls (Progress Dots, TR/EN Answer Buttons, Carousel)
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = if (isShortScreen) 6.dp else 12.dp)
            ) {
                // Progress Dots
                ProgressDots(
                    trFilled = trTouches.coerceAtMost(ProgressManager.LEARN_THRESHOLD),
                    enFilled = enTouches.coerceAtMost(ProgressManager.LEARN_THRESHOLD),
                    max = ProgressManager.LEARN_THRESHOLD
                )

                Spacer(modifier = Modifier.height(if (isShortScreen) 6.dp else 10.dp))

                // Answer Buttons Row
                Row(
                    horizontalArrangement = Arrangement.spacedBy(if (isCompactWidth) 8.dp else 12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    AnswerButton(
                        label = currentWord.tr,
                        lang = "tr",
                        state = trState,
                        done = trMaxed,
                        disabled = isCooldown,
                        onClick = { handlePress("tr") },
                        modifier = Modifier.weight(1f)
                    )

                    AnswerButton(
                        label = currentWord.en,
                        lang = "en",
                        state = enState,
                        done = enMaxed,
                        disabled = isCooldown,
                        onClick = { handlePress("en") },
                        modifier = Modifier.weight(1f)
                    )
                }

                // Word Carousel Navigation (if more than 1 word unlocked)
                if (availableWords.size > 1) {
                    Spacer(modifier = Modifier.height(if (isShortScreen) 6.dp else 10.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        IconButton(
                            onClick = {
                                currentIndex = (currentIndex - 1 + availableWords.size) % availableWords.size
                                trState = ButtonVisualState.IDLE
                                enState = ButtonVisualState.IDLE
                                bouncing = false
                            },
                            modifier = Modifier
                                .size(38.dp)
                                .background(Color.White.copy(alpha = 0.85f), CircleShape)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                                contentDescription = "Önceki",
                                tint = Color(0xFF292524)
                            )
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Surface(
                            shape = CircleShape,
                            color = Color.White.copy(alpha = 0.8f),
                            shadowElevation = 1.dp
                        ) {
                            Text(
                                text = "${currentIndex + 1} / ${availableWords.size}",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Black,
                                color = Color(0xFF57534E),
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        IconButton(
                            onClick = {
                                currentIndex = (currentIndex + 1) % availableWords.size
                                trState = ButtonVisualState.IDLE
                                enState = ButtonVisualState.IDLE
                                bouncing = false
                            },
                            modifier = Modifier
                                .size(38.dp)
                                .background(Color.White.copy(alpha = 0.85f), CircleShape)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = "Sonraki",
                                tint = Color(0xFF292524)
                            )
                        }
                    }
                }
            }
        }

        // Reward Screen Modal
        AnimatedVisibility(
            visible = showReward,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            RewardScreen(
                wordTr = currentWord.tr,
                wordEn = currentWord.en,
                emoji = currentWord.emoji,
                illustration = currentWord.illustration,
                colorHex = currentWord.color,
                onDone = { handleRewardDone() }
            )
        }

        // Category Complete Modal
        AnimatedVisibility(
            visible = showCategoryComplete,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            CategoryCompleteScreen(
                categoryName = categoryInfo?.nameTr ?: "",
                categoryEmoji = categoryInfo?.emoji ?: "",
                hasNext = nextCategory != null,
                onNextCategory = { handleNextCategory() },
                onBackToHome = onBack
            )
        }
    }
}
