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
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CheckCircleOutline
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.AppStrings
import com.example.data.model.ConceptExplanation
import com.example.ui.components.AiSampleNoticeBanner
import com.example.ui.components.ErrorRetryCard
import com.example.ui.components.LoadingStudyCard
import com.example.ui.components.MalformedJsonFallbackCard
import com.example.ui.theme.AcademicTeal
import com.example.ui.theme.AcademicTealContainer
import com.example.ui.theme.LedgerIndigo
import com.example.ui.theme.LedgerIndigoContainer
import com.example.ui.theme.SaffronContainer
import com.example.ui.theme.SaffronOchre
import com.example.ui.theme.StatusDoneBg
import com.example.ui.theme.StatusDoneText
import com.example.ui.viewmodel.StudyUiState
import com.example.ui.viewmodel.ToolState

private val quickTopics =
  listOf(
    "Double Entry System",
    "Functions of Money",
    "Sole Trading Concern",
    "Memorandum of Association",
  )

@Composable
fun ExplainerScreen(
  state: StudyUiState,
  strings: AppStrings,
  onInputChange: (String) -> Unit,
  onExplain: (String?) -> Unit,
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
          text = strings.explainerHeading,
          style = MaterialTheme.typography.headlineSmall,
          color = MaterialTheme.colorScheme.onBackground,
        )
        Text(
          text = strings.explainerSubheading,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }

    item {
      AiSampleNoticeBanner(strings = strings)
    }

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
            value = state.explainerInput,
            onValueChange = onInputChange,
            label = { Text(strings.explainerPlaceholder) },
            minLines = 2,
            maxLines = 5,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier.fillMaxWidth().testTag("explainer_input"),
          )

          Text(
            text = strings.quickTopicsLabel,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            quickTopics.forEach { topic ->
              SuggestionChip(
                onClick = { onExplain(topic) },
                label = { Text(topic, maxLines = 1) },
                modifier = Modifier.testTag("quick_topic_${topic.lowercase().replace(" ", "_")}"),
              )
            }
          }

          Button(
            onClick = { onExplain(null) },
            modifier = Modifier.fillMaxWidth().testTag("explainer_submit_button"),
            shape = RoundedCornerShape(12.dp),
          ) {
            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(strings.explainerButton)
          }
        }
      }
    }

    when (val result = state.explainerState) {
      ToolState.Idle -> Unit
      ToolState.Loading -> item { LoadingStudyCard(strings.loadingMessage) }
      is ToolState.Error ->
        item {
          ErrorRetryCard(
            message = if (result.message == "EMPTY_INPUT") strings.emptyInputError else result.message,
            retryLabel = strings.retryLabel,
            onRetry = { onExplain(null) },
          )
        }
      is ToolState.Malformed ->
        item {
          MalformedJsonFallbackCard(
            strings = strings,
            rawPreview = result.rawPreview,
            reason = result.reason,
            onRetry = { onExplain("Double Entry System") },
          )
        }
      is ToolState.Success -> {
        item { ExplanationResultView(result.data, strings) }
      }
    }

    item { Spacer(modifier = Modifier.height(12.dp)) }
  }
}

@Composable
private fun ExplanationResultView(data: ConceptExplanation, strings: AppStrings) {
  Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
    // Summary Card
    SectionCard(
      icon = Icons.Rounded.MenuBook,
      title = "${strings.summaryTitle} · ${data.title}",
      accent = AcademicTeal,
      containerBg = AcademicTealContainer,
    ) {
      Text(
        text = data.summary,
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurface,
      )
    }

    // Real-life Maharashtra Examples
    SectionCard(
      icon = Icons.Rounded.Lightbulb,
      title = strings.examplesTitle,
      accent = SaffronOchre,
      containerBg = SaffronContainer,
    ) {
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        data.examples.forEach { example ->
          Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
              text = "•",
              style = MaterialTheme.typography.titleMedium,
              color = SaffronOchre,
              fontWeight = FontWeight.Bold,
            )
            Text(
              text = example,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )
          }
        }
      }
    }

    // Exam-ready bullet points
    SectionCard(
      icon = Icons.Rounded.CheckCircleOutline,
      title = strings.examPointsTitle,
      accent = StatusDoneText,
      containerBg = StatusDoneBg,
    ) {
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        data.examPoints.forEachIndexed { idx, point ->
          Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Box(
              modifier =
                Modifier.size(22.dp)
                  .clip(RoundedCornerShape(6.dp))
                  .background(StatusDoneBg),
              contentAlignment = Alignment.Center,
            ) {
              Text(
                text = "${idx + 1}",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = StatusDoneText,
              )
            }
            Text(
              text = point,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurface,
              modifier = Modifier.weight(1f),
            )
          }
        }
      }
    }

    // Key Definitions
    SectionCard(
      icon = Icons.Rounded.Bookmark,
      title = strings.definitionsTitle,
      accent = LedgerIndigo,
      containerBg = LedgerIndigoContainer,
    ) {
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        data.definitions.forEach { def ->
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.padding(12.dp),
              verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
              Text(
                text = def.term,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = LedgerIndigo,
              )
              Text(
                text = def.meaning,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
              )
            }
          }
        }
      }
    }

    // Warm Tutor Encouragement note
    Surface(
      shape = RoundedCornerShape(14.dp),
      color = AcademicTealContainer.copy(alpha = 0.55f),
      modifier = Modifier.fillMaxWidth(),
    ) {
      Text(
        text = data.encouragement,
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = FontWeight.Medium,
        color = Color(0xFF063737),
        modifier = Modifier.padding(14.dp),
      )
    }
  }
}

@Composable
private fun SectionCard(
  icon: ImageVector,
  title: String,
  accent: Color,
  containerBg: Color,
  content: @Composable () -> Unit,
) {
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
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Box(
          modifier =
            Modifier.size(32.dp)
              .clip(RoundedCornerShape(9.dp))
              .background(containerBg),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = icon,
            contentDescription = null,
            tint = accent,
            modifier = Modifier.size(18.dp),
          )
        }
        Text(
          text = title,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
          color = accent,
        )
      }
      content()
    }
  }
}
