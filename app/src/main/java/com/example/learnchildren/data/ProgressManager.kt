package com.example.learnchildren.data

import android.content.Context
import android.content.SharedPreferences
import com.example.learnchildren.data.model.ProgressState
import com.example.learnchildren.data.model.WordProgress
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject

class ProgressManager(context: Context) {

    companion object {
        const val PREFS_NAME = "learnchildren_prefs"
        const val KEY_PROGRESS_DATA = "@ogrenelim_progress_v2"
        const val LEARN_THRESHOLD = 3
    }

    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _progress = MutableStateFlow(loadProgress())
    val progress: StateFlow<ProgressState> = _progress.asStateFlow()

    private fun loadProgress(): ProgressState {
        val rawJson = prefs.getString(KEY_PROGRESS_DATA, null) ?: return ProgressState()
        return try {
            val root = JSONObject(rawJson)
            val totalTouches = root.optInt("totalTouches", 0)
            val totalCorrect = root.optInt("totalCorrect", 0)

            val unlockedCategoriesList = mutableListOf<String>()
            val unlockedArray = root.optJSONArray("unlockedCategories")
            if (unlockedArray != null) {
                for (i in 0 until unlockedArray.length()) {
                    unlockedCategoriesList.add(unlockedArray.getString(i))
                }
            }
            if (!unlockedCategoriesList.contains("fruits")) {
                unlockedCategoriesList.add(0, "fruits")
            }

            val wordMap = mutableMapOf<String, WordProgress>()
            val wordProgressObj = root.optJSONObject("wordProgress")
            if (wordProgressObj != null) {
                val keys = wordProgressObj.keys()
                while (keys.hasNext()) {
                    val key = keys.next()
                    val wp = wordProgressObj.getJSONObject(key)
                    val trTouches = wp.optInt("trTouches", 0)
                    val enTouches = wp.optInt("enTouches", 0)
                    val learned = wp.optBoolean("learned", trTouches >= LEARN_THRESHOLD && enTouches >= LEARN_THRESHOLD)
                    wordMap[key] = WordProgress(
                        wordId = key,
                        trTouches = trTouches,
                        enTouches = enTouches,
                        learned = learned
                    )
                }
            }

            ProgressState(
                wordProgress = wordMap,
                unlockedCategories = unlockedCategoriesList,
                totalCorrect = totalCorrect,
                totalTouches = totalTouches
            )
        } catch (e: Exception) {
            ProgressState()
        }
    }

    private fun saveProgress(state: ProgressState) {
        try {
            val root = JSONObject()
            root.put("totalTouches", state.totalTouches)
            root.put("totalCorrect", state.totalCorrect)

            val catArray = JSONArray()
            state.unlockedCategories.forEach { catArray.put(it) }
            root.put("unlockedCategories", catArray)

            val wordObj = JSONObject()
            state.wordProgress.forEach { (key, wp) ->
                val item = JSONObject()
                item.put("wordId", wp.wordId)
                item.put("trTouches", wp.trTouches)
                item.put("enTouches", wp.enTouches)
                item.put("learned", wp.learned)
                wordObj.put(key, item)
            }
            root.put("wordProgress", wordObj)

            prefs.edit().putString(KEY_PROGRESS_DATA, root.toString()).apply()
        } catch (e: Exception) {
            // Ignored
        }
    }

    fun recordTrTouch(wordId: String) {
        val current = _progress.value
        val existing = current.wordProgress[wordId] ?: WordProgress(wordId = wordId)
        val tr = existing.trTouches + 1
        val learned = tr >= LEARN_THRESHOLD && existing.enTouches >= LEARN_THRESHOLD
        val newMap = current.wordProgress.toMutableMap()
        newMap[wordId] = existing.copy(trTouches = tr, learned = learned)

        val updated = current.copy(
            totalTouches = current.totalTouches + 1,
            totalCorrect = current.totalCorrect + 1,
            wordProgress = newMap
        )
        _progress.value = updated
        saveProgress(updated)
    }

    fun recordEnTouch(wordId: String) {
        val current = _progress.value
        val existing = current.wordProgress[wordId] ?: WordProgress(wordId = wordId)
        val en = existing.enTouches + 1
        val learned = existing.trTouches >= LEARN_THRESHOLD && en >= LEARN_THRESHOLD
        val newMap = current.wordProgress.toMutableMap()
        newMap[wordId] = existing.copy(enTouches = en, learned = learned)

        val updated = current.copy(
            totalTouches = current.totalTouches + 1,
            totalCorrect = current.totalCorrect + 1,
            wordProgress = newMap
        )
        _progress.value = updated
        saveProgress(updated)
    }

    fun unlockCategory(categoryId: String) {
        val current = _progress.value
        if (current.unlockedCategories.contains(categoryId)) return
        val updated = current.copy(
            unlockedCategories = current.unlockedCategories + categoryId
        )
        _progress.value = updated
        saveProgress(updated)
    }

    fun resetProgress() {
        val defaultState = ProgressState()
        _progress.value = defaultState
        saveProgress(defaultState)
    }

    fun getTrTouches(wordId: String): Int {
        return _progress.value.wordProgress[wordId]?.trTouches ?: 0
    }

    fun getEnTouches(wordId: String): Int {
        return _progress.value.wordProgress[wordId]?.enTouches ?: 0
    }

    fun isWordLearned(wordId: String): Boolean {
        return _progress.value.wordProgress[wordId]?.learned ?: false
    }

    fun isCategoryUnlocked(categoryId: String): Boolean {
        val current = _progress.value
        val catIndex = WordsRepository.CATEGORIES.indexOfFirst { it.id === categoryId }
        if (catIndex <= 0) return true

        if (current.unlockedCategories.contains(categoryId)) {
            return true
        }

        // Check if previous category is 100% completed
        val prevCategory = WordsRepository.CATEGORIES[catIndex - 1]
        val prevWords = WordsRepository.getWordsByCategory(prevCategory.id)
        return prevWords.isNotEmpty() && prevWords.all { isWordLearned(it.id) }
    }
}
