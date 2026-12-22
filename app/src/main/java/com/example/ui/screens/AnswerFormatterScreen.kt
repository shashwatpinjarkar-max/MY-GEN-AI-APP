package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.SamplePracticeContent
import com.example.data.model.AppStrings
import com.example.data.model.ExamAnswer
import com.example.ui.components.AiSampleNoticeBanner
import com.example.ui.components.ErrorRetryCard
import com.example.ui.components.LoadingStudyCard
import com.example.ui.components.MalformedJsonFallbackCard
import com.example.ui.theme.AcademicTeal
import com.example.ui.theme.AcademicTealContainer
import com.example.ui.theme.LedgerIndigo
import com.example.ui.theme.SaffronContainer
import com.example.ui.theme.SaffronOchre
import com.example.ui.theme.StatusDoneBg
import com.example.ui.theme.StatusDoneText
import com.example.ui.viewmodel.StudyUiState
import com.example.ui.viewmodel.ToolState

@Composable
fun AnswerFormatterScreen(
  state: StudyUiState,
  strings: AppStrings,
  onInputChange: (String) -> Unit,
  onFormat: (String?) -> Unit,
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
          text = strings.formatterHeading,
          style = MaterialTheme.typography.headlineSmall,
          color = MaterialTheme.colorScheme.onBackground,
        )
        Text(
          text = strings.formatterSubheading,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }

    item { AiSampleNoticeBanner(strings = strings) }

    item {
      Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.padding(14.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          OutlinedTextField(
            value = state.formatterInput,
            onValueChange = onInputChange,
            label = { Text(strings.formatterPlaceholder) },
            minLines = 3,
            maxLines = 6,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier.fillMaxWidth().testTag("formatter_input"),
          )

          Text(
            text = strings.sampleNotesLabel,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            SamplePracticeContent.sampleRoughNotes.forEachIndexed { idx, sample ->
              SuggestionChip(
                onClick = { onFormat(sample) },
                label = { Text(sample.substringBefore(":"), maxLines = 1) },
                modifier = Modifier.testTag("formatter_sample_$idx"),
              )
            }
          }

          Button(
            onClick = { onFormat(null) },
            modifier = Modifier.fillMaxWidth().testTag("formatter_submit_button"),
            shape = RoundedCornerShape(12.dp),
          ) {
            Icon(Icons.Rounded.Description, null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(strings.formatterButton)
          }
        }
      }
    }

    when (val result = state.formatterState) {
      ToolState.Idle -> Unit
      ToolState.Loading -> item { LoadingStudyCard(strings.loadingMessage) }
      is ToolState.Error ->
        item {
          ErrorRetryCard(
            message = if (result.message == "EMPTY_INPUT") strings.emptyInputError else result.message,
            retryLabel = strings.retryLabel,
            onRetry = { onFormat(null) },
          )
        }
      is ToolState.Malformed ->
        item {
          MalformedJsonFallbackCard(
            strings = strings,
            rawPreview = result.rawPreview,
            reason = result.reason,
            onRetry = { onFormat(SamplePracticeContent.sampleRoughNotes.first()) },
          )
        }
      is ToolState.Success -> {
        item { FormattedAnswerCard(answer = result.data, strings = strings) }
      }
    }

    item { Spacer(modifier = Modifier.height(12.dp)) }
  }
}

@Composable
private fun FormattedAnswerCard(answer: ExamAnswer, strings: AppStrings) {
  val clipboard = LocalClipboardManager.current
  var copied by remember(answer) { mutableStateOf(false) }

  Surface(
    shape = RoundedCornerShape(20.dp),
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, AcademicTeal.copy(alpha = 0.3f)),
    modifier = Modifier.fillMaxWidth().testTag("formatted_answer_card"),
  ) {
    Column(
      modifier = Modifier.padding(18.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top,
      ) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Box(
            modifier =
              Modifier.clip(RoundedCornerShape(8.dp))
                .background(AcademicTealContainer)
                .padding(horizontal = 8.dp, vertical = 3.dp)
          ) {
            Text(
              text = answer.marksHint,
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
              color = AcademicTeal,
            )
          }
          Text(
            text = answer.questionTitle,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
          )
        }
      }

      // 1. Meaning
      Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
          text = strings.meaningLabel,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
          color = AcademicTeal,
        )
        Text(
          text = answer.meaning,
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )
      }

      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

      // 2. Definition
      Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
          text = strings.definitionLabel,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
          color = LedgerIndigo,
        )
        Surface(
          shape = RoundedCornerShape(12.dp),
          color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Text(
              text = answer.definitionText,
              style = MaterialTheme.typography.bodyMedium,
              fontStyle = FontStyle.Italic,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
              text = "— ${answer.definitionAuthor}",
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
              color = LedgerIndigo,
            )
          }
        }
      }

      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

      // 3. Numbered Features / Points
      Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
          text = strings.numberedPointsLabel,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
          color = SaffronOchre,
        )
        answer.points.forEachIndexed { idx, point ->
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.Top,
          ) {
            Box(
              modifier =
                Modifier.size(24.dp)
                  .clip(RoundedCornerShape(7.dp))
                  .background(SaffronContainer),
              contentAlignment = Alignment.Center,
            ) {
              Text(
                text = "${idx + 1}",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = SaffronOchre,
              )
            }
            Column(
              modifier = Modifier.weight(1f),
              verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
              Text(
                text = point.heading,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
              )
              Text(
                text = point.body,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
              Text(
                text = "${strings.examplePrefix} ${point.example}",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Medium,
                color = AcademicTeal,
              )
            }
          }
        }
      }

      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

      // 4. Conclusion
      Surface(
        shape = RoundedCornerShape(12.dp),
        color = StatusDoneBg.copy(alpha = 0.65f),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.padding(12.dp),
          verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
          Text(
            text = strings.conclusionLabel,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = StatusDoneText,
          )
          Text(
            text = answer.conclusion,
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFF15472E),
          )
        }
      }

      OutlinedButton(
        onClick = {
          val plain =
            buildString {
              appendLine(answer.questionTitle)
              appendLine()
              appendLine(strings.meaningLabel)
              appendLine(answer.meaning)
              appendLine()
              appendLine(strings.definitionLabel)
              appendLine("${answer.definitionText} — ${answer.definitionAuthor}")
              appendLine()
              appendLine(strings.numberedPointsLabel)
              answer.points.forEachIndexed { idx, p ->
                appendLine("${idx + 1}. ${p.heading}: ${p.body} (${strings.examplePrefix} ${p.example})")
              }
              appendLine()
              appendLine(strings.conclusionLabel)
              appendLine(answer.conclusion)
            }
          clipboard.setText(AnnotatedString(plain))
          copied = true
        },
        modifier = Modifier.fillMaxWidth().testTag("copy_answer_button"),
      ) {
        Icon(
          imageVector = if (copied) Icons.Rounded.Check else Icons.Rounded.ContentCopy,
          contentDescription = null,
          modifier = Modifier.size(18.dp),
        )
        Spacer(Modifier.width(8.dp))
        Text(if (copied) strings.copiedAnswer else strings.copyAnswer)
      }
    }
  }
}
