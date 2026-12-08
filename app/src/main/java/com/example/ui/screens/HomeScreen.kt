package com.example.ui.screens

import androidx.compose.animation.core.*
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
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.ui.navigation.Screen
import com.example.ui.theme.AccentBlue
import com.example.ui.theme.AccentGreen
import com.example.ui.theme.AccentPurple
import com.example.ui.theme.SurfaceNavy
import com.example.viewmodel.AiTutorViewModel

@Composable
fun HomeScreen(navController: NavController, viewModel: AiTutorViewModel) {
  val progress by viewModel.userProgress.collectAsState()
  val targetLang by viewModel.targetLanguage.collectAsState()

  // Celebratory glowing animation for streak count
  val infiniteTransition = rememberInfiniteTransition(label = "streak_glow")
  val scale by infiniteTransition.animateFloat(
    initialValue = 1f,
    targetValue = 1.08f,
    animationSpec = infiniteRepeatable(
      animation = tween(1000, easing = FastOutSlowInEasing),
      repeatMode = RepeatMode.Reverse
    ),
    label = "scale"
  )

  LazyColumn(
    modifier = Modifier
      .fillMaxSize()
      .padding(20.dp),
    verticalArrangement = Arrangement.spacedBy(20.dp)
  ) {
    // Luxurious Header Banner with Glowing Streak
    item {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(28.dp))
          .background(
            Brush.linearGradient(
              colors = listOf(AccentBlue, AccentPurple)
            )
          )
          .padding(28.dp)
      ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Surface(
              shape = RoundedCornerShape(10.dp),
              color = Color.White.copy(alpha = 0.25f)
            ) {
              Text(
                text = "SON VOICE AI",
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp
              )
            }
            // Celebratory Glowing Streak Badge
            Surface(
              shape = CircleShape,
              color = Color.White.copy(alpha = 0.3f),
              modifier = Modifier.scale(scale)
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
              ) {
                Icon(Icons.Default.LocalFireDepartment, contentDescription = null, tint = Color(0xFFFBBF24), modifier = Modifier.size(20.dp))
                Text(text = "${progress.streakDays} Day Streak 🔥", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
              }
            }
          }

          Text(
            text = "Welcome back,\n${progress.userName}!",
            color = Color.White,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 28.sp,
            lineHeight = 34.sp
          )

          Text(
            text = "Daily goal achieved! Your AI Tutor SON is ready to practice $targetLang.",
            color = Color.White.copy(alpha = 0.95f),
            fontSize = 14.sp
          )

          Spacer(modifier = Modifier.height(8.dp))

          Button(
            onClick = { navController.navigate(Screen.Practice.route) },
            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
            shape = RoundedCornerShape(16.dp),
            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 14.dp)
          ) {
            Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = AccentBlue, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(10.dp))
            Text(text = "Start AI Video & Voice Session", color = AccentBlue, fontWeight = FontWeight.Bold, fontSize = 15.sp)
          }
        }
      }
    }

    // Language Selector Section
    item {
      Text(
        text = "Select Target Language",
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
            label = { Text(lang, fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal) },
            modifier = Modifier.weight(1f)
          )
        }
      }
    }

    // Statistics Grid
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
      ) {
        Card(
          modifier = Modifier.weight(1f),
          colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
          shape = RoundedCornerShape(20.dp)
        ) {
          Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Surface(
              shape = CircleShape,
              color = AccentBlue.copy(alpha = 0.2f),
              modifier = Modifier.size(40.dp)
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(Icons.Default.School, contentDescription = null, tint = AccentBlue, modifier = Modifier.size(22.dp))
              }
            }
            Text(text = "${progress.completedLessons.size}", fontWeight = FontWeight.ExtraBold, fontSize = 24.sp)
            Text(text = "Completed Lessons", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
          }
        }

        Card(
          modifier = Modifier.weight(1f),
          colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
          shape = RoundedCornerShape(20.dp)
        ) {
          Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Surface(
              shape = CircleShape,
              color = AccentPurple.copy(alpha = 0.2f),
              modifier = Modifier.size(40.dp)
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(Icons.Default.Mic, contentDescription = null, tint = AccentPurple, modifier = Modifier.size(22.dp))
              }
            }
            Text(text = "${progress.minutesPracticed}m", fontWeight = FontWeight.ExtraBold, fontSize = 24.sp)
            Text(text = "Speaking Practice", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
          }
        }
      }
    }

    // Explore Lessons Card
    item {
      Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
        shape = RoundedCornerShape(20.dp),
        onClick = { navController.navigate(Screen.Lessons.route) }
      ) {
        Row(
          modifier = Modifier.padding(24.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(text = "Explore Learning Modules", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text(text = "Interactive grammar, vocabulary & conversation lessons for $targetLang", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
          }
          Surface(
            shape = CircleShape,
            color = AccentGreen.copy(alpha = 0.2f),
            modifier = Modifier.size(44.dp)
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(Icons.Default.School, contentDescription = null, tint = AccentGreen, modifier = Modifier.size(22.dp))
            }
          }
        }
      }
    }
  }
}
