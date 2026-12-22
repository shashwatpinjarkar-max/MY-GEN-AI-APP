package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CommerceAiRepository
import com.example.data.PlaceholderCommerceAiRepository
import com.example.data.SampleExplainerContent
import com.example.data.SamplePracticeContent
import com.example.data.StudyPreferencesRepository
import com.example.data.SyllabusData
import com.example.data.model.AiResult
import com.example.data.model.AppLanguage
import com.example.data.model.ChapterInfo
import com.example.data.model.ChapterStatus
import com.example.data.model.ConceptExplanation
import com.example.data.model.ElectiveSubject
import com.example.data.model.ExamAnswer
import com.example.data.model.JournalBreakdown
import com.example.data.model.QuizMode
import com.example.data.model.QuizPack
import com.example.data.model.StudyTab
import com.example.data.model.SubjectId
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface ToolState<out T> {
  data object Idle : ToolState<Nothing>
  data object Loading : ToolState<Nothing>
  data class Success<T>(val data: T) : ToolState<T>
  data class Malformed(val rawPreview: String, val reason: String) : ToolState<Nothing>
  data class Error(val message: String) : ToolState<Nothing>
}

data class StudyUiState(
  val language: AppLanguage = AppLanguage.ENGLISH,
  val bilingualMode: Boolean = true,
  val electiveSubject: ElectiveSubject = ElectiveSubject.SP,
  val chapterStatuses: Map<String, ChapterStatus> = emptyMap(),
  val selectedTab: StudyTab = StudyTab.EXPLORER,
  val selectedSubjectFilter: SubjectId? = null,
  val expandedChapterId: String? = "bk_2",
  // Explainer
  val explainerInput: String = "Double Entry System & Golden Rules",
  val explainerState: ToolState<ConceptExplanation> = ToolState.Idle,
  // Journal Coach
  val journalInput: String = "Started business with cash ₹50,000",
  val journalState: ToolState<JournalBreakdown> = ToolState.Idle,
  // Quiz & Flashcards
  val selectedQuizChapterId: String = "bk_2",
  val quizMode: QuizMode = QuizMode.MCQ,
  val quizState: ToolState<QuizPack> = ToolState.Idle,
  val mcqAnswers: Map<String, Int> = emptyMap(),
  val tfAnswers: Map<String, Boolean> = emptyMap(),
  val flashcardIndex: Int = 0,
  val flashcardFlipped: Boolean = false,
  // Exam Answer Formatter
  val formatterInput: String = SamplePracticeContent.sampleRoughNotes.first(),
  val formatterState: ToolState<ExamAnswer> = ToolState.Idle,
)

class StudyViewModel(application: Application) : AndroidViewModel(application) {
  private val prefsRepo = StudyPreferencesRepository(application.applicationContext)
  private val aiRepo: CommerceAiRepository = PlaceholderCommerceAiRepository()

  private val _uiState =
    MutableStateFlow(
      StudyUiState(
        explainerState =
          ToolState.Success(
            SampleExplainerContent.buildConceptExplanation(
              "Double Entry System & Golden Rules",
              AppLanguage.ENGLISH,
              true,
            )
          ),
        journalState =
          ToolState.Success(
            SampleExplainerContent.buildJournalBreakdown(
              "Started business with cash ₹50,000",
              AppLanguage.ENGLISH,
              true,
            )
          ),
        quizState =
          ToolState.Success(
            SamplePracticeContent.buildQuizPack(
              "Meaning & Fundamentals of Double Entry",
              "BK",
              AppLanguage.ENGLISH,
              true,
            )
          ),
        formatterState =
          ToolState.Success(
            SamplePracticeContent.buildExamAnswer(
              SamplePracticeContent.sampleRoughNotes.first(),
              AppLanguage.ENGLISH,
              true,
            )
          ),
      )
    )
  val uiState: StateFlow<StudyUiState> = _uiState.asStateFlow()

  init {
    viewModelScope.launch {
      prefsRepo.preferencesFlow.collect { stored ->
        val languageChanged =
          stored.language != _uiState.value.language ||
            stored.bilingualMode != _uiState.value.bilingualMode
        _uiState.update { state ->
          val nextFilter =
            when {
              stored.electiveSubject == ElectiveSubject.SP &&
                state.selectedSubjectFilter == SubjectId.MATHS -> null
              stored.electiveSubject == ElectiveSubject.MATHS &&
                state.selectedSubjectFilter == SubjectId.SP -> null
              else -> state.selectedSubjectFilter
            }
          state.copy(
            language = stored.language,
            bilingualMode = stored.bilingualMode,
            electiveSubject = stored.electiveSubject,
            chapterStatuses = stored.chapterStatuses,
            selectedSubjectFilter = nextFilter,
          )
        }
        if (languageChanged) {
          refreshDisplayedTutorContent(stored.language, stored.bilingualMode)
        }
      }
    }
  }

