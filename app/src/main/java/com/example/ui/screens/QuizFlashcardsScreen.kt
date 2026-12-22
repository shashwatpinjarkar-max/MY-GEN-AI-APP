package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.Flip
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.SyllabusData
import com.example.data.model.AppStrings
import com.example.data.model.DistinguishPair
import com.example.data.model.FlashcardItem
import com.example.data.model.McqQuestion
import com.example.data.model.QuizMode
import com.example.data.model.QuizPack
import com.example.data.model.TrueFalseQuestion
import com.example.ui.components.AiSampleNoticeBanner
import com.example.ui.components.ErrorRetryCard
import com.example.ui.components.LoadingStudyCard
import com.example.ui.components.MalformedJsonFallbackCard
import com.example.ui.theme.AcademicTeal
import com.example.ui.theme.AcademicTealContainer
import com.example.ui.theme.LedgerIndigo
import com.example.ui.theme.LedgerIndigoContainer
import com.example.ui.theme.OnAcademicTealContainer
import com.example.ui.theme.SaffronContainer
import com.example.ui.theme.SaffronOchre
import com.example.ui.theme.StatusDoneBg
import com.example.ui.theme.StatusDoneText
import com.example.ui.theme.StudyError
import com.example.ui.theme.StudyErrorContainer
import com.example.ui.viewmodel.StudyUiState
import com.example.ui.viewmodel.ToolState

