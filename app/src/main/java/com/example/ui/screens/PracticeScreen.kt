package com.example.ui.screens

import android.Manifest
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.MessageSender
import com.example.ui.theme.AccentBlue
import com.example.ui.theme.AccentGreen
import com.example.ui.theme.AccentPurple
import com.example.ui.theme.SurfaceNavy
import com.example.viewmodel.AiTutorViewModel
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState

val SurfaceNavyLight = Color(0xFF334155)

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun PracticeScreen(viewModel: AiTutorViewModel) {
  val messages by viewModel.messages.collectAsState()
  val feedback by viewModel.feedback.collectAsState()
  val targetLang by viewModel.targetLanguage.collectAsState()

  val micPermissionState = rememberPermissionState(Manifest.permission.RECORD_AUDIO)
  var inputMessage by remember { mutableStateOf("") }
  var isMicMuted by remember { mutableStateOf(false) }
  var isCamOn by remember { mutableStateOf(true) }
  var isPaused by remember { mutableStateOf(false) }

  val listState = rememberLazyListState()

  LaunchedEffect(messages.size) {
    if (messages.isNotEmpty()) {
      listState.animateScrollToItem(messages.size - 1)
    }
  }

  LaunchedEffect(Unit) {
    if (!micPermissionState.status.isGranted) {
      micPermissionState.launchPermissionRequest()
    }
  }

  Row(
    modifier = Modifier
      .fillMaxSize()
      .background(Color(0xFF070F24))
      .padding(16.dp),
    horizontalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    // Left / Center Main Workspace (Video Panels + Controls + Input)
    Column(
      modifier = Modifier
        .weight(1f)
        .fillMaxHeight(),
      verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
      // Top Subtitle Banner
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = "Learn with SON. Speak with Confidence!",
          color = Color.White,
          fontWeight = FontWeight.SemiBold,
          fontSize = 16.sp
        )
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = SurfaceNavy
          ) {
            Row(modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
              Text(text = "$targetLang", color = Color.White, fontSize = 13.sp)
              Icon(Icons.Default.ArrowDropDown, contentDescription = null, tint = Color.White)
            }
          }
          Surface(
            shape = CircleShape,
            color = SurfaceNavy
          ) {
            Row(modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
              Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(AccentGreen))
              Text(text = "Student", color = Color.White, fontSize = 13.sp)
              Icon(Icons.Default.ArrowDropDown, contentDescription = null, tint = Color.White)
            }
          }
        }
      }

      // Two Large Video Panels Side-by-Side
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .weight(1.2f),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
      ) {
        // 1. SON AI Tutor Video Panel
        Card(
          modifier = Modifier
            .weight(1f)
            .fillMaxHeight(),
          colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
          shape = RoundedCornerShape(24.dp)
        ) {
          Box(
            modifier = Modifier
              .fillMaxSize()
              .background(
                Brush.verticalGradient(
                  colors = listOf(AccentBlue.copy(alpha = 0.4f), Color(0xFF0F172A))
                )
              )
              .padding(16.dp)
          ) {
            // Top badges
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Surface(
                shape = RoundedCornerShape(12.dp),
                color = AccentBlue
              ) {
                Text(
                  text = "SON AI Tutor",
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                  color = Color.White,
                  fontWeight = FontWeight.Bold,
                  fontSize = 12.sp
                )
              }
              Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color.Black.copy(alpha = 0.4f)
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                  Box(modifier = Modifier.size(6.dp).clip(CircleShape).background(AccentGreen))
                  Text(text = "Online", color = Color.White, fontSize = 11.sp)
                }
              }
            }

            // Center Avatar / Video Simulator
            Box(
              modifier = Modifier.fillMaxSize(),
              contentAlignment = Alignment.Center
            ) {
              Box(
                modifier = Modifier
                  .size(90.dp)
                  .clip(CircleShape)
                  .background(AccentBlue.copy(alpha = 0.8f)),
                contentAlignment = Alignment.Center
              ) {
                Icon(Icons.Default.SmartToy, contentDescription = null, tint = Color.White, modifier = Modifier.size(50.dp))
              }
            }

            // Bottom Speech Caption Subtitle
            Surface(
              modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth(),
              shape = RoundedCornerShape(16.dp),
              color = Color.Black.copy(alpha = 0.6f)
            ) {
              Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
              ) {
                Icon(Icons.Default.VolumeUp, contentDescription = null, tint = AccentBlue, modifier = Modifier.size(20.dp))
                Text(
                  text = messages.lastOrNull { it.sender == MessageSender.SON }?.text ?: "Hello! How can I help you today?",
                  color = Color.White,
                  fontSize = 13.sp,
                  maxLines = 1
                )
              }
            }
          }
        }

        // 2. Student Video Panel
        Card(
          modifier = Modifier
            .weight(1f)
            .fillMaxHeight(),
          colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
          shape = RoundedCornerShape(24.dp)
        ) {
          Box(
            modifier = Modifier
              .fillMaxSize()
              .background(
                Brush.verticalGradient(
                  colors = listOf(AccentPurple.copy(alpha = 0.4f), Color(0xFF0F172A))
                )
              )
              .padding(16.dp)
          ) {
            // Top badges
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color.Black.copy(alpha = 0.4f)
              ) {
                Text(
                  text = "You",
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                  color = Color.White,
                  fontWeight = FontWeight.Bold,
                  fontSize = 12.sp
                )
              }
              Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color.Black.copy(alpha = 0.4f)
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                  Box(modifier = Modifier.size(6.dp).clip(CircleShape).background(if (isCamOn) AccentGreen else Color.Red))
                  Text(text = if (isCamOn) "Camera On" else "Camera Off", color = Color.White, fontSize = 11.sp)
                }
              }
            }

            // Center Student Avatar
            Box(
              modifier = Modifier.fillMaxSize(),
              contentAlignment = Alignment.Center
            ) {
              Box(
                modifier = Modifier
                  .size(90.dp)
                  .clip(CircleShape)
                  .background(AccentPurple.copy(alpha = 0.8f)),
                contentAlignment = Alignment.Center
              ) {
                Icon(Icons.Default.Person, contentDescription = null, tint = Color.White, modifier = Modifier.size(50.dp))
              }
            }

            // Bottom Overlay Controls on Video
            Row(
              modifier = Modifier.align(Alignment.BottomCenter),
              horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
              IconButton(
                onClick = { isMicMuted = !isMicMuted },
                colors = IconButtonDefaults.iconButtonColors(containerColor = Color.Black.copy(alpha = 0.5f))
              ) {
                Icon(if (isMicMuted) Icons.Default.MicOff else Icons.Default.Mic, contentDescription = null, tint = Color.White)
              }
              IconButton(
                onClick = { isCamOn = !isCamOn },
                colors = IconButtonDefaults.iconButtonColors(containerColor = Color.Black.copy(alpha = 0.5f))
              ) {
                Icon(if (isCamOn) Icons.Default.Videocam else Icons.Default.VideocamOff, contentDescription = null, tint = Color.White)
              }
            }
          }
        }
      }

      // Bottom Control Bar
      Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
        shape = RoundedCornerShape(20.dp)
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(Icons.Default.AccessTime, contentDescription = null, tint = AccentBlue)
            Column {
              Text(text = "00:02:15", fontWeight = FontWeight.Bold, fontSize = 16.sp)
              Text(text = "Session Time", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 11.sp)
            }
          }

          Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(
              onClick = { isMicMuted = !isMicMuted },
              colors = ButtonDefaults.buttonColors(containerColor = AccentGreen),
              shape = RoundedCornerShape(14.dp)
            ) {
              Icon(if (isMicMuted) Icons.Default.MicOff else Icons.Default.Mic, contentDescription = null, tint = Color.White)
              Spacer(modifier = Modifier.width(6.dp))
              Text(text = if (isMicMuted) "Mic Off" else "Mic On", color = Color.White)
            }

            Button(
              onClick = { isCamOn = !isCamOn },
              colors = ButtonDefaults.buttonColors(containerColor = AccentGreen),
              shape = RoundedCornerShape(14.dp)
            ) {
              Icon(Icons.Default.Videocam, contentDescription = null, tint = Color.White)
              Spacer(modifier = Modifier.width(6.dp))
              Text(text = "Camera On", color = Color.White)
            }

            Button(
              onClick = { isPaused = !isPaused },
              colors = ButtonDefaults.buttonColors(containerColor = SurfaceNavyLight),
              shape = RoundedCornerShape(14.dp)
            ) {
              Icon(Icons.Default.Pause, contentDescription = null, tint = Color.White)
              Spacer(modifier = Modifier.width(6.dp))
              Text(text = if (isPaused) "Resume" else "Pause", color = Color.White)
            }

            Button(
              onClick = { /* End session */ },
              colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEF4444)),
              shape = RoundedCornerShape(14.dp)
            ) {
              Icon(Icons.Default.CallEnd, contentDescription = null, tint = Color.White)
              Spacer(modifier = Modifier.width(6.dp))
              Text(text = "End Session", color = Color.White)
            }
          }
        }
      }

      // Bottom Speak & Type Bar
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Button(
          onClick = { /* Voice input trigger */ },
          modifier = Modifier.height(52.dp),
          colors = ButtonDefaults.buttonColors(containerColor = AccentPurple),
          shape = RoundedCornerShape(26.dp)
        ) {
          Icon(Icons.Default.Mic, contentDescription = null, tint = Color.White)
          Spacer(modifier = Modifier.width(8.dp))
          Text(text = "Speak (Voice Input)", color = Color.White, fontWeight = FontWeight.Bold)
        }

        OutlinedTextField(
          value = inputMessage,
          onValueChange = { inputMessage = it },
          placeholder = { Text("Type your message here...") },
          modifier = Modifier.weight(1f),
          shape = RoundedCornerShape(26.dp),
          singleLine = true,
          colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = SurfaceNavy,
            unfocusedContainerColor = SurfaceNavy,
            focusedBorderColor = AccentBlue,
            unfocusedBorderColor = Color.Transparent
          )
        )

        IconButton(
          onClick = {
            if (inputMessage.isNotBlank()) {
              viewModel.sendMessage(inputMessage)
              inputMessage = ""
            }
          },
          modifier = Modifier
            .size(52.dp)
            .clip(CircleShape)
            .background(AccentBlue)
        ) {
          Icon(Icons.Default.Send, contentDescription = "Send", tint = Color.White)
        }
      }
    }

    // Right Sidebar (AI Feedback, Session Goals, Live Transcript, Vocabulary Suggestions)
    Column(
      modifier = Modifier
        .width(320.dp)
        .fillMaxHeight(),
      verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
      // 1. AI Feedback
      Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
        shape = RoundedCornerShape(20.dp)
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(Icons.Default.Lightbulb, contentDescription = null, tint = Color(0xFFFBBF24))
            Text(text = "AI Feedback", fontWeight = FontWeight.Bold, fontSize = 15.sp)
          }
          Text(text = "✓ Good pronunciation!", fontSize = 13.sp, color = Color.White)
          Text(text = "✓ Use more vocabulary!", fontSize = 13.sp, color = Color.White)
          Text(text = "✓ Try longer sentences.", fontSize = 13.sp, color = Color.White)
        }
      }

      // 2. Session Goals
      Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
        shape = RoundedCornerShape(20.dp)
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
              Icon(Icons.Default.TrackChanges, contentDescription = null, tint = AccentBlue)
              Text(text = "Session Goals", fontWeight = FontWeight.Bold, fontSize = 15.sp)
            }
            Text(text = "3 / 4", color = AccentBlue, fontWeight = FontWeight.Bold, fontSize = 13.sp)
          }
          LinearProgressIndicator(
            progress = { 0.75f },
            modifier = Modifier
              .fillMaxWidth()
              .height(6.dp)
              .clip(RoundedCornerShape(3.dp)),
            color = AccentBlue,
            trackColor = SurfaceNavy.copy(alpha = 0.5f)
          )
          Text(text = "✓ Practice speaking", fontSize = 12.sp, color = Color.White)
          Text(text = "✓ Improve grammar", fontSize = 12.sp, color = Color.White)
          Text(text = "○ Learn new words", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
          Text(text = "○ Build confidence", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
      }

      // 3. Live Transcript
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .weight(1f),
        colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
        shape = RoundedCornerShape(20.dp)
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(Icons.Default.Chat, contentDescription = null, tint = AccentPurple)
            Text(text = "Live Transcript", fontWeight = FontWeight.Bold, fontSize = 15.sp)
          }
          LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(6.dp)
          ) {
            items(messages) { msg ->
              val isUser = msg.sender == MessageSender.USER
              Text(
                text = "${if (isUser) "You" else "SON"}: ${msg.text}",
                fontSize = 12.sp,
                color = if (isUser) AccentBlue else Color.White
              )
            }
          }
        }
      }

      // 4. Vocabulary Suggestions
      Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
        shape = RoundedCornerShape(20.dp)
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(Icons.Default.MenuBook, contentDescription = null, tint = AccentGreen)
            Text(text = "Vocabulary Suggestions", fontWeight = FontWeight.Bold, fontSize = 14.sp)
          }
          Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            listOf("conversation", "practice", "improve").forEach { word ->
              Surface(
                shape = RoundedCornerShape(12.dp),
                color = AccentBlue.copy(alpha = 0.2f)
              ) {
                Text(
                  text = word,
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                  color = AccentBlue,
                  fontSize = 11.sp,
                  fontWeight = FontWeight.SemiBold
                )
              }
            }
          }
        }
      }
    }
  }
}