  private fun refreshDisplayedTutorContent(language: AppLanguage, bilingual: Boolean) {
    val s = _uiState.value
    val chapter = SyllabusData.chapters.firstOrNull { it.id == s.selectedQuizChapterId }
    _uiState.update {
      it.copy(
        explainerState =
          ToolState.Success(
            SampleExplainerContent.buildConceptExplanation(it.explainerInput, language, bilingual)
          ),
        journalState =
          ToolState.Success(
            SampleExplainerContent.buildJournalBreakdown(it.journalInput, language, bilingual)
          ),
        quizState =
          ToolState.Success(
            SamplePracticeContent.buildQuizPack(
              chapterTitle = chapter?.title?.resolve(language, bilingual) ?: "Double Entry",
              subjectCode = chapter?.subjectId?.code ?: "BK",
              language = language,
              bilingual = bilingual,
            )
          ),
        formatterState =
          ToolState.Success(
            SamplePracticeContent.buildExamAnswer(it.formatterInput, language, bilingual)
          ),
      )
    }
  }

  fun selectLanguage(language: AppLanguage) {
    _uiState.update { it.copy(language = language) }
    refreshDisplayedTutorContent(language, _uiState.value.bilingualMode)
    viewModelScope.launch { prefsRepo.setLanguage(language) }
  }

  fun toggleBilingualMode() {
    val next = !_uiState.value.bilingualMode
    _uiState.update { it.copy(bilingualMode = next) }
    refreshDisplayedTutorContent(_uiState.value.language, next)
    viewModelScope.launch { prefsRepo.setBilingualMode(next) }
  }

  fun selectElective(elective: ElectiveSubject) {
    _uiState.update { state ->
      val clearedFilter =
        if (
          (elective == ElectiveSubject.SP && state.selectedSubjectFilter == SubjectId.MATHS) ||
          (elective == ElectiveSubject.MATHS && state.selectedSubjectFilter == SubjectId.SP)
        ) null else state.selectedSubjectFilter
      state.copy(electiveSubject = elective, selectedSubjectFilter = clearedFilter)
    }
    viewModelScope.launch { prefsRepo.setElectiveSubject(elective) }
  }

  fun selectTab(tab: StudyTab) {
    _uiState.update { it.copy(selectedTab = tab) }
  }

  fun selectSubjectFilter(subjectId: SubjectId?) {
    _uiState.update { it.copy(selectedSubjectFilter = subjectId) }
  }

  fun toggleChapterExpanded(chapterId: String) {
    _uiState.update {
      it.copy(expandedChapterId = if (it.expandedChapterId == chapterId) null else chapterId)
    }
  }

  fun updateChapterStatus(chapterId: String, status: ChapterStatus) {
    _uiState.update {
      it.copy(chapterStatuses = it.chapterStatuses.toMutableMap().apply { put(chapterId, status) })
    }
    viewModelScope.launch { prefsRepo.setChapterStatus(chapterId, status) }
  }

  fun openChapterInExplainer(chapter: ChapterInfo) {
    _uiState.update {
      it.copy(
        explainerInput = chapter.defaultPrompt,
        selectedTab = StudyTab.EXPLAINER,
      )
    }
    runExplainer(chapter.defaultPrompt)
  }

  fun openChapterInQuiz(chapter: ChapterInfo) {
    _uiState.update {
      it.copy(
        selectedQuizChapterId = chapter.id,
        selectedTab = StudyTab.QUIZ,
        mcqAnswers = emptyMap(),
        tfAnswers = emptyMap(),
        flashcardIndex = 0,
        flashcardFlipped = false,
      )
    }
    loadQuizForChapter(chapter.id)
  }

  fun openChapterInFormatter(chapter: ChapterInfo) {
    val notes =
      "${chapter.defaultPrompt}: ${chapter.keyTopics.en}"
    _uiState.update {
      it.copy(
        formatterInput = notes,
        selectedTab = StudyTab.FORMATTER,
      )
    }
    formatNotes(notes)
  }

  fun openChapterInJournal() {
    _uiState.update { it.copy(selectedTab = StudyTab.JOURNAL) }
  }

  fun updateExplainerInput(text: String) {
    _uiState.update { it.copy(explainerInput = text) }
  }

  fun runExplainer(overrideInput: String? = null) {
    val input = (overrideInput ?: _uiState.value.explainerInput).trim()
    if (input.isEmpty()) {
      _uiState.update { it.copy(explainerState = ToolState.Error("EMPTY_INPUT")) }
      return
    }
    val lang = _uiState.value.language
    val bi = _uiState.value.bilingualMode
    _uiState.update { it.copy(explainerInput = input, explainerState = ToolState.Loading) }
    viewModelScope.launch {
      when (val result = aiRepo.explainConcept(input, lang, bi)) {
        is AiResult.Success ->
          _uiState.update { it.copy(explainerState = ToolState.Success(result.data)) }
        is AiResult.MalformedJson ->
          _uiState.update {
            it.copy(explainerState = ToolState.Malformed(result.rawPreview, result.reason))
          }
        is AiResult.Error ->
          _uiState.update { it.copy(explainerState = ToolState.Error(result.message)) }
      }
    }
  }

