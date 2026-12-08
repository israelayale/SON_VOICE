package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AuthRepository
import com.example.ui.theme.AccentBlue
import com.example.ui.theme.SurfaceNavy
import com.example.viewmodel.AiTutorViewModel

@Composable
fun SettingsScreen(viewModel: AiTutorViewModel) {
  val targetLang by viewModel.targetLanguage.collectAsState()
  val currentUser = AuthRepository.currentUser

  LazyColumn(
    modifier = Modifier
      .fillMaxSize()
      .padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    item {
      Text(
        text = "Settings & Preferences",
        style = MaterialTheme.typography.headlineMedium,
        fontWeight = FontWeight.Bold
      )
      Text(
        text = "Customize your SON VOICE language learning experience.",
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        fontSize = 14.sp
      )
    }

    // Account Card
    item {
      Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
        shape = RoundedCornerShape(16.dp)
      ) {
        Column(
          modifier = Modifier.padding(20.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
          ) {
            Icon(Icons.Default.AccountCircle, contentDescription = null, tint = AccentBlue, modifier = Modifier.size(40.dp))
            Column {
              Text(text = currentUser?.displayName ?: "Guest Learner", fontWeight = FontWeight.Bold, fontSize = 16.sp)
              Text(text = currentUser?.email ?: "Signed in locally with Firebase", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
            }
          }
        }
      }
    }

    // Language Preference Setting
    item {
      Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
        shape = RoundedCornerShape(16.dp)
      ) {
        Column(
          modifier = Modifier.padding(20.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
          ) {
            Icon(Icons.Default.Language, contentDescription = null, tint = AccentBlue)
            Text(text = "Target Language", fontWeight = FontWeight.Bold, fontSize = 16.sp)
          }
          Text(text = "Currently learning: $targetLang", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            listOf("English", "Afaan Oromoo", "Amharic").forEach { lang ->
              FilterChip(
                selected = targetLang == lang,
                onClick = { viewModel.setTargetLanguage(lang) },
                label = { Text(lang) }
              )
            }
          }
        }
      }
    }

    // Voice & Audio settings
    item {
      Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
        shape = RoundedCornerShape(16.dp)
      ) {
        Column(
          modifier = Modifier.padding(20.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
          ) {
            Icon(Icons.Default.Mic, contentDescription = null, tint = AccentBlue)
            Text(text = "Voice & Speech Engine", fontWeight = FontWeight.Bold, fontSize = 16.sp)
          }
          Text(text = "SON AI Voice: Natural Neural Speech (Multilingual)", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
      }
    }

    // App Info
    item {
      Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
        shape = RoundedCornerShape(16.dp)
      ) {
        Column(
          modifier = Modifier.padding(20.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Text(text = "SON VOICE v1.0", fontWeight = FontWeight.Bold, fontSize = 15.sp)
          Text(text = "Intelligent Multilingual AI Language Learning Platform powered by Google Gemini and Firebase.", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
        }
      }
    }
  }
}
