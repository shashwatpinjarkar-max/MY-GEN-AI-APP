package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Balance
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.SyllabusData
import com.example.data.model.AppLanguage
import com.example.data.model.AppStrings
import com.example.data.model.ChapterInfo
import com.example.data.model.ChapterStatus
import com.example.data.model.ElectiveSubject
import com.example.data.model.SubjectId
import com.example.ui.components.SubjectBadge
import com.example.ui.components.colorsForSubject
import com.example.ui.components.statusColors
import com.example.ui.components.statusLabel
import com.example.ui.theme.AcademicTeal
import com.example.ui.theme.AcademicTealContainer
import com.example.ui.theme.OnAcademicTealContainer
import com.example.ui.viewmodel.StudyUiState

@Composable
fun ExplorerScreen(
  state: StudyUiState,
  strings: AppStrings,
  onSelectElective: (ElectiveSubject) -> Unit,
  onSelectSubjectFilter: (SubjectId?) -> Unit,
  onToggleChapter: (String) -> Unit,
  onUpdateStatus: (String, ChapterStatus) -> Unit,
  onOpenExplainer: (ChapterInfo) -> Unit,
  onOpenQuiz: (ChapterInfo) -> Unit,
  onOpenFormatter: (ChapterInfo) -> Unit,
  onOpenJournal: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val activeElectiveId =
    if (state.electiveSubject == ElectiveSubject.SP) SubjectId.SP else SubjectId.MATHS

  val visibleSubjects =
    remember(activeElectiveId) {
      SyllabusData.subjects.filter {
        it.id != SubjectId.SP && it.id != SubjectId.MATHS || it.id == activeElectiveId
      }
    }

  val allActiveChapters =
    remember(activeElectiveId) {
      SyllabusData.chapters.filter {
        it.subjectId != SubjectId.SP && it.subjectId != SubjectId.MATHS ||
          it.subjectId == activeElectiveId
      }
    }

  val filteredChapters =
    remember(allActiveChapters, state.selectedSubjectFilter) {
      if (state.selectedSubjectFilter == null) allActiveChapters
      else allActiveChapters.filter { it.subjectId == state.selectedSubjectFilter }
    }

  val doneCount =
    allActiveChapters.count { state.chapterStatuses[it.id] == ChapterStatus.DONE }
  val revisingCount =
    allActiveChapters.count { state.chapterStatuses[it.id] == ChapterStatus.REVISING }
  val progressFraction =
    if (allActiveChapters.isEmpty()) 0f else doneCount.toFloat() / allActiveChapters.size.toFloat()

  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    // Editorial Hero Banner blended seamlessly with generated illustration
    item {
      Surface(
        shape = RoundedCornerShape(22.dp),
        color = Color(0xFFF6F1E6),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth().height(168.dp),
      ) {
        Box(modifier = Modifier.fillMaxSize()) {
          Image(
            painter = painterResource(id = R.drawable.img_study_hero_1797959278604),
            contentDescription = strings.heroTitle,
            contentScale = ContentScale.Crop,
            alignment = Alignment.CenterEnd,
            modifier = Modifier.fillMaxSize(),
          )
          Box(
            modifier =
              Modifier.fillMaxSize()
                .background(
                  Brush.horizontalGradient(
                    0.0f to Color(0xFFF8F4EC),
                    0.46f to Color(0xFFF8F4EC),
                    0.74f to Color(0x99F8F4EC),
                    1.0f to Color.Transparent,
                  )
                )
          )
          Column(
            modifier =
              Modifier.fillMaxWidth(0.68f)
                .fillMaxHeight()
                .padding(18.dp),
            verticalArrangement = Arrangement.SpaceBetween,
          ) {
            Surface(
              color = AcademicTealContainer,
              shape = RoundedCornerShape(999.dp),
            ) {
              Text(
                text = strings.heroGreeting,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = OnAcademicTealContainer,
                maxLines = 1,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
              )
            }
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
              Text(
                text = strings.heroTitle,
                style = MaterialTheme.typography.titleLarge,
                color = Color(0xFF1A2626),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
              )
              Text(
                text = strings.heroSubtitle,
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF475454),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
              )
            }
          }
        }
      }
    }

    // Overall Progress Card
    item {
      Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth().testTag("progress_summary_card"),
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = strings.overallProgress,
              style = MaterialTheme.typography.titleSmall,
              fontWeight = FontWeight.SemiBold,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
              text = strings.chaptersDoneFormat.format(doneCount, allActiveChapters.size),
              style = MaterialTheme.typography.labelMedium,
              fontWeight = FontWeight.Bold,
              color = AcademicTeal,
            )
          }
          LinearProgressIndicator(
            progress = { progressFraction },
            modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(99.dp)),
            color = AcademicTeal,
            trackColor = AcademicTealContainer,
            strokeCap = StrokeCap.Round,
          )
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
              MiniCountPill(
                label = "${strings.statusRevising}: $revisingCount",
                status = ChapterStatus.REVISING,
              )
              MiniCountPill(
                label = "${strings.statusDone}: $doneCount",
                status = ChapterStatus.DONE,
              )
            }
          }
        }
      }
    }

    // Elective Toggle: SP vs Maths & Statistics
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Text(
          text = strings.electiveLabel,
          style = MaterialTheme.typography.labelLarge,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          FilterChip(
            selected = state.electiveSubject == ElectiveSubject.SP,
            onClick = { onSelectElective(ElectiveSubject.SP) },
            label = { Text("SP") },
            modifier = Modifier.testTag("elective_sp_chip"),
            colors =
              FilterChipDefaults.filterChipColors(
                selectedContainerColor = AcademicTealContainer,
                selectedLabelColor = OnAcademicTealContainer,
              ),
          )
          FilterChip(
            selected = state.electiveSubject == ElectiveSubject.MATHS,
            onClick = { onSelectElective(ElectiveSubject.MATHS) },
            label = { Text("Maths & Stats") },
            modifier = Modifier.testTag("elective_maths_chip"),
            colors =
              FilterChipDefaults.filterChipColors(
                selectedContainerColor = AcademicTealContainer,
                selectedLabelColor = OnAcademicTealContainer,
              ),
          )
        }
      }
    }

    // Subject Filter Chips Row
    item {
      Row(
        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        FilterChip(
          selected = state.selectedSubjectFilter == null,
          onClick = { onSelectSubjectFilter(null) },
          label = { Text(strings.allSubjects) },
          modifier = Modifier.testTag("filter_subject_all"),
          colors =
            FilterChipDefaults.filterChipColors(
              selectedContainerColor = AcademicTeal,
              selectedLabelColor = Color.White,
            ),
        )
        visibleSubjects.forEach { subject ->
          val selected = state.selectedSubjectFilter == subject.id
          FilterChip(
            selected = selected,
            onClick = {
              onSelectSubjectFilter(if (selected) null else subject.id)
            },
            label = { Text(subject.shortLabel) },
            modifier = Modifier.testTag("filter_subject_${subject.id.code.lowercase()}"),
            colors =
              FilterChipDefaults.filterChipColors(
                selectedContainerColor = colorsForSubject(subject.id).accent,
                selectedLabelColor = Color.White,
              ),
          )
        }
      }
    }

    // Chapter Cards
    items(filteredChapters, key = { it.id }) { chapter ->
      val status = state.chapterStatuses[chapter.id] ?: ChapterStatus.NOT_STARTED
      val isExpanded = state.expandedChapterId == chapter.id
      ChapterCard(
        chapter = chapter,
        status = status,
        isExpanded = isExpanded,
        language = state.language,
        bilingual = state.bilingualMode,
        strings = strings,
        onToggleExpand = { onToggleChapter(chapter.id) },
        onUpdateStatus = { newStatus -> onUpdateStatus(chapter.id, newStatus) },
        onOpenExplainer = { onOpenExplainer(chapter) },
        onOpenQuiz = { onOpenQuiz(chapter) },
        onOpenFormatter = { onOpenFormatter(chapter) },
        onOpenJournal = onOpenJournal,
      )
    }

    item { Spacer(modifier = Modifier.height(12.dp)) }
  }
}

