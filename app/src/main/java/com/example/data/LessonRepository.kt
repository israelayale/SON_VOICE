package com.example.data

object LessonRepository {
  fun getLessons(): List<Lesson> = listOf(
    // English
    Lesson(
      id = "en_1",
      language = "English",
      title = "Everyday Greetings & Introductions",
      level = "Beginner",
      category = "Conversation",
      description = "Learn how to greet people naturally and introduce yourself in professional and casual settings.",
      content = "When meeting someone new, start with a warm greeting like 'Hello, it's nice to meet you' or 'Hi, I am [Name]. How are you doing?'",
      example = "A: Good morning! How is your day going?\nB: Good morning! It's going great, thank you.",
      practicePrompt = "Introduce yourself to SON in English and ask how SON's day is going."
    ),
    Lesson(
      id = "en_2",
      language = "English",
      title = "Expressing Opinions & Preferences",
      level = "Intermediate",
      category = "Grammar",
      description = "Master phrases to express your thoughts, preferences, and polite disagreements.",
      content = "Use phrases like 'In my opinion...', 'I strongly believe that...', or 'From my perspective...' to articulate your views clearly.",
      example = "I prefer learning languages through daily conversation because it builds real-world confidence.",
      practicePrompt = "Tell SON your favorite way to learn a new language and why."
    ),
    Lesson(
      id = "en_3",
      language = "English",
      title = "Advanced Professional Workplace Communication",
      level = "Advanced",
      category = "Vocabulary",
      description = "Enhance your vocabulary for meetings, negotiations, and leadership presentations.",
      content = "In professional environments, precision is key. Replace casual words with terms like 'facilitate', 'collaborate', 'streamline', and 'paradigm shift'.",
      example = "Let's collaborate to streamline our quarterly project workflow.",
      practicePrompt = "Discuss a professional goal with SON using at least two advanced workplace terms."
    ),

    // Afaan Oromoo
    Lesson(
      id = "ao_1",
      language = "Afaan Oromoo",
      title = "Bu'uura Nagaa Gaafachuu (Basic Greetings)",
      level = "Beginner",
      category = "Conversation",
      description = "Afaan Oromoodhaan nagaa gaafachuu fi waliin haasa'uu baradhaa.",
      content = "Fkn: 'Akkam jirta?' (How are you?) - Deebii: 'Nagaa kooti, ulfaadhaa' (I am well, thank you).",
      example = "A: Akkam jirtu? B: Nagaa keenya, galatoomaa.",
      practicePrompt = "Afaan Oromoodhaan SON-tti nagaa gaafadhu."
    ),
    Lesson(
      id = "ao_2",
      language = "Afaan Oromoo",
      title = "Jechoota fi Hiika Isaanii (Essential Vocabulary)",
      level = "Intermediate",
      category = "Vocabulary",
      description = "Jecha haaraa fi gaalee tajaajila irra oolan baradhaa.",
      content = "Barachuu (to learn), Dubbachuu (to speak), Beekumsa (knowledge), Jaalala (love/friendship).",
      example = "Ani guyyaa guyyaatti Afaan Oromoo nan baradha.",
      practicePrompt = "Jecha 'barachuu' jedhu fayyadamtee gaalee tolchi."
    ),

    // Amharic
    Lesson(
      id = "am_1",
      language = "Amharic",
      title = "መእመሪያ ሰላምታ እና መተዋወቅ (Basic Greetings)",
      level = "Beginner",
      category = "Conversation",
      description = "በአማርኛ ቋንቋ ሰላምታ ለመለዋወጥ እና ራስን ለማስተዋወቅ ይማሩ።",
      content = "'እንደምን አደርክ/አደርሽ?' (Good morning) - 'እግዚአብሔር ይመስገን, ሰላም ነኝ' (Praise be to God, I am well).",
      example = "A: እንደምን አለህ? B: እግዚአብሔር ይመስገን, በጣም ደህና ነኝ።",
      practicePrompt = "ከሶን (SON) ጋር በአማርኛ ሰላምታ ተለዋወጡ።"
    ),
    Lesson(
      id = "am_2",
      language = "Amharic",
      title = "ዕለታዊ ቃላት እና አነጋገር (Daily Vocabulary)",
      level = "Intermediate",
      category = "Vocabulary",
      description = "በዕለት ተዕለት ኑሮ የምንጠቀማቸው አስፈላጊ ቃላት።",
      content = "መማር (to learn), መናገር (to speak), ማዳመጥ (to listen), ቋንቋ (language).",
      example = "አማርኛ ቋንቋን መማር በጣም አስደሳች ነው።",
      practicePrompt = "ስለ ቋንቋ ትምህርት አለዎትን ሃሳብ በአማርኛ ይግለጹ።"
    )
  )
}
