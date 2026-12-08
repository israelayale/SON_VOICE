package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.AccentBlue
import com.example.ui.theme.AccentPurple
import com.example.ui.theme.SurfaceNavy
import com.example.viewmodel.AiTutorViewModel

@Composable
fun ProgressScreen(viewModel: AiTutorViewModel) {
  val progress by viewModel.userProgress.collectAsState()

  LazyColumn(
    modifier = Modifier
      .fillMaxSize()
      .padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    item {
      Text(
        text = "Student Progress Dashboard",
        style = MaterialTheme.typography.headlineMedium,
        fontWeight = FontWeight.Bold
      )
      Text(
        text = "Track your learning milestones, streaks, and achievements.",
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        fontSize = 14.sp
      )
    }

    // Top Stats Cards
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        Card(
          modifier = Modifier.weight(1f),
          colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
          shape = RoundedCornerShape(16.dp)
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
          ) {
            Icon(Icons.Default.LocalFireDepartment, contentDescription = null, tint = Color(0xFFFBBF24), modifier = Modifier.size(32.dp))
            Text(text = "${progress.streakDays}", fontWeight = FontWeight.Bold, fontSize = 24.sp)
            Text(text = "Streak Days", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
          }
        }
        Card(
          modifier = Modifier.weight(1f),
          colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
          shape = RoundedCornerShape(16.dp)
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
          ) {
            Icon(Icons.Default.Mic, contentDescription = null, tint = AccentBlue, modifier = Modifier.size(32.dp))
            Text(text = "${progress.minutesPracticed}", fontWeight = FontWeight.Bold, fontSize = 24.sp)
            Text(text = "Minutes Spoken", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
          }
        }
        Card(
          modifier = Modifier.weight(1f),
          colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
          shape = RoundedCornerShape(16.dp)
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
          ) {
            Icon(Icons.Default.EmojiEvents, contentDescription = null, tint = AccentPurple, modifier = Modifier.size(32.dp))
            Text(text = "${progress.vocabularyCount}", fontWeight = FontWeight.Bold, fontSize = 24.sp)
            Text(text = "Vocabulary", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
          }
        }
      }
    }

    // Weekly Activity Summary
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
          Text(text = "Weekly Activity", fontWeight = FontWeight.Bold, fontSize = 16.sp)
          Text(text = "Consistent daily practice yields the fastest language fluency improvement.", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
          Spacer(modifier = Modifier.height(8.dp))
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun").forEachIndexed { index, day ->
              Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
              ) {
                Box(
                  modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(if (index < 5) AccentBlue else SurfaceNavy.copy(alpha = 0.5f)),
                  contentAlignment = Alignment.Center
                ) {
                  if (index < 5) {
                    Icon(Icons.Default.School, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                  }
                }
                Text(text = day, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
              }
            }
          }
        }
      }
    }

    // Completed Lessons List
    item {
      Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
        shape = RoundedCornerShape(16.dp)
      ) {
        Column(
          modifier = Modifier.padding(20.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          Text(text = "Completed Modules (${progress.completedLessons.size})", fontWeight = FontWeight.Bold, fontSize = 16.sp)
          if (progress.completedLessons.isEmpty()) {
            Text(text = "No lessons completed yet. Head over to the Lessons tab and start learning!", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
          } else {
            progress.completedLessons.forEach { lessonId ->
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
              ) {
                Text(text = "Lesson ID: $lessonId", fontSize = 14.sp)
                Surface(
                  shape = RoundedCornerShape(6.dp),
                  color = AccentBlue.copy(alpha = 0.2f)
                ) {
                  Text(text = "Completed", modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), color = AccentBlue, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
              }
            }
          }
        }
      }
    }
  }
}
