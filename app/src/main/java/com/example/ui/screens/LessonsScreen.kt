package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Lesson
import com.example.data.LessonRepository
import com.example.ui.theme.AccentBlue
import com.example.ui.theme.AccentGreen
import com.example.ui.theme.SurfaceNavy
import com.example.viewmodel.AiTutorViewModel

@Composable
fun LessonsScreen(viewModel: AiTutorViewModel) {
  val progress by viewModel.userProgress.collectAsState()
  val targetLang by viewModel.targetLanguage.collectAsState()

  var selectedCategory by remember { mutableStateOf(targetLang) }
  val languages = listOf("English", "Afaan Oromoo", "Amharic")

  val lessons = LessonRepository.getLessons().filter { it.language.equals(selectedCategory, ignoreCase = true) }
  var selectedLesson by remember { mutableStateOf<Lesson?>(null) }

  if (selectedLesson != null) {
    LessonDetailDialog(
      lesson = selectedLesson!!,
      isCompleted = progress.completedLessons.contains(selectedLesson!!.id),
      onComplete = {
        viewModel.completeLesson(selectedLesson!!.id)
        selectedLesson = null
      },
      onDismiss = { selectedLesson = null }
    )
  }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .padding(20.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    Text(
      text = "Lesson Library",
      style = MaterialTheme.typography.headlineMedium,
      fontWeight = FontWeight.Bold
    )
    Text(
      text = "Select a language category and explore structured learning modules.",
      color = MaterialTheme.colorScheme.onSurfaceVariant,
      fontSize = 14.sp
    )

    // Language Category Tabs
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
      languages.forEach { lang ->
        val selected = selectedCategory == lang
        FilterChip(
          selected = selected,
          onClick = {
            selectedCategory = lang
            viewModel.setTargetLanguage(lang)
          },
          label = { Text(lang, fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal) },
          modifier = Modifier.weight(1f)
        )
      }
    }

    Spacer(modifier = Modifier.height(4.dp))

    // Lessons List
    LazyColumn(
      modifier = Modifier.fillMaxSize(),
      verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
      items(lessons) { lesson ->
        val completed = progress.completedLessons.contains(lesson.id)
        Card(
          modifier = Modifier.fillMaxWidth(),
          colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
          shape = RoundedCornerShape(20.dp),
          onClick = { selectedLesson = lesson }
        ) {
          Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
              Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Surface(
                  shape = RoundedCornerShape(8.dp),
                  color = AccentBlue.copy(alpha = 0.2f)
                ) {
                  Text(text = lesson.level, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp), color = AccentBlue, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
                Surface(
                  shape = RoundedCornerShape(8.dp),
                  color = Color.White.copy(alpha = 0.1f)
                ) {
                  Text(text = lesson.category, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp), fontSize = 11.sp)
                }
              }
              Text(text = lesson.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
              Text(text = lesson.description, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp, maxLines = 2)
            }
            Spacer(modifier = Modifier.width(12.dp))
            if (completed) {
              Icon(Icons.Default.CheckCircle, contentDescription = "Completed", tint = AccentGreen, modifier = Modifier.size(32.dp))
            } else {
              Surface(
                shape = CircleShape,
                color = AccentBlue.copy(alpha = 0.2f),
                modifier = Modifier.size(40.dp)
              ) {
                Box(contentAlignment = Alignment.Center) {
                  Icon(Icons.Default.School, contentDescription = "Start Lesson", tint = AccentBlue, modifier = Modifier.size(20.dp))
                }
              }
            }
          }
        }
      }
    }
  }
}

@Composable
fun LessonDetailDialog(
  lesson: Lesson,
  isCompleted: Boolean,
  onComplete: () -> Unit,
  onDismiss: () -> Unit
) {
  AlertDialog(
    onDismissRequest = onDismiss,
    title = { Text(lesson.title, fontWeight = FontWeight.Bold) },
    text = {
      Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
      ) {
        Text(text = lesson.description, fontSize = 14.sp)
        Divider(color = MaterialTheme.colorScheme.outlineVariant)
        Text(text = "Explanation", fontWeight = FontWeight.Bold, color = AccentBlue, fontSize = 13.sp)
        Text(text = lesson.content, fontSize = 13.sp)
        Text(text = "Example", fontWeight = FontWeight.Bold, color = AccentBlue, fontSize = 13.sp)
        Text(text = lesson.example, fontSize = 13.sp, fontStyle = androidx.compose.ui.text.font.FontStyle.Italic)
        Text(text = "Practice Prompt for SON", fontWeight = FontWeight.Bold, color = AccentBlue, fontSize = 13.sp)
        Text(text = lesson.practicePrompt, fontSize = 13.sp)
      }
    },
    confirmButton = {
      Button(onClick = onComplete) {
        Text(if (isCompleted) "Completed" else "Mark as Completed")
      }
    },
    dismissButton = {
      TextButton(onClick = onDismiss) {
        Text("Close")
      }
    }
  )
}
