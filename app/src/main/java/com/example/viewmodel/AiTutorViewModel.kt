package com.example.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AiFeedback
import com.example.data.ChatMessage
import com.example.data.MessageSender
import com.example.data.UserProgress
import com.example.data.AuthRepository
import com.example.data.FirestoreRepository
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout

private const val TAG = "AiTutorViewModel"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
  "unavailable", "overloaded", "high demand", "resource exhausted", "resource_exhausted", "quota", "rate limit", "too many requests", "deadline exceeded"
)

sealed interface AiUiState {
  data object Idle : AiUiState
  data object Loading : AiUiState
  data class Streaming(val partialText: String) : AiUiState
  data class Success(val text: String) : AiUiState
  data class Error(val message: String) : AiUiState
}

class AiTutorViewModel(application: Application) : AndroidViewModel(application) {

  private val _uiState = MutableStateFlow<AiUiState>(AiUiState.Idle)
  val uiState: StateFlow<AiUiState> = _uiState.asStateFlow()

  private val _messages = MutableStateFlow<List<ChatMessage>>(
    listOf(
      ChatMessage(
        sender = MessageSender.SON,
        text = "Hello! I am SON, your intelligent AI language tutor. We can practice speaking, grammar, and vocabulary in English, Afaan Oromoo, or Amharic. How can I help you today?"
      )
    )
  )
  val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

  private val _feedback = MutableStateFlow(AiFeedback())
  val feedback: StateFlow<AiFeedback> = _feedback.asStateFlow()

  private val _userProgress = MutableStateFlow(UserProgress())
  val userProgress: StateFlow<UserProgress> = _userProgress.asStateFlow()

  private val _targetLanguage = MutableStateFlow("English")
  val targetLanguage: StateFlow<String> = _targetLanguage.asStateFlow()

  fun setTargetLanguage(lang: String) {
    _targetLanguage.value = lang
    val greeting = when(lang) {
      "Afaan Oromoo" -> "Nagaa! Ani SON dha, barsiisaa kee ti. Har'a Afaan Oromoo akkamitti walitti haasa'uu qabna?"
      "Amharic" -> "ሰላም! እኔ ሶን ነኝ፣ የቋንቋ አስተማሪዎ። ዛሬ በምን ርዕሰ ጉዳይ መለማመድ ይፈልጋሉ?"
      else -> "Hello! I am SON, your AI language tutor. Let's practice speaking and improving your skills today!"
    }
    _messages.value = _messages.value + ChatMessage(sender = MessageSender.SON, text = greeting)
  }

  private fun createModel(modelName: String, level: ThinkingLevel): GenerativeModel =
    Firebase.ai.generativeModel(
      modelName = modelName,
      generationConfig = generationConfig {
        thinkingConfig = thinkingConfig {
          thinkingLevel = level
        }
      }
    )

  private val primaryModel by lazy {
    createModel("gemini-4-hydrogen", ThinkingLevel.LOW)
  }

  private val fallbackModel by lazy {
    createModel("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL)
  }

  private fun isTransientAiFailure(e: Exception): Boolean {
    if (e is RequestTimeoutException || e is QuotaExceededException) return true
    if (e is ServerException) {
      val msg = e.message.orEmpty().lowercase()
      if ("app check" in msg || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(msg)) return false
      return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(msg) || TRANSIENT_SERVER_ERROR_PHRASES.any { it in msg }
    }
    return false
  }

  private suspend fun <T> runWithFallback(block: suspend (GenerativeModel) -> T): T =
    runWithFallback(primaryModel, fallbackModel, block)

  private suspend fun <T> runWithFallback(
    primary: GenerativeModel,
    fallback: GenerativeModel,
    block: suspend (GenerativeModel) -> T
  ): T {
    try {
      return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
    } catch (e: TimeoutCancellationException) {
      currentCoroutineContext().ensureActive()
      Log.w(TAG, "Primary model timed out; failing over", e)
    } catch (e: CancellationException) {
      throw e
    } catch (e: Exception) {
      if (!isTransientAiFailure(e)) throw e
      Log.w(TAG, "Primary model transient error; failing over", e)
    }
    return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
  }

  fun sendMessage(prompt: String) {
    if (prompt.isBlank()) return
    val userMsg = ChatMessage(sender = MessageSender.USER, text = prompt)
    _messages.value = _messages.value + userMsg

    viewModelScope.launch {
      _uiState.value = AiUiState.Loading
      try {
        val systemInstruction = "You are SON, a friendly, intelligent, professional, patient, and encouraging AI language tutor. The student is practicing ${_targetLanguage.value}. Respond in ${_targetLanguage.value} (or English if requested) with helpful grammar feedback, pronunciation tips, and conversational engagement."
        
        val fullPrompt = "$systemInstruction\n\nStudent says: $prompt"

        val fullReply = runWithFallback { model ->
          val accumulated = StringBuilder()
          model.generateContentStream(fullPrompt).collect { chunk ->
            val delta = chunk.text
            if (!delta.isNullOrEmpty()) {
              accumulated.append(delta)
              _uiState.value = AiUiState.Streaming(accumulated.toString())
            }
          }
          accumulated.toString()
        }

        if (fullReply.isNotBlank()) {
          _messages.value = _messages.value + ChatMessage(sender = MessageSender.SON, text = fullReply)
          _uiState.value = AiUiState.Success(fullReply)
          updateFeedback(prompt, fullReply)
        } else {
          _uiState.value = AiUiState.Error("SON returned an empty response.")
        }
      } catch (e: TimeoutCancellationException) {
        Log.e(TAG, "Chat streaming timed out", e)
        _uiState.value = AiUiState.Error("Request timed out. Please try again.")
      } catch (e: CancellationException) {
        throw e
      } catch (e: Exception) {
        Log.e(TAG, "AI chat failed", e)
        _uiState.value = AiUiState.Error(e.localizedMessage ?: "AI connection error.")
      }
    }
  }

  private fun updateFeedback(userText: String, aiReply: String) {
    val score = (85..99).random()
    _feedback.value = AiFeedback(
      grammarScore = score,
      pronunciationTip = "Great inflection! Keep enunciating vowels clearly.",
      vocabularySuggestion = "In ${_targetLanguage.value}, try varying your descriptive adjectives.",
      encouragement = "Wonderful progress in ${_targetLanguage.value}!"
    )
    val current = _userProgress.value
    val updated = current.copy(
      minutesPracticed = current.minutesPracticed + 2,
      vocabularyCount = current.vocabularyCount + 1
    )
    _userProgress.value = updated
    viewModelScope.launch {
      FirestoreRepository.saveProgress(updated)
    }
  }

  fun completeLesson(lessonId: String) {
    val current = _userProgress.value
    if (!current.completedLessons.contains(lessonId)) {
      val updated = current.copy(
        completedLessons = current.completedLessons + lessonId,
        streakDays = current.streakDays + 1
      )
      _userProgress.value = updated
      viewModelScope.launch {
        FirestoreRepository.saveProgress(updated)
      }
    }
  }

  init {
    viewModelScope.launch {
      val user = AuthRepository.currentUser
      if (user != null) {
        val loaded = FirestoreRepository.loadProgress(user.uid)
        if (loaded != null) {
          _userProgress.value = loaded
        } else {
          val newProg = UserProgress(
            userId = user.uid,
            userName = user.displayName ?: "Learner",
            email = user.email ?: ""
          )
          _userProgress.value = newProg
          FirestoreRepository.saveProgress(newProg)
        }
      }
    }
  }
}
