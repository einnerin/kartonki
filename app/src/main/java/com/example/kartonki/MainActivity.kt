package com.example.kartonki

import android.content.pm.ActivityInfo
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.navigation.compose.rememberNavController
import com.example.kartonki.data.remote.FirebaseAuthManager
import com.example.kartonki.ui.navigation.AppNavGraph
import com.example.kartonki.ui.screen.home.MainViewModel
import com.example.kartonki.ui.theme.KartonkiTheme
import com.example.kartonki.ui.theme.LocalAppStrings
import com.example.kartonki.ui.theme.LocalAutoSpeak
import com.example.kartonki.ui.theme.LocalTtsManager
import com.example.kartonki.ui.theme.appStringsFor
import com.example.kartonki.util.TtsManager
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val mainViewModel: MainViewModel by viewModels()

    @Inject lateinit var authManager: FirebaseAuthManager
    @Inject lateinit var ttsManager: TtsManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val isDarkTheme by mainViewModel.isDarkTheme.collectAsStateWithLifecycle()
            val nativeLanguage by mainViewModel.nativeLanguage.collectAsStateWithLifecycle()
            val lockPortrait by mainViewModel.lockPortraitOrientation.collectAsStateWithLifecycle()
            val autoSpeak by mainViewModel.autoSpeakAfterAnswer.collectAsStateWithLifecycle()
            // Applies setting reactively — toggle in Settings updates orientation
            // immediately without requiring an app restart.
            LaunchedEffect(lockPortrait) {
                requestedOrientation = if (lockPortrait) {
                    ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
                } else {
                    ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
                }
            }
            // Status/navigation bar icons follow the app theme, not the system one.
            LaunchedEffect(isDarkTheme) {
                val transparent = android.graphics.Color.TRANSPARENT
                val style = if (isDarkTheme) SystemBarStyle.dark(transparent)
                            else SystemBarStyle.light(transparent, transparent)
                enableEdgeToEdge(statusBarStyle = style, navigationBarStyle = style)
            }
            KartonkiTheme(darkTheme = isDarkTheme) {
                CompositionLocalProvider(
                    LocalAppStrings provides appStringsFor(nativeLanguage),
                    LocalTtsManager provides ttsManager,
                    LocalAutoSpeak provides autoSpeak,
                ) {
                    val navController = rememberNavController()
                    AppNavGraph(navController = navController, authManager = authManager)
                }
            }
        }
    }

    override fun onDestroy() {
        // Release the native TTS engine only on a real finish, not on config-change
        // recreation (TtsManager re-inits lazily if used again).
        if (isFinishing) ttsManager.shutdown()
        super.onDestroy()
    }
}
