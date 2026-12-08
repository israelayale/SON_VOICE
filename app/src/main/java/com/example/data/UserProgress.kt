package com.example.data

data class UserProgress(
  val userId: String = "",
  val userName: String = "Learner",
  val email: String = "",
  val streakDays: Int = 3,
  val minutesPracticed: Int = 45,
  val completedLessons: List<String> = emptyList(),
  val vocabularyCount: Int = 24,
  val selectedLanguage: String = "English" // English, Afaan Oromoo, Amharic
)