@Composable
fun QuizFlashcardsScreen(
  state: StudyUiState,
  strings: AppStrings,
  onSelectChapter: (String) -> Unit,
  onSelectMode: (QuizMode) -> Unit,
  onAnswerMcq: (String, Int) -> Unit,
  onAnswerTf: (String, Boolean) -> Unit,
  onResetAnswers: () -> Unit,
  onFlipCard: () -> Unit,
  onStepCard: (Int, Int) -> Unit,
  onReload: () -> Unit,
  modifier: Modifier = Modifier,
) {
  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    item {
      Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
          text = strings.quizHeading,
          style = MaterialTheme.typography.headlineSmall,
          color = MaterialTheme.colorScheme.onBackground,
        )
        Text(
          text = strings.quizSubheading,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }

    item { AiSampleNoticeBanner(strings = strings) }

    // Chapter Selector Row
    item {
      Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
          text = strings.selectChapterLabel,
          style = MaterialTheme.typography.labelLarge,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Row(
          modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          SyllabusData.chapters.take(8).forEach { chapter ->
            val selected = state.selectedQuizChapterId == chapter.id
            FilterChip(
              selected = selected,
              onClick = { onSelectChapter(chapter.id) },
              label = {
                Text(
                  text = "${chapter.subjectId.code} · Ch ${chapter.chapterNumber}",
                  maxLines = 1,
                )
              },
              modifier = Modifier.testTag("quiz_chapter_${chapter.id}"),
              colors =
                FilterChipDefaults.filterChipColors(
                  selectedContainerColor = AcademicTealContainer,
                  selectedLabelColor = OnAcademicTealContainer,
                ),
            )
          }
        }
      }
    }

    // Mode Switcher: MCQs | True/False | Distinguish | Flashcards
    item {
      Row(
        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        val modes =
          listOf(
            QuizMode.MCQ to strings.modeMcq,
            QuizMode.TRUE_FALSE to strings.modeTrueFalse,
            QuizMode.DISTINGUISH to strings.modeDistinguish,
            QuizMode.FLASHCARDS to strings.modeFlashcards,
          )
        modes.forEach { (mode, label) ->
          val selected = state.quizMode == mode
          FilterChip(
            selected = selected,
            onClick = { onSelectMode(mode) },
            label = { Text(label) },
            modifier = Modifier.testTag("quiz_mode_${mode.name.lowercase()}"),
            colors =
              FilterChipDefaults.filterChipColors(
                selectedContainerColor = AcademicTeal,
                selectedLabelColor = Color.White,
              ),
          )
        }
      }
    }

    when (val result = state.quizState) {
      ToolState.Idle -> Unit
      ToolState.Loading -> item { LoadingStudyCard(strings.loadingMessage) }
      is ToolState.Error ->
        item {
          ErrorRetryCard(
            message = result.message,
            retryLabel = strings.retryLabel,
            onRetry = onReload,
          )
        }
      is ToolState.Malformed ->
        item {
          MalformedJsonFallbackCard(
            strings = strings,
            rawPreview = result.rawPreview,
            reason = result.reason,
            onRetry = onReload,
          )
        }
      is ToolState.Success -> {
        val pack: QuizPack = result.data
        when (state.quizMode) {
          QuizMode.MCQ -> {
            item {
              val correct =
                pack.mcqs.count { q -> state.mcqAnswers[q.id] == q.correctIndex }
              ScoreHeaderBar(
                label = "${strings.scoreSummaryLabel}: $correct / ${pack.mcqs.size}",
                resetLabel = strings.resetQuizLabel,
                onReset = onResetAnswers,
              )
            }
            items(pack.mcqs, key = { it.id }) { q ->
              McqCard(
                question = q,
                selectedOption = state.mcqAnswers[q.id],
                strings = strings,
                onSelect = { idx -> onAnswerMcq(q.id, idx) },
              )
            }
          }

          QuizMode.TRUE_FALSE -> {
            item {
              val correct =
                pack.trueFalseItems.count { q -> state.tfAnswers[q.id] == q.answer }
              ScoreHeaderBar(
                label = "${strings.scoreSummaryLabel}: $correct / ${pack.trueFalseItems.size}",
                resetLabel = strings.resetQuizLabel,
                onReset = onResetAnswers,
              )
            }
            items(pack.trueFalseItems, key = { it.id }) { tf ->
              TrueFalseCard(
                item = tf,
                selectedAnswer = state.tfAnswers[tf.id],
                strings = strings,
                onAnswer = { ans -> onAnswerTf(tf.id, ans) },
              )
            }
          }

          QuizMode.DISTINGUISH -> {
            items(pack.distinguishItems, key = { it.id }) { pair ->
              DistinguishTableCard(pair = pair, strings = strings)
            }
          }

          QuizMode.FLASHCARDS -> {
            item {
              val cards = pack.flashcards
              if (cards.isNotEmpty()) {
                val idx = state.flashcardIndex.coerceIn(0, cards.lastIndex)
                FlashcardDeckView(
                  card = cards[idx],
                  index = idx,
                  total = cards.size,
                  flipped = state.flashcardFlipped,
                  strings = strings,
                  onFlip = onFlipCard,
                  onPrev = { onStepCard(-1, cards.size) },
                  onNext = { onStepCard(1, cards.size) },
                )
              }
            }
          }
        }
      }
    }

    item { Spacer(modifier = Modifier.height(12.dp)) }
  }
}

@Composable
private fun ScoreHeaderBar(
  label: String,
  resetLabel: String,
  onReset: () -> Unit,
) {
  Surface(
    shape = RoundedCornerShape(14.dp),
    color = AcademicTealContainer.copy(alpha = 0.65f),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 8.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Text(
        text = label,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        color = OnAcademicTealContainer,
      )
      OutlinedButton(
        onClick = onReset,
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
        modifier = Modifier.testTag("quiz_reset_button"),
      ) {
        Icon(Icons.Rounded.Refresh, null, modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(4.dp))
        Text(resetLabel)
      }
    }
  }
}

