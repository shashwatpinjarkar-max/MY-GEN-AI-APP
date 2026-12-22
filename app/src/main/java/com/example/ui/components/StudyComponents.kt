package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.AppStrings
import com.example.data.model.ChapterStatus
import com.example.data.model.SubjectId
import com.example.ui.theme.SaffronContainer
import com.example.ui.theme.SaffronOchre
import com.example.ui.theme.StatusDoneBg
import com.example.ui.theme.StatusDoneText
import com.example.ui.theme.StatusRevisingBg
import com.example.ui.theme.StatusRevisingText
import com.example.ui.theme.StatusTodoBg
import com.example.ui.theme.StatusTodoText
import com.example.ui.theme.StudyError
import com.example.ui.theme.StudyErrorContainer
import com.example.ui.theme.SubjectBkAccent
import com.example.ui.theme.SubjectBkBg
import com.example.ui.theme.SubjectEconAccent
import com.example.ui.theme.SubjectEconBg
import com.example.ui.theme.SubjectEngAccent
import com.example.ui.theme.SubjectEngBg
import com.example.ui.theme.SubjectMathsAccent
import com.example.ui.theme.SubjectMathsBg
import com.example.ui.theme.SubjectOcmAccent
import com.example.ui.theme.SubjectOcmBg
import com.example.ui.theme.SubjectSpAccent
import com.example.ui.theme.SubjectSpBg

data class SubjectColors(val accent: Color, val container: Color)

fun colorsForSubject(subjectId: SubjectId): SubjectColors =
  when (subjectId) {
    SubjectId.BK -> SubjectColors(SubjectBkAccent, SubjectBkBg)
    SubjectId.ECON -> SubjectColors(SubjectEconAccent, SubjectEconBg)
    SubjectId.OCM -> SubjectColors(SubjectOcmAccent, SubjectOcmBg)
    SubjectId.SP -> SubjectColors(SubjectSpAccent, SubjectSpBg)
    SubjectId.MATHS -> SubjectColors(SubjectMathsAccent, SubjectMathsBg)
    SubjectId.ENG -> SubjectColors(SubjectEngAccent, SubjectEngBg)
  }

fun statusLabel(status: ChapterStatus, strings: AppStrings): String =
  when (status) {
    ChapterStatus.NOT_STARTED -> strings.statusNotStarted
    ChapterStatus.REVISING -> strings.statusRevising
    ChapterStatus.DONE -> strings.statusDone
  }

fun statusColors(status: ChapterStatus): Pair<Color, Color> =
  when (status) {
    ChapterStatus.NOT_STARTED -> StatusTodoText to StatusTodoBg
    ChapterStatus.REVISING -> StatusRevisingText to StatusRevisingBg
    ChapterStatus.DONE -> StatusDoneText to StatusDoneBg
  }

@Composable
fun AiSampleNoticeBanner(strings: AppStrings, modifier: Modifier = Modifier) {
  Surface(
    color = SaffronContainer.copy(alpha = 0.72f),
    shape = RoundedCornerShape(14.dp),
    border = BorderStroke(1.dp, SaffronOchre.copy(alpha = 0.35f)),
    modifier = modifier.fillMaxWidth().testTag("ai_sample_notice_banner"),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
      verticalAlignment = Alignment.Top,
      horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Icon(
        imageVector = Icons.Rounded.AutoAwesome,
        contentDescription = strings.aiSampleBannerTitle,
        tint = SaffronOchre,
        modifier = Modifier.size(18.dp).padding(top = 2.dp),
      )
      Column {
        Text(
          text = strings.aiSampleBannerTitle,
          style = MaterialTheme.typography.labelMedium,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF4A2B00),
        )
        Text(
          text = strings.aiSampleBannerBody,
          style = MaterialTheme.typography.bodySmall,
          color = Color(0xFF5C3806),
        )
      }
    }
  }
}

@Composable
fun SubjectBadge(subjectId: SubjectId, label: String, modifier: Modifier = Modifier) {
  val colors = colorsForSubject(subjectId)
  Box(
    modifier =
      modifier
        .clip(RoundedCornerShape(8.dp))
        .background(colors.container)
        .padding(horizontal = 8.dp, vertical = 4.dp),
    contentAlignment = Alignment.Center,
  ) {
    Text(
      text = label,
      style = MaterialTheme.typography.labelSmall,
      fontWeight = FontWeight.Bold,
      color = colors.accent,
      maxLines = 1,
    )
  }
}

@Composable
fun LoadingStudyCard(message: String, modifier: Modifier = Modifier) {
  Surface(
    shape = RoundedCornerShape(18.dp),
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    modifier = modifier.fillMaxWidth().testTag("loading_card"),
  ) {
    Row(
      modifier = Modifier.padding(24.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      CircularProgressIndicator(
        color = MaterialTheme.colorScheme.primary,
        strokeWidth = 3.dp,
        modifier = Modifier.size(28.dp),
      )
      Text(
        text = message,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}

@Composable
fun ErrorRetryCard(
  message: String,
  retryLabel: String,
  onRetry: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    shape = RoundedCornerShape(18.dp),
    color = StudyErrorContainer,
    border = BorderStroke(1.dp, StudyError.copy(alpha = 0.35f)),
    modifier = modifier.fillMaxWidth().testTag("error_retry_card"),
  ) {
    Column(
      modifier = Modifier.padding(18.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Icon(
          imageVector = Icons.Rounded.ErrorOutline,
          contentDescription = null,
          tint = StudyError,
          modifier = Modifier.size(22.dp),
        )
        Text(
          text = message,
          style = MaterialTheme.typography.bodyMedium,
          color = Color(0xFF4F130F),
        )
      }
      OutlinedButton(
        onClick = onRetry,
        border = BorderStroke(1.dp, StudyError),
        modifier = Modifier.testTag("retry_button"),
      ) {
        Icon(
          imageVector = Icons.Rounded.Refresh,
          contentDescription = null,
          tint = StudyError,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(text = retryLabel, color = StudyError)
      }
    }
  }
}

@Composable
fun MalformedJsonFallbackCard(
  strings: AppStrings,
  rawPreview: String,
  reason: String,
  onRetry: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    shape = RoundedCornerShape(18.dp),
    color = SaffronContainer,
    border = BorderStroke(1.dp, SaffronOchre.copy(alpha = 0.45f)),
    modifier = modifier.fillMaxWidth().testTag("malformed_json_card"),
  ) {
    Column(
      modifier = Modifier.padding(18.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Icon(
          imageVector = Icons.Rounded.WarningAmber,
          contentDescription = null,
          tint = SaffronOchre,
          modifier = Modifier.size(22.dp),
        )
        Text(
          text = strings.malformedTitle,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF4A2B00),
        )
      }
      Text(
        text = strings.malformedBody,
        style = MaterialTheme.typography.bodySmall,
        color = Color(0xFF5C3806),
      )
      Surface(
        shape = RoundedCornerShape(10.dp),
        color = Color.White.copy(alpha = 0.75f),
      ) {
        Text(
          text = "$reason\n\n$rawPreview",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          modifier = Modifier.fillMaxWidth().padding(10.dp),
        )
      }
      Spacer(modifier = Modifier.height(2.dp))
      Button(onClick = onRetry, modifier = Modifier.testTag("malformed_retry_button")) {
        Icon(
          imageVector = Icons.Rounded.Refresh,
          contentDescription = null,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(text = strings.retryLabel)
      }
    }
  }
}
