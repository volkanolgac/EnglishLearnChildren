package com.example.learnchildren.data.model

data class Word(
    val id: String,
    val tr: String,
    val en: String,
    val category: String,
    val image: String = "",
    val bgColor: String = "#FFE8E8",
    val emoji: String,
    val illustration: String? = null,
    val color: String? = null
)

data class Category(
    val id: String,
    val nameTr: String,
    val nameEn: String,
    val emoji: String,
    val bgColor: String,
    val unlockAfter: Int
)

data class WordProgress(
    val wordId: String,
    val trTouches: Int = 0,
    val enTouches: Int = 0,
    val learned: Boolean = false
)

data class ProgressState(
    val wordProgress: Map<String, WordProgress> = emptyMap(),
    val unlockedCategories: List<String> = listOf("fruits"),
    val totalCorrect: Int = 0,
    val totalTouches: Int = 0
)

sealed class ScreenState {
    data object Home : ScreenState()
    data class Game(val categoryId: String) : ScreenState()
    data object Parent : ScreenState()
}