@Composable
private fun McqCard(
  question: McqQuestion,
  selectedOption: Int?,
  strings: AppStrings,
  onSelect: (Int) -> Unit,
) {
  val answered = selectedOption != null
  val isCorrect = selectedOption == question.correctIndex

  Surface(
    shape = RoundedCornerShape(18.dp),
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    modifier = Modifier.fillMaxWidth().testTag("mcq_card_${question.id}"),
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Text(
        text = question.question,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.onSurface,
      )
      question.options.forEachIndexed { idx, opt ->
        val isPicked = selectedOption == idx
        val isRight = idx == question.correctIndex
        val bg =
          when {
            !answered -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
            isRight -> StatusDoneBg
            isPicked -> StudyErrorContainer
            else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
          }
        val border =
          when {
            !answered -> MaterialTheme.colorScheme.outlineVariant
            isRight -> StatusDoneText
            isPicked -> StudyError
            else -> MaterialTheme.colorScheme.outlineVariant
          }
        val fg =
          when {
            !answered -> MaterialTheme.colorScheme.onSurface
            isRight -> StatusDoneText
            isPicked -> StudyError
            else -> MaterialTheme.colorScheme.onSurfaceVariant
          }
        Surface(
          onClick = { onSelect(idx) },
          shape = RoundedCornerShape(12.dp),
          color = bg,
          border = BorderStroke(1.dp, border),
          modifier = Modifier.fillMaxWidth().minimumInteractiveComponentSize(),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Text(
              text = "${('A' + idx)}.",
              style = MaterialTheme.typography.labelLarge,
              fontWeight = FontWeight.Bold,
              color = fg,
            )
            Text(
              text = opt,
              style = MaterialTheme.typography.bodyMedium,
              color = fg,
              modifier = Modifier.weight(1f),
            )
            if (answered && isRight) {
              Icon(Icons.Rounded.CheckCircle, null, tint = StatusDoneText, modifier = Modifier.size(18.dp))
            } else if (answered && isPicked) {
              Icon(Icons.Rounded.Cancel, null, tint = StudyError, modifier = Modifier.size(18.dp))
            }
          }
        }
      }
      if (answered) {
        Surface(
          shape = RoundedCornerShape(12.dp),
          color = if (isCorrect) StatusDoneBg.copy(alpha = 0.65f) else SaffronContainer,
          modifier = Modifier.fillMaxWidth(),
        ) {
          Text(
            text = "${if (isCorrect) strings.correctLabel else strings.tryAgainLabel} ${question.explanation}",
            style = MaterialTheme.typography.bodySmall,
            color = if (isCorrect) Color(0xFF15472E) else Color(0xFF4A2B00),
            modifier = Modifier.padding(10.dp),
          )
        }
      }
    }
  }
}

@Composable
private fun TrueFalseCard(
  item: TrueFalseQuestion,
  selectedAnswer: Boolean?,
  strings: AppStrings,
  onAnswer: (Boolean) -> Unit,
) {
  val answered = selectedAnswer != null
  val isCorrect = selectedAnswer == item.answer

  Surface(
    shape = RoundedCornerShape(18.dp),
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Text(
        text = item.statement,
        style = MaterialTheme.typography.bodyLarge,
        fontWeight = FontWeight.Medium,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        listOf(true to strings.trueLabel, false to strings.falseLabel).forEach { (value, label) ->
          val picked = selectedAnswer == value
          val right = value == item.answer
          val bg =
            when {
              !answered -> MaterialTheme.colorScheme.surfaceVariant
              right -> StatusDoneBg
              picked -> StudyErrorContainer
              else -> MaterialTheme.colorScheme.surfaceVariant
            }
          val fg =
            when {
              !answered -> MaterialTheme.colorScheme.onSurface
              right -> StatusDoneText
              picked -> StudyError
              else -> MaterialTheme.colorScheme.onSurfaceVariant
            }
          Surface(
            onClick = { onAnswer(value) },
            shape = RoundedCornerShape(12.dp),
            color = bg,
            border = BorderStroke(1.dp, if (picked || (answered && right)) fg else MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.weight(1f).minimumInteractiveComponentSize(),
          ) {
            Box(
              modifier = Modifier.padding(vertical = 12.dp),
              contentAlignment = Alignment.Center,
            ) {
              Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = fg,
              )
            }
          }
        }
      }
      if (answered) {
        Text(
          text = item.explanation,
          style = MaterialTheme.typography.bodySmall,
          color = if (isCorrect) StatusDoneText else Color(0xFF5C3806),
        )
      }
    }
  }
}

