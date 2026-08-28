package com.example.learnchildren

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.learnchildren.audio.SpeechManager
import com.example.learnchildren.data.ProgressManager
import com.example.learnchildren.data.model.ScreenState
import com.example.learnchildren.ui.screens.GameView
import com.example.learnchildren.ui.screens.HomeView
import com.example.learnchildren.ui.screens.ParentView
import com.example.learnchildren.ui.theme.LearnChildrenTheme
import com.example.learnchildren.ui.theme.WarmCream

class MainActivity : ComponentActivity() {

    private lateinit var speechManager: SpeechManager
    private lateinit var progressManager: ProgressManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        speechManager = SpeechManager(this)
        progressManager = ProgressManager(this)

        setContent {
            LearnChildrenTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .safeDrawingPadding(),
                    color = WarmCream
                ) {
                    LearnChildrenApp(
                        progressManager = progressManager,
                        speechManager = speechManager
                    )
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        speechManager.shutdown()
    }
}

@Composable
fun LearnChildrenApp(
    progressManager: ProgressManager,
    speechManager: SpeechManager
) {
    var screenState by remember { mutableStateOf<ScreenState>(ScreenState.Home) }

    BackHandler(enabled = screenState !is ScreenState.Home) {
        screenState = ScreenState.Home
    }

    AnimatedContent(
        targetState = screenState,
        transitionSpec = {
            when {
                targetState is ScreenState.Game && initialState is ScreenState.Home -> {
                    (slideInHorizontally { width -> width } + fadeIn()).togetherWith(
                        slideOutHorizontally { width -> -width / 3 } + fadeOut()
                    )
                }
                targetState is ScreenState.Parent && initialState is ScreenState.Home -> {
                    (slideInHorizontally { width -> width } + fadeIn()).togetherWith(
                        slideOutHorizontally { width -> -width / 3 } + fadeOut()
                    )
                }
                else -> {
                    (slideInHorizontally { width -> -width / 3 } + fadeIn()).togetherWith(
                        slideOutHorizontally { width -> width } + fadeOut()
                    )
                }
            }
        },
        label = "ScreenTransition"
    ) { screen ->
        when (screen) {
            is ScreenState.Home -> {
                HomeView(
                    progressManager = progressManager,
                    onSelectCategory = { catId ->
                        screenState = ScreenState.Game(catId)
                    },
                    onOpenParent = {
                        screenState = ScreenState.Parent
                    }
                )
            }
            is ScreenState.Game -> {
                GameView(
                    categoryId = screen.categoryId,
                    progressManager = progressManager,
                    speechManager = speechManager,
                    onBack = {
                        screenState = ScreenState.Home
                    },
                    onSelectCategory = { nextCatId ->
                        screenState = ScreenState.Game(nextCatId)
                    }
                )
            }
            is ScreenState.Parent -> {
                ParentView(
                    progressManager = progressManager,
                    onBack = {
                        screenState = ScreenState.Home
                    }
                )
            }
        }
    }
}
