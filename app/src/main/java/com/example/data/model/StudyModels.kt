package com.example.data.model

enum class AppLanguage(val code: String, val nativeLabel: String, val shortLabel: String) {
  ENGLISH("en", "English", "EN"),
  HINDI("hi", "हिन्दी", "हि"),
  MARATHI("mr", "मराठी", "म"),
}

enum class ChapterStatus(val key: String) {
  NOT_STARTED("not_started"),
  REVISING("revising"),
  DONE("done");

  companion object {
    fun fromKey(key: String?): ChapterStatus =
      entries.firstOrNull { it.key == key } ?: NOT_STARTED
  }
}

enum class ElectiveSubject {
  SP,
  MATHS,
}

enum class SubjectId(val code: String) {
  BK("BK"),
  ECON("ECON"),
  OCM("OCM"),
  SP("SP"),
  MATHS("MATHS"),
  ENG("ENG"),
}

enum class StudyTab(val route: String) {
  EXPLORER("explorer"),
  EXPLAINER("explainer"),
  JOURNAL("journal"),
  QUIZ("quiz"),
  FORMATTER("formatter"),
}

data class LocalizedText(
  val en: String,
  val hi: String,
  val mr: String,
  val hiBilingual: String = hi,
  val mrBilingual: String = mr,
) {
  fun resolve(language: AppLanguage, bilingualMode: Boolean): String =
    when (language) {
      AppLanguage.ENGLISH -> en
      AppLanguage.HINDI -> if (bilingualMode) hiBilingual else hi
      AppLanguage.MARATHI -> if (bilingualMode) mrBilingual else mr
    }
}

data class SubjectInfo(
  val id: SubjectId,
  val name: LocalizedText,
  val shortLabel: String,
)

data class ChapterInfo(
  val id: String,
  val subjectId: SubjectId,
  val chapterNumber: Int,
  val title: LocalizedText,
  val keyTopics: LocalizedText,
  val defaultPrompt: String,
  val weightageHint: String,
)

data class KeyDefinition(
  val term: String,
  val meaning: String,
)

data class ConceptExplanation(
  val title: String,
  val summary: String,
  val examples: List<String>,
  val examPoints: List<String>,
  val definitions: List<KeyDefinition>,
  val encouragement: String,
  val isSamplePreview: Boolean = true,
)

data class AccountAnalysis(
  val accountName: String,
  val accountType: String,
  val natureHint: String,
  val goldenRuleApplied: String,
  val effect: String,
)

data class JournalEntryRow(
  val date: String,
  val particulars: String,
  val ledgerFolio: String,
  val debitAmount: String,
  val creditAmount: String,
  val isCreditLine: Boolean = false,
)

data class JournalBreakdown(
  val transactionInput: String,
  val overview: String,
  val accountsAffected: List<AccountAnalysis>,
  val journalRows: List<JournalEntryRow>,
  val narration: String,
  val ledgerTip: String,
  val isSamplePreview: Boolean = true,
)

enum class QuizMode {
  MCQ,
  TRUE_FALSE,
  DISTINGUISH,
  FLASHCARDS,
}

data class McqQuestion(
  val id: String,
  val question: String,
  val options: List<String>,
  val correctIndex: Int,
  val explanation: String,
)

data class TrueFalseQuestion(
  val id: String,
  val statement: String,
  val answer: Boolean,
  val explanation: String,
)

data class DistinguishPair(
  val id: String,
  val title: String,
  val leftHeader: String,
  val rightHeader: String,
  val points: List<Triple<String, String, String>>,
)

data class FlashcardItem(
  val id: String,
  val front: String,
  val back: String,
  val tag: String,
)

data class QuizPack(
  val chapterTitle: String,
  val mcqs: List<McqQuestion>,
  val trueFalseItems: List<TrueFalseQuestion>,
  val distinguishItems: List<DistinguishPair>,
  val flashcards: List<FlashcardItem>,
  val isSamplePreview: Boolean = true,
)

data class ExamPoint(
  val heading: String,
  val body: String,
  val example: String,
)

data class ExamAnswer(
  val questionTitle: String,
  val meaning: String,
  val definitionAuthor: String,
  val definitionText: String,
  val points: List<ExamPoint>,
  val conclusion: String,
  val marksHint: String,
  val isSamplePreview: Boolean = true,
)

sealed interface AiResult<out T> {
  data class Success<T>(val data: T) : AiResult<T>
  data class MalformedJson(val rawPreview: String, val reason: String) : AiResult<Nothing>
  data class Error(val message: String) : AiResult<Nothing>
}
