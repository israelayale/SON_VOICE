package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.data.AuthRepository
import com.example.ui.navigation.SonVoiceNavGraph
import com.example.ui.screens.SignInScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.AiTutorViewModel

class MainActivity : ComponentActivity() {

  private val aiTutorViewModel: AiTutorViewModel by viewModels()

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()

    // Configure Firebase App Check (Required for Firebase AI Logic)
    configureAppCheck(this, intent)

    setContent {
      MyApplicationTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
          var isSignedIn by remember { mutableStateOf(AuthRepository.currentUser != null) }

          if (isSignedIn) {
            SonVoiceNavGraph(viewModel = aiTutorViewModel)
          } else {
            SignInScreen(
              onSignedIn = {
                isSignedIn = true
              }
            )
          }
        }
      }
    }
  }
}
