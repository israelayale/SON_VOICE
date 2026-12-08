package com.example.ui.screens

import android.app.Activity
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import androidx.credentials.GetCredentialResponse
import androidx.credentials.exceptions.GetCredentialCancellationException
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.example.data.AuthRepository
import com.example.ui.theme.AccentBlue
import com.example.ui.theme.AccentPurple
import com.example.ui.theme.DarkNavy
import com.example.ui.theme.SurfaceNavy
import kotlinx.coroutines.launch

private const val TAG = "SignInScreen"

@Composable
fun SignInScreen(onSignedIn: () -> Unit) {
  val context = LocalContext.current
  val coroutineScope = rememberCoroutineScope()
  var isLoading by remember { mutableStateOf(false) }
  var errorMessage by remember { mutableStateOf<String?>(null) }

  val webClientId = "886375413643-0tktnbk4a3vcgd5uikrb7di2n6s80dt6.apps.googleusercontent.com"

  fun handleGoogleSignIn() {
    isLoading = true
    errorMessage = null
    coroutineScope.launch {
      try {
        val credentialManager = CredentialManager.create(context)
        val googleIdOption = GetGoogleIdOption.Builder()
          .setServerClientId(webClientId)
          .setFilterByAuthorizedAccounts(false)
          .setAutoSelectEnabled(false)
          .build()

        val request = GetCredentialRequest.Builder()
          .addCredentialOption(googleIdOption)
          .build()

        val result = credentialManager.getCredential(context, request)
        handleCredential(result, onSignedIn) { err ->
          errorMessage = err
          isLoading = false
        }
      } catch (e: GetCredentialCancellationException) {
        Log.w(TAG, "Sign-in cancelled by user", e)
        isLoading = false
      } catch (e: Exception) {
        Log.e(TAG, "Sign-in failed", e)
        errorMessage = e.localizedMessage ?: "Sign-in failed."
        isLoading = false
      }
    }
  }

  Box(
    modifier = Modifier
      .fillMaxSize()
      .background(DarkNavy)
      .padding(24.dp),
    contentAlignment = Alignment.Center
  ) {
    Card(
      modifier = Modifier
        .fillMaxWidth()
        .widthIn(max = 420.dp),
      colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
      shape = RoundedCornerShape(24.dp)
    ) {
      Column(
        modifier = Modifier.padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp)
      ) {
        Box(
          modifier = Modifier
            .size(80.dp)
            .clip(CircleShape)
            .background(
              Brush.horizontalGradient(listOf(AccentBlue, AccentPurple))
            ),
          contentAlignment = Alignment.Center
        ) {
          Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = Color.White, modifier = Modifier.size(40.dp))
        }

        Text(
          text = "SON VOICE",
          fontWeight = FontWeight.Bold,
          fontSize = 28.sp,
          color = Color.White
        )

        Text(
          text = "Intelligent Multilingual AI Language Learning Platform. Sign in with Google to sync your progress.",
          textAlign = TextAlign.Center,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          fontSize = 14.sp
        )

        if (errorMessage != null) {
          Surface(
            shape = RoundedCornerShape(8.dp),
            color = MaterialTheme.colorScheme.errorContainer
          ) {
            Text(
              text = errorMessage!!,
              color = MaterialTheme.colorScheme.onErrorContainer,
              modifier = Modifier.padding(12.dp),
              fontSize = 13.sp
            )
          }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
          onClick = { handleGoogleSignIn() },
          modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
          shape = RoundedCornerShape(14.dp),
          colors = ButtonDefaults.buttonColors(containerColor = AccentBlue),
          enabled = !isLoading
        ) {
          if (isLoading) {
            CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color.White)
          } else {
            Icon(Icons.Default.School, contentDescription = null, tint = Color.White)
            Spacer(modifier = Modifier.width(10.dp))
            Text(text = "Sign in with Google", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.White)
          }
        }
      }
    }
  }
}

private suspend fun handleCredential(
  result: GetCredentialResponse,
  onSuccess: () -> Unit,
  onError: (String) -> Unit
) {
  val credential = result.credential
  if (credential is androidx.credentials.CustomCredential &&
      credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
    try {
      val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)
      val idToken = googleIdTokenCredential.idToken
      val authResult = AuthRepository.signInWithGoogleCredential(idToken)
      if (authResult != null) {
        onSuccess()
      } else {
        onError("Firebase authentication failed.")
      }
    } catch (e: Exception) {
      Log.e(TAG, "Failed to parse Google ID token", e)
      onError(e.localizedMessage ?: "Credential parsing failed.")
    }
  } else {
    onError("Unexpected credential type.")
  }
}
