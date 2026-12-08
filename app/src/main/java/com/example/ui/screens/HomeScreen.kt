package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.ui.navigation.Screen
import com.example.ui.theme.AccentBlue
import com.example.ui.theme.AccentPurple
import com.example.ui.theme.SurfaceNavy
import com.example.viewmodel.AiTutorViewModel

@Composable
fun HomeScreen(navController: NavController, viewModel: AiTutorViewModel) {
  val progress by viewModel.userProgress.collectAsState()
  val targetLang by viewModel.targetLanguage.collectAsState()

  LazyColumn(
    modifier = Modifier
      .fillMaxSize()
      .padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(20.dp)
  ) {
    // Header Banner
    item {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(24.dp))
          .background(
            Brush.horizontalGradient(
              colors = listOf(AccentBlue, AccentPurple)
            )
          )
          .padding(24.dp)
      ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = "SON VOICE",
              color = Color.White,
              fontWeight = FontWeight.Bold,
              fontSize = 22.sp
            )
            Surface(
              shape = CircleShape,
              color = Color.White.copy(alpha = 0.2f)
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
              ) {
                Icon(Icons.Default.LocalFireDepartment, contentDescription = null, tint = Color(0xFFFBBF24), modifier = Modifier.size(16.dp))
                Text(text = "${progress.streakDays} Days", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
              }
            }
          }
          Spacer(modifier = Modifier.height(8.dp))
          Text(
            text = "Hello, ${progress.userName}!",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 26.sp
          )
          Text(
            text = "Your AI Tutor SON is ready to practice $targetLang with you today.",
            color = Color.White.copy(alpha = 0.9f),
            fontSize = 14.sp
          )
          Spacer(modifier = Modifier.height(12.dp))
          Button(
            onClick = { navController.navigate(Screen.Practice.route) },
            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
            shape = RoundedCornerShape(12.dp)
          ) {
            Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = AccentBlue)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Start AI Live Session", color = AccentBlue, fontWeight = FontWeight.Bold)
          }
        }
      }
    }

    // Language Selector Quick Row
    item {
      Text(
        text = "Select Practice Language",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold
      )
      Spacer(modifier = Modifier.height(10.dp))
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        listOf("English", "Afaan Oromoo", "Amharic").forEach { lang ->
          val selected = targetLang == lang
          FilterChip(
            selected = selected,
            onClick = { viewModel.setTargetLanguage(lang) },
            label = { Text(lang) },
            modifier = Modifier.weight(1f)
          )
        }
      }
    }

    // Daily Stats
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
      ) {
        Card(
          modifier = Modifier.weight(1f),
          colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
          shape = RoundedCornerShape(16.dp)
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
          ) {
            Icon(Icons.Default.School, contentDescription = null, tint = AccentBlue)
            Text(text = "${progress.completedLessons.size} Lessons", fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Text(text = "Completed", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
          }
        }
        Card(
          modifier = Modifier.weight(1f),
          colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
          shape = RoundedCornerShape(16.dp)
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
          ) {
            Icon(Icons.Default.Mic, contentDescription = null, tint = AccentPurple)
            Text(text = "${progress.minutesPracticed} mins", fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Text(text = "Speaking Time", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
          }
        }
      }
    }

    // Quick Jump to Practice & Lessons
    item {
      Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
        shape = RoundedCornerShape(16.dp),
        onClick = { navController.navigate(Screen.Lessons.route) }
      ) {
        Row(
          modifier = Modifier.padding(20.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(text = "Explore Learning Modules", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text(text = "Grammar, Vocabulary & Conversation for $targetLang", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
          }
          Icon(Icons.Default.School, contentDescription = null, tint = AccentBlue)
        }
      }
    }
  }
}
