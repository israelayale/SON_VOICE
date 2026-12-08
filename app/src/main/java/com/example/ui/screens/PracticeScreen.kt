package com.example.ui.screens

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.*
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
  var isSpeakerOn by remember { mutableStateOf(true) }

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

  Column(
    modifier = Modifier
      .fillMaxSize()
      .padding(12.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    // Top Video Call Grid (SON AI Tutor & Student)
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .height(180.dp),
      horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      // 1. SON AI Tutor Panel
      Card(
        modifier = Modifier
          .weight(1f)
          .fillMaxHeight(),
        colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
        shape = RoundedCornerShape(20.dp)
      ) {
        Box(
          modifier = Modifier
            .fillMaxSize()
            .background(
              Brush.verticalGradient(
                colors = listOf(AccentBlue.copy(alpha = 0.3f), SurfaceNavy)
              )
            )
            .padding(12.dp),
          contentAlignment = Alignment.Center
        ) {
          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
          ) {
            Box(
              modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(AccentBlue),
              contentAlignment = Alignment.Center
            ) {
              Icon(Icons.Default.SmartToy, contentDescription = null, tint = Color.White, modifier = Modifier.size(36.dp))
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "SON (AI Tutor)", fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
              Box(
                modifier = Modifier
                  .size(8.dp)
                  .clip(CircleShape)
                  .background(AccentGreen)
              )
              Text(text = "Speaking ($targetLang)", color = AccentGreen, fontSize = 11.sp)
            }
          }
        }
      }

      // 2. Student Panel
      Card(
        modifier = Modifier
          .weight(1f)
          .fillMaxHeight(),
        colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
        shape = RoundedCornerShape(20.dp)
      ) {
        Box(
          modifier = Modifier
            .fillMaxSize()
            .background(
              Brush.verticalGradient(
                colors = listOf(AccentPurple.copy(alpha = 0.3f), SurfaceNavy)
              )
            )
            .padding(12.dp),
          contentAlignment = Alignment.Center
        ) {
          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
          ) {
            Box(
              modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(AccentPurple),
              contentAlignment = Alignment.Center
            ) {
              Icon(Icons.Default.Person, contentDescription = null, tint = Color.White, modifier = Modifier.size(36.dp))
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "You (Student)", fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Text(
              text = if (isMicMuted) "Mic Muted" else "Mic Active",
              color = if (isMicMuted) MaterialTheme.colorScheme.error else AccentGreen,
              fontSize = 11.sp
            )
          }
        }
      }
    }

    // AI Feedback Compact Card
    Card(
      modifier = Modifier.fillMaxWidth(),
      colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
      shape = RoundedCornerShape(12.dp)
    ) {
      Row(
        modifier = Modifier.padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Text(text = "AI Feedback & Tips", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = AccentBlue)
          Text(text = feedback.encouragement, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Surface(
          shape = CircleShape,
          color = AccentGreen.copy(alpha = 0.2f)
        ) {
          Text(
            text = "${feedback.grammarScore}%",
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            color = AccentGreen,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp
          )
        }
      }
    }

    // Live Conversation Transcript
    Card(
      modifier = Modifier
        .weight(1f)
        .fillMaxWidth(),
      colors = CardDefaults.cardColors(containerColor = SurfaceNavy),
      shape = RoundedCornerShape(20.dp)
    ) {
      LazyColumn(
        state = listState,
        modifier = Modifier
          .fillMaxSize()
          .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        items(messages) { msg ->
          val isUser = msg.sender == MessageSender.USER
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
          ) {
            Surface(
              shape = RoundedCornerShape(16.dp),
              color = if (isUser) AccentBlue else SurfaceNavy.copy(alpha = 0.8f),
              modifier = Modifier.widthIn(max = 280.dp)
            ) {
              Column(modifier = Modifier.padding(12.dp)) {
                Text(
                  text = if (isUser) "You" else "SON",
                  fontWeight = FontWeight.Bold,
                  fontSize = 11.sp,
                  color = if (isUser) Color.White.copy(alpha = 0.8f) else AccentBlue
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                  text = msg.text,
                  color = Color.White,
                  fontSize = 14.sp
                )
              }
            }
          }
        }
      }
    }

    // Bottom Controls & Input Bar
    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
      // Call Control Buttons
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
      ) {
        IconButton(
          onClick = { isMicMuted = !isMicMuted },
          colors = IconButtonDefaults.iconButtonColors(
            containerColor = if (isMicMuted) MaterialTheme.colorScheme.errorContainer else SurfaceNavy
          )
        ) {
          Icon(
            if (isMicMuted) Icons.Default.MicOff else Icons.Default.Mic,
            contentDescription = "Toggle Mic"
          )
        }
        IconButton(
          onClick = { isCamOn = !isCamOn },
          colors = IconButtonDefaults.iconButtonColors(containerColor = SurfaceNavy)
        ) {
          Icon(
            if (isCamOn) Icons.Default.Videocam else Icons.Default.VideocamOff,
            contentDescription = "Toggle Camera"
          )
        }
        IconButton(
          onClick = { isSpeakerOn = !isSpeakerOn },
          colors = IconButtonDefaults.iconButtonColors(containerColor = SurfaceNavy)
        ) {
          Icon(
            if (isSpeakerOn) Icons.Default.VolumeUp else Icons.Default.VolumeMute,
            contentDescription = "Toggle Speaker"
          )
        }
        IconButton(
          onClick = { /* End session action */ },
          colors = IconButtonDefaults.iconButtonColors(containerColor = MaterialTheme.colorScheme.error)
        ) {
          Icon(Icons.Default.CallEnd, contentDescription = "End Session", tint = Color.White)
        }
      }

      // Text Input Bar
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        OutlinedTextField(
          value = inputMessage,
          onValueChange = { inputMessage = it },
          placeholder = { Text("Type to SON in $targetLang...") },
          modifier = Modifier.weight(1f),
          shape = RoundedCornerShape(24.dp),
          singleLine = true
        )
        IconButton(
          onClick = {
            if (inputMessage.isNotBlank()) {
              viewModel.sendMessage(inputMessage)
              inputMessage = ""
            }
          },
          colors = IconButtonDefaults.iconButtonColors(containerColor = AccentBlue)
        ) {
          Icon(Icons.Default.Send, contentDescription = "Send", tint = Color.White)
        }
      }
    }
  }
}
