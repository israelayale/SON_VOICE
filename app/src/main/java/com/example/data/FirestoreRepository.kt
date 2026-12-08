package com.example.data

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

private const val TAG = "FirestoreRepository"

object FirestoreRepository {
  private val db: FirebaseFirestore get() = FirebaseFirestore.getInstance()

  suspend fun saveProgress(progress: UserProgress) {
    if (progress.userId.isBlank()) return
    try {
      db.collection("users").document(progress.userId).set(progress).await()
    } catch (e: Exception) {
      Log.e(TAG, "Failed to save user progress", e)
    }
  }

  suspend fun loadProgress(userId: String): UserProgress? {
    if (userId.isBlank()) return null
    return try {
      val doc = db.collection("users").document(userId).get().await()
      if (doc.exists()) {
        doc.toObject(UserProgress::class.java)
      } else {
        null
      }
    } catch (e: Exception) {
      Log.e(TAG, "Failed to load user progress", e)
      null
    }
  }
}