  fun updateJournalInput(text: String) {
    _uiState.update { it.copy(journalInput = text) }
  }

  fun analyzeJournal(overrideInput: String? = null) {
    val input = (overrideInput ?: _uiState.value.journalInput).trim()
    if (input.isEmpty()) {
      _uiState.update { it.copy(journalState = ToolState.Error("EMPTY_INPUT")) }
      return
    }
    val lang = _uiState.value.language
    val bi = _uiState.value.bilingualMode
    _uiState.update { it.copy(journalInput = input, journalState = ToolState.Loading) }
    viewModelScope.launch {
      when (val result = aiRepo.analyzeJournalTransaction(input, lang, bi)) {
        is AiResult.Success ->
          _uiState.update { it.copy(journalState = ToolState.Success(result.data)) }
        is AiResult.MalformedJson ->
          _uiState.update {
            it.copy(journalState = ToolState.Malformed(result.rawPreview, result.reason))
          }
        is AiResult.Error ->
          _uiState.update { it.copy(journalState = ToolState.Error(result.message)) }
      }
    }
  }

  fun selectQuizChapter(chapterId: String) {
    _uiState.update {
      it.copy(
        selectedQuizChapterId = chapterId,
        mcqAnswers = emptyMap(),
        tfAnswers = emptyMap(),
        flashcardIndex = 0,
        flashcardFlipped = false,
      )
    }
    loadQuizForChapter(chapterId)
  }

  fun selectQuizMode(mode: QuizMode) {
    _uiState.update { it.copy(quizMode = mode) }
  }

  fun loadQuizForChapter(chapterId: String = _uiState.value.selectedQuizChapterId) {
    val chapter = SyllabusData.chapters.firstOrNull { it.id == chapterId }
    val lang = _uiState.value.language
    val bi = _uiState.value.bilingualMode
    _uiState.update {
      it.copy(
        quizState = ToolState.Loading,
        mcqAnswers = emptyMap(),
        tfAnswers = emptyMap(),
        flashcardIndex = 0,
        flashcardFlipped = false,
      )
    }
    viewModelScope.launch {
      when (
        val result =
          aiRepo.generateQuizPack(
            chapterTitle = chapter?.title?.resolve(lang, bi) ?: "Double Entry",
            subjectCode = chapter?.subjectId?.code ?: "BK",
            language = lang,
            bilingualMode = bi,
          )
      ) {
        is AiResult.Success ->
          _uiState.update { it.copy(quizState = ToolState.Success(result.data)) }
        is AiResult.MalformedJson ->
          _uiState.update {
            it.copy(quizState = ToolState.Malformed(result.rawPreview, result.reason))
          }
        is AiResult.Error ->
          _uiState.update { it.copy(quizState = ToolState.Error(result.message)) }
      }
    }
  }

  fun answerMcq(questionId: String, optionIndex: Int) {
    _uiState.update {
      it.copy(mcqAnswers = it.mcqAnswers.toMutableMap().apply { put(questionId, optionIndex) })
    }
  }

  fun answerTrueFalse(questionId: String, answer: Boolean) {
    _uiState.update {
      it.copy(tfAnswers = it.tfAnswers.toMutableMap().apply { put(questionId, answer) })
    }
  }

  fun resetQuizAnswers() {
    _uiState.update { it.copy(mcqAnswers = emptyMap(), tfAnswers = emptyMap()) }
  }

  fun flipFlashcard() {
    _uiState.update { it.copy(flashcardFlipped = !it.flashcardFlipped) }
  }

  fun stepFlashcard(delta: Int, totalCount: Int) {
    if (totalCount <= 0) return
    _uiState.update {
      val next = (it.flashcardIndex + delta + totalCount) % totalCount
      it.copy(flashcardIndex = next, flashcardFlipped = false)
    }
  }

  fun updateFormatterInput(text: String) {
    _uiState.update { it.copy(formatterInput = text) }
  }

  fun formatNotes(overrideInput: String? = null) {
    val input = (overrideInput ?: _uiState.value.formatterInput).trim()
    if (input.isEmpty()) {
      _uiState.update { it.copy(formatterState = ToolState.Error("EMPTY_INPUT")) }
      return
    }
    val lang = _uiState.value.language
    val bi = _uiState.value.bilingualMode
    _uiState.update { it.copy(formatterInput = input, formatterState = ToolState.Loading) }
    viewModelScope.launch {
      when (val result = aiRepo.formatExamAnswer(input, lang, bi)) {
        is AiResult.Success ->
          _uiState.update { it.copy(formatterState = ToolState.Success(result.data)) }
        is AiResult.MalformedJson ->
          _uiState.update {
            it.copy(formatterState = ToolState.Malformed(result.rawPreview, result.reason))
          }
        is AiResult.Error ->
          _uiState.update { it.copy(formatterState = ToolState.Error(result.message)) }
      }
    }
  }
}