@Composable
private fun MiniCountPill(label: String, status: ChapterStatus) {
  val (fg, bg) = statusColors(status)
  Box(
    modifier =
      Modifier.clip(RoundedCornerShape(999.dp))
        .background(bg)
        .padding(horizontal = 10.dp, vertical = 4.dp)
  ) {
    Text(
      text = label,
      style = MaterialTheme.typography.labelSmall,
      fontWeight = FontWeight.SemiBold,
      color = fg,
    )
  }
}

@Composable
private fun ChapterCard(
  chapter: ChapterInfo,
  status: ChapterStatus,
  isExpanded: Boolean,
  language: AppLanguage,
  bilingual: Boolean,
  strings: AppStrings,
  onToggleExpand: () -> Unit,
  onUpdateStatus: (ChapterStatus) -> Unit,
  onOpenExplainer: () -> Unit,
  onOpenQuiz: () -> Unit,
  onOpenFormatter: () -> Unit,
  onOpenJournal: () -> Unit,
) {
  val (statusFg, statusBg) = statusColors(status)
  val subjectColors = colorsForSubject(chapter.subjectId)

  Surface(
    shape = RoundedCornerShape(18.dp),
    color = MaterialTheme.colorScheme.surface,
    border =
      BorderStroke(
        width = 1.dp,
        color = if (isExpanded) subjectColors.accent.copy(alpha = 0.45f) else MaterialTheme.colorScheme.outlineVariant,
      ),
    modifier = Modifier.fillMaxWidth().testTag("chapter_card_${chapter.id}"),
  ) {
    Column(modifier = Modifier.fillMaxWidth()) {
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .clickable { onToggleExpand() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Box(
          modifier =
            Modifier.size(40.dp)
              .clip(RoundedCornerShape(12.dp))
              .background(subjectColors.container),
          contentAlignment = Alignment.Center,
        ) {
          Text(
            text = "${chapter.chapterNumber}",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = subjectColors.accent,
          )
        }

        Column(
          modifier = Modifier.weight(1f),
          verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            SubjectBadge(subjectId = chapter.subjectId, label = chapter.subjectId.code)
            Box(
              modifier =
                Modifier.clip(RoundedCornerShape(6.dp))
                  .background(statusBg)
                  .padding(horizontal = 7.dp, vertical = 3.dp)
            ) {
              Text(
                text = statusLabel(status, strings),
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                color = statusFg,
                maxLines = 1,
              )
            }
          }
          Text(
            text = chapter.title.resolve(language, bilingual),
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface,
          )
        }

        Icon(
          imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }

      AnimatedVisibility(visible = isExpanded) {
        Column(
          modifier =
            Modifier.fillMaxWidth()
              .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
              .padding(horizontal = 16.dp, vertical = 14.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
              text = "${strings.keyTopicsLabel} · ${chapter.weightageHint}",
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
              color = subjectColors.accent,
            )
            Text(
              text = chapter.keyTopics.resolve(language, bilingual),
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }

          // Progress status selector pills
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            ChapterStatus.entries.forEach { option ->
              val isSelected = option == status
              val (fg, bg) = statusColors(option)
              val icon =
                when (option) {
                  ChapterStatus.NOT_STARTED -> Icons.Rounded.RadioButtonUnchecked
                  ChapterStatus.REVISING -> Icons.Rounded.Schedule
                  ChapterStatus.DONE -> Icons.Rounded.CheckCircle
                }
              Surface(
                onClick = { onUpdateStatus(option) },
                shape = RoundedCornerShape(10.dp),
                color = if (isSelected) bg else MaterialTheme.colorScheme.surface,
                border =
                  BorderStroke(
                    width = if (isSelected) 1.5.dp else 1.dp,
                    color = if (isSelected) fg else MaterialTheme.colorScheme.outlineVariant,
                  ),
                modifier =
                  Modifier.weight(1f)
                    .minimumInteractiveComponentSize()
                    .testTag("status_${chapter.id}_${option.key}"),
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 6.dp, vertical = 8.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.Center,
                ) {
                  Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (isSelected) fg else MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(14.dp),
                  )
                  Spacer(modifier = Modifier.width(4.dp))
                  Text(
                    text = statusLabel(option, strings),
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                    color = if (isSelected) fg else MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                  )
                }
              }
            }
          }

          // Quick jump buttons into AI study tools
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            FilledTonalButton(
              onClick = onOpenExplainer,
              contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
              colors =
                ButtonDefaults.filledTonalButtonColors(
                  containerColor = AcademicTealContainer,
                  contentColor = OnAcademicTealContainer,
                ),
              modifier = Modifier.weight(1f).testTag("open_explainer_${chapter.id}"),
            ) {
              Icon(Icons.Rounded.AutoAwesome, null, modifier = Modifier.size(16.dp))
              Spacer(Modifier.width(4.dp))
              Text(strings.openExplainer, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }

            if (chapter.subjectId == SubjectId.BK) {
              FilledTonalButton(
                onClick = onOpenJournal,
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                modifier = Modifier.weight(1f).testTag("open_journal_${chapter.id}"),
              ) {
                Icon(Icons.Rounded.Balance, null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text(strings.openJournal, maxLines = 1, overflow = TextOverflow.Ellipsis)
              }
            } else {
              FilledTonalButton(
                onClick = onOpenFormatter,
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                modifier = Modifier.weight(1f).testTag("open_formatter_${chapter.id}"),
              ) {
                Icon(Icons.Rounded.Description, null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text(strings.openFormatter, maxLines = 1, overflow = TextOverflow.Ellipsis)
              }
            }

            FilledTonalButton(
              onClick = onOpenQuiz,
              contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
              modifier = Modifier.weight(1f).testTag("open_quiz_${chapter.id}"),
            ) {
              Icon(Icons.Rounded.Quiz, null, modifier = Modifier.size(16.dp))
              Spacer(Modifier.width(4.dp))
              Text(strings.openQuiz, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
          }
        }
      }
    }
  }
}
