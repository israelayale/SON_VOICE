package com.example.data

data class ChatMessage(
  val id: String = java.util.UUID.randomUUID().toString(),
  val sender: MessageSender,
  val text: String,
  val timestamp: Long = System.currentTimeMillis()
)

enum class MessageSender {
  USER, SON
}

data class AiFeedback(
  val grammarScore: Int = 90,
  val pronunciationTip: String = "Keep your tone clear and enunciate terminal consonants.",
  val vocabularySuggestion: String = "Try using 'furthermore' instead of 'also'.",
  val encouragement: String = "Great job! Your fluency is improving wonderfully."
)
