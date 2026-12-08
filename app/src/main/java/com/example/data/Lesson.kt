package com.example.data

data class Lesson(
  val id: String,
  val language: String, // English, Afaan Oromoo, Amharic
  val title: String,
  val level: String, // Beginner, Intermediate, Advanced
  val category: String, // Conversation, Vocabulary, Grammar, Pronunciation
  val description: String,
  val content: String,
  val example: String,
  val practicePrompt: String
)
