# ProGuard rules for LearnChildren

# Keep Compose & Material3 runtime
-keep class androidx.compose.** { *; }
-dontwarn androidx.compose.**

# Keep Kotlin Coroutines
-keep class kotlinx.coroutines.** { *; }
-dontwarn kotlinx.coroutines.**

# Keep TextToSpeech and Audio models
-keep class android.speech.tts.** { *; }
-keep class com.example.learnchildren.data.model.** { *; }
-keepclassmembers class com.example.learnchildren.data.model.** { *; }

