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
import com.example.ui.theme.AccentGreen
import com.example.ui.theme.AccentPurple
import com.example.ui.theme.SurfaceNavy
import com.example.viewmodel.AiTutorViewModel

@Composable
fun ProgressScreen(viewModel: AiTutorViewModel) {
  val progress by viewModel.userProgress.collectAsState()

  LazyColumn(
    modifier = Modifier
      .fillMaxSize()
      .padding(20.dp),
    verticalArrangement = Arrangement.spacedBy(20.dp)
  ) {
    item {
      Text(
        text = "Learning Progress",
        style = MaterialTheme.typography.headlineMedium,
        fontWeight = FontWeight.Bold
      )
      Text(
        text = "Visualizing your streak, completed lessons, and vocabulary milestones.",
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        fontSize = 14.sp
      )
    }

    // Circular Progress Gauges Row
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
      ) {
        // Streak Gauge
        Card(
          modifier = Modifier.weight(1f),
          colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
          shape = RoundedCornerShape(20.dp)
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
          ) {
            Box(
              contentAlignment = Alignment.Center,
              modifier = Modifier.size(72.dp)
            ) {
              CircularProgressIndicator(
                progress = { (progress.streakDays / 10f).coerceIn(0f, 1f) },
                modifier = Modifier.fillMaxSize(),
                color = Color(0xFFFBBF24),
                trackColor = SurfaceNavy.copy(alpha = 0.5f),
                strokeWidth = 8.dp,
              )
              Icon(Icons.Default.LocalFireDepartment, contentDescription = null, tint = Color(0xFFFBBF24), modifier = Modifier.size(28.dp))
            }
            Text(text = "${progress.streakDays} Days", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(text = "Daily Streak", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 11.sp)
          }
        }

        // Lessons Gauge
        Card(
          modifier = Modifier.weight(1f),
          colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
          shape = RoundedCornerShape(20.dp)
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
          ) {
            Box(
              contentAlignment = Alignment.Center,
              modifier = Modifier.size(72.dp)
            ) {
              CircularProgressIndicator(
                progress = { (progress.completedLessons.size / 10f).coerceIn(0f, 1f) },
                modifier = Modifier.fillMaxSize(),
                color = AccentBlue,
                trackColor = SurfaceNavy.copy(alpha = 0.5f),
                strokeWidth = 8.dp,
              )
              Icon(Icons.Default.School, contentDescription = null, tint = AccentBlue, modifier = Modifier.size(28.dp))
            }
            Text(text = "${progress.completedLessons.size} / 10", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(text = "Lessons Done", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 11.sp)
          }
        }

        // Vocabulary Gauge
        Card(
          modifier = Modifier.weight(1f),
          colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
          shape = RoundedCornerShape(20.dp)
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
          ) {
            Box(
              contentAlignment = Alignment.Center,
              modifier = Modifier.size(72.dp)
            ) {
              CircularProgressIndicator(
                progress = { (progress.vocabularyCount / 50f).coerceIn(0f, 1f) },
                modifier = Modifier.fillMaxSize(),
                color = AccentPurple,
                trackColor = SurfaceNavy.copy(alpha = 0.5f),
                strokeWidth = 8.dp,
              )
              Icon(Icons.Default.EmojiEvents, contentDescription = null, tint = AccentPurple, modifier = Modifier.size(28.dp))
            }
            Text(text = "${progress.vocabularyCount}", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(text = "Vocabulary", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 11.sp)
          }
        }
      }
    }

    // Weekly Activity Summary
    item {
      Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
        shape = RoundedCornerShape(20.dp)
      ) {
        Column(
          modifier = Modifier.padding(24.dp),
          verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
          Text(text = "Weekly Activity Consistency", fontWeight = FontWeight.Bold, fontSize = 18.sp)
          Text(text = "Consistent daily speaking practice accelerates language fluency.", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
          Spacer(modifier = Modifier.height(4.dp))
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun").forEachIndexed { index, day ->
              Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
              ) {
                Box(
                  modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(if (index < 5) AccentGreen else SurfaceNavy.copy(alpha = 0.6f)),
                  contentAlignment = Alignment.Center
                ) {
                  if (index < 5) {
                    Icon(Icons.Default.School, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                  }
                }
                Text(text = day, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, fontWeight = FontWeight.SemiBold)
              }
            }
          }
        }
      }
    }

    // Completed Modules List
    item {
      Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
        shape = RoundedCornerShape(20.dp)
      ) {
        Column(
          modifier = Modifier.padding(24.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          Text(text = "Completed Modules (${progress.completedLessons.size})", fontWeight = FontWeight.Bold, fontSize = 18.sp)
          if (progress.completedLessons.isEmpty()) {
            Text(text = "No lessons completed yet. Explore the Lessons tab and complete your first module!", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
          } else {
            progress.completedLessons.forEach { lessonId ->
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
              ) {
                Text(text = "Lesson ID: $lessonId", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                Surface(
                  shape = RoundedCornerShape(8.dp),
                  color = AccentGreen.copy(alpha = 0.2f)
                ) {
                  Text(text = "Completed", modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp), color = AccentGreen, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
              }
            }
          }
        }
      }
    }
  }
}
