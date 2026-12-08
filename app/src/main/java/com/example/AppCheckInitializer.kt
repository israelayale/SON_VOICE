package com.example

import android.content.Context
import android.content.Intent
import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.appcheck.appCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory

fun configureAppCheck(context: Context, intent: Intent?) {
  try {
    val firebaseAppCheck = Firebase.appCheck
    val prefs = context.getSharedPreferences("com.google.firebase.appcheck.debug.store", Context.MODE_PRIVATE)
    val debugToken = intent?.getStringExtra("FIREBASE_APPCHECK_DEBUG_TOKEN")
    if (!debugToken.isNullOrBlank()) {
      prefs.edit().putString("debug_token", debugToken).commit()
    } else if (prefs.getString("debug_token", null) == null) {
      val generatedToken = java.util.UUID.randomUUID().toString()
      prefs.edit().putString("debug_token", generatedToken).commit()
    }
    firebaseAppCheck.installAppCheckProviderFactory(DebugAppCheckProviderFactory.getInstance())
  } catch (e: Exception) {
    Log.e("AppCheckInitializer", "Failed to initialize App Check", e)
  }
}
