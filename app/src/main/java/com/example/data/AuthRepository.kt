package com.example.data

import android.content.Context
import android.util.Log
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.tasks.await

private const val TAG = "AuthRepository"

object AuthRepository {
  private val auth: FirebaseAuth get() = FirebaseAuth.getInstance()

  val currentUser get() = auth.currentUser

  fun signOut() {
    auth.signOut()
  }

  suspend fun signInWithGoogleCredential(idToken: String): AuthResult? {
    return try {
      val credential = GoogleAuthProvider.getCredential(idToken, null)
      auth.signInWithCredential(credential).await()
    } catch (e: Exception) {
      Log.e(TAG, "Google sign in with credential failed", e)
      null
    }
  }
}
