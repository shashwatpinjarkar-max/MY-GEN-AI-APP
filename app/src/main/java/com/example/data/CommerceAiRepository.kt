package com.example.data

import com.example.data.model.AiResult
import com.example.data.model.AppLanguage
import com.example.data.model.ConceptExplanation
import com.example.data.model.ExamAnswer
import com.example.data.model.JournalBreakdown
import com.example.data.model.KeyDefinition
import com.example.data.model.QuizPack
import kotlinx.coroutines.delay
import org.json.JSONObject

/**
 * Single AI gateway interface for HSC Commerce Buddy.
 *
 * When Firebase AI Logic is enabled, swap in a Firebase-backed implementation.
 * Without Firebase, PlaceholderCommerceAiRepository serves clearly labeled,
 * syllabus-aligned MSBSHSE sample content with zero hardcoded API keys.
 */
interface CommerceAiRepository {
  suspend fun explainConcept(
    topicOrText: String,
    language: AppLanguage,
    bilingualMode: Boolean,
  ): AiResult<ConceptExplanation>

  suspend fun analyzeJournalTransaction(
    transaction: String,
    language: AppLanguage,
    bilingualMode: Boolean,
  ): AiResult<JournalBreakdown>

  suspend fun generateQuizPack(
    chapterTitle: String,
    subjectCode: String,
    language: AppLanguage,
    bilingualMode: Boolean,
  ): AiResult<QuizPack>

  suspend fun formatExamAnswer(
    roughNotes: String,
    language: AppLanguage,
    bilingualMode: Boolean,
  ): AiResult<ExamAnswer>
}

class PlaceholderCommerceAiRepository : CommerceAiRepository {
  override suspend fun explainConcept(
    topicOrText: String,
    language: AppLanguage,
    bilingualMode: Boolean,
  ): AiResult<ConceptExplanation> {
    delay(420)
    // Safely supports JSON input pasted directly for structured preview testing
    if (topicOrText.trimStart().startsWith("{")) {
      return parseConceptJson(topicOrText)
    }
    return AiResult.Success(
      SampleExplainerContent.buildConceptExplanation(topicOrText, language, bilingualMode)
    )
  }

  override suspend fun analyzeJournalTransaction(
    transaction: String,
    language: AppLanguage,
    bilingualMode: Boolean,
  ): AiResult<JournalBreakdown> {
    delay(420)
    return AiResult.Success(
      SampleExplainerContent.buildJournalBreakdown(transaction, language, bilingualMode)
    )
  }

  override suspend fun generateQuizPack(
    chapterTitle: String,
    subjectCode: String,
    language: AppLanguage,
    bilingualMode: Boolean,
  ): AiResult<QuizPack> {
    delay(380)
    return AiResult.Success(
      SamplePracticeContent.buildQuizPack(chapterTitle, subjectCode, language, bilingualMode)
    )
  }

  override suspend fun formatExamAnswer(
    roughNotes: String,
    language: AppLanguage,
    bilingualMode: Boolean,
  ): AiResult<ExamAnswer> {
    delay(420)
    return AiResult.Success(
      SamplePracticeContent.buildExamAnswer(roughNotes, language, bilingualMode)
    )
  }

  companion object {
    /**
     * Graceful JSON parser returning AiResult.MalformedJson instead of throwing,
     * so malformed responses always render a calm fallback card.
     */
    fun parseConceptJson(rawJson: String): AiResult<ConceptExplanation> =
      try {
        val json = JSONObject(rawJson)
        val title = json.getString("title")
        val summary = json.getString("summary")
        val examplesArr = json.optJSONArray("examples")
        val examples =
          if (examplesArr != null) {
            (0 until examplesArr.length()).mapNotNull { examplesArr.optString(it).takeIf(String::isNotBlank) }
          } else emptyList()
        val pointsArr = json.optJSONArray("examPoints")
        val points =
          if (pointsArr != null) {
            (0 until pointsArr.length()).mapNotNull { pointsArr.optString(it).takeIf(String::isNotBlank) }
          } else emptyList()
        val defsArr = json.optJSONArray("definitions")
        val definitions =
          if (defsArr != null) {
            (0 until defsArr.length()).mapNotNull { i ->
              val obj = defsArr.optJSONObject(i) ?: return@mapNotNull null
              val t = obj.optString("term")
              val m = obj.optString("meaning")
              if (t.isNotBlank() && m.isNotBlank()) KeyDefinition(t, m) else null
            }
          } else emptyList()
        AiResult.Success(
          ConceptExplanation(
            title = title,
            summary = summary,
            examples = examples,
            examPoints = points,
            definitions = definitions,
            encouragement = json.optString("encouragement", "Keep revising steadily!"),
            isSamplePreview = true,
          )
        )
      } catch (e: Exception) {
        AiResult.MalformedJson(
          rawPreview = rawJson.take(240),
          reason = e.localizedMessage ?: "Invalid JSON structure",
        )
      }
  }
}