@Composable
private fun DistinguishTableCard(pair: DistinguishPair, strings: AppStrings) {
  Surface(
    shape = RoundedCornerShape(18.dp),
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, LedgerIndigo.copy(alpha = 0.3f)),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column {
      Box(
        modifier =
          Modifier.fillMaxWidth()
            .background(LedgerIndigoContainer)
            .padding(horizontal = 14.dp, vertical = 10.dp)
      ) {
        Text(
          text = pair.title,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
          color = LedgerIndigo,
        )
      }
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(10.dp)
      ) {
        Text(
          text = strings.basisCol,
          style = MaterialTheme.typography.labelSmall,
          fontWeight = FontWeight.Bold,
          modifier = Modifier.weight(0.9f),
        )
        Text(
          text = pair.leftHeader,
          style = MaterialTheme.typography.labelSmall,
          fontWeight = FontWeight.Bold,
          color = AcademicTeal,
          modifier = Modifier.weight(1.2f),
        )
        Text(
          text = pair.rightHeader,
          style = MaterialTheme.typography.labelSmall,
          fontWeight = FontWeight.Bold,
          color = LedgerIndigo,
          modifier = Modifier.weight(1.2f),
        )
      }
      HorizontalDivider(color = MaterialTheme.colorScheme.outline)
      pair.points.forEach { (basis, left, right) ->
        Row(
          modifier = Modifier.fillMaxWidth().padding(10.dp),
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Text(
            text = basis,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(0.9f),
          )
          Text(
            text = left,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1.2f),
          )
          Text(
            text = right,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1.2f),
          )
        }
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
      }
    }
  }
}

@Composable
private fun FlashcardDeckView(
  card: FlashcardItem,
  index: Int,
  total: Int,
  flipped: Boolean,
  strings: AppStrings,
  onFlip: () -> Unit,
  onPrev: () -> Unit,
  onNext: () -> Unit,
) {
  Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
    Surface(
      shape = RoundedCornerShape(22.dp),
      color = if (flipped) AcademicTealContainer else MaterialTheme.colorScheme.surface,
      border =
        BorderStroke(
          1.5.dp,
          if (flipped) AcademicTeal else MaterialTheme.colorScheme.outline,
        ),
      modifier =
        Modifier.fillMaxWidth()
          .height(230.dp)
          .clip(RoundedCornerShape(22.dp))
          .clickable { onFlip() }
          .testTag("flashcard_surface"),
    ) {
      Column(
        modifier = Modifier.fillMaxSize().padding(22.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Box(
            modifier =
              Modifier.clip(RoundedCornerShape(999.dp))
                .background(if (flipped) Color.White else SaffronContainer)
                .padding(horizontal = 10.dp, vertical = 4.dp)
          ) {
            Text(
              text = card.tag,
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
              color = if (flipped) AcademicTeal else SaffronOchre,
            )
          }
          Text(
            text = "${index + 1} / $total",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }

        AnimatedContent(
          targetState = flipped,
          transitionSpec = { fadeIn() togetherWith fadeOut() },
          label = "flashcardFlip",
        ) { showBack ->
          Text(
            text = if (showBack) card.back else card.front,
            style = if (showBack) MaterialTheme.typography.titleMedium else MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.SemiBold,
            color = if (showBack) OnAcademicTealContainer else MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 8.dp),
          )
        }

        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Icon(
            Icons.Rounded.Flip,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(16.dp),
          )
          Text(
            text = strings.tapToFlip,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }
    }

    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      OutlinedButton(
        onClick = onPrev,
        modifier = Modifier.weight(1f).testTag("flashcard_prev_button"),
      ) {
        Icon(Icons.AutoMirrored.Rounded.ArrowBack, null, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(6.dp))
        Text(strings.prevCard)
      }
      Button(
        onClick = onNext,
        modifier = Modifier.weight(1f).testTag("flashcard_next_button"),
      ) {
        Text(strings.nextCard)
        Spacer(Modifier.width(6.dp))
        Icon(Icons.AutoMirrored.Rounded.ArrowForward, null, modifier = Modifier.size(18.dp))
      }
    }
  }
}
