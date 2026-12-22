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
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.Balance
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.TableChart
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.SampleExplainerContent
import com.example.data.model.AccountAnalysis
import com.example.data.model.AppStrings
import com.example.data.model.JournalBreakdown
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

@Composable
fun JournalCoachScreen(
  state: StudyUiState,
  strings: AppStrings,
  onInputChange: (String) -> Unit,
  onAnalyze: (String?) -> Unit,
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
          text = strings.journalHeading,
          style = MaterialTheme.typography.headlineSmall,
          color = MaterialTheme.colorScheme.onBackground,
        )
        Text(
          text = strings.journalSubheading,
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
            value = state.journalInput,
            onValueChange = onInputChange,
            label = { Text(strings.journalPlaceholder) },
            minLines = 2,
            maxLines = 4,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier.fillMaxWidth().testTag("journal_input"),
          )

          Text(
            text = strings.presetTransactionsLabel,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            SampleExplainerContent.presetJournalTransactions.forEachIndexed { idx, preset ->
              SuggestionChip(
                onClick = { onAnalyze(preset) },
                label = { Text(preset, maxLines = 1) },
                modifier = Modifier.testTag("journal_preset_$idx"),
              )
            }
          }

          Button(
            onClick = { onAnalyze(null) },
            modifier = Modifier.fillMaxWidth().testTag("journal_analyze_button"),
            shape = RoundedCornerShape(12.dp),
          ) {
            Icon(Icons.Rounded.Balance, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(strings.journalButton)
          }
        }
      }
    }

    when (val result = state.journalState) {
      ToolState.Idle -> Unit
      ToolState.Loading -> item { LoadingStudyCard(strings.loadingMessage) }
      is ToolState.Error ->
        item {
          ErrorRetryCard(
            message = if (result.message == "EMPTY_INPUT") strings.emptyInputError else result.message,
            retryLabel = strings.retryLabel,
            onRetry = { onAnalyze(null) },
          )
        }
      is ToolState.Malformed ->
        item {
          MalformedJsonFallbackCard(
            strings = strings,
            rawPreview = result.rawPreview,
            reason = result.reason,
            onRetry = { onAnalyze("Started business with cash ₹50,000") },
          )
        }
      is ToolState.Success -> {
        item { JournalBreakdownView(result.data, strings) }
      }
    }

    item { Spacer(modifier = Modifier.height(12.dp)) }
  }
}

@Composable
private fun JournalBreakdownView(data: JournalBreakdown, strings: AppStrings) {
  Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
    // Overview callout
    Surface(
      shape = RoundedCornerShape(16.dp),
      color = AcademicTealContainer.copy(alpha = 0.65f),
      modifier = Modifier.fillMaxWidth(),
    ) {
      Text(
        text = data.overview,
        style = MaterialTheme.typography.bodyMedium,
        color = Color(0xFF063737),
        modifier = Modifier.padding(14.dp),
      )
    }

    // Accounts Affected & Golden Rules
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
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Box(
            modifier =
              Modifier.size(32.dp)
                .clip(RoundedCornerShape(9.dp))
                .background(SaffronContainer),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              Icons.Rounded.AccountBalance,
              contentDescription = null,
              tint = SaffronOchre,
              modifier = Modifier.size(18.dp),
            )
          }
          Text(
            text = strings.accountsAffectedTitle,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = SaffronOchre,
          )
        }

        data.accountsAffected.forEach { acc -> AccountAnalysisCard(acc, strings) }
      }
    }

    // Ruled HSC Journal Entry Table
    Surface(
      shape = RoundedCornerShape(18.dp),
      color = MaterialTheme.colorScheme.surface,
      border = BorderStroke(1.dp, LedgerIndigo.copy(alpha = 0.35f)),
      modifier = Modifier.fillMaxWidth().testTag("journal_table_card"),
    ) {
      Column(modifier = Modifier.fillMaxWidth()) {
        Row(
          modifier =
            Modifier.fillMaxWidth()
              .background(LedgerIndigoContainer)
              .padding(horizontal = 14.dp, vertical = 10.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Icon(
            Icons.Rounded.TableChart,
            contentDescription = null,
            tint = LedgerIndigo,
            modifier = Modifier.size(18.dp),
          )
          Text(
            text = strings.journalTableTitle,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = LedgerIndigo,
          )
        }

        // Column headers
        Row(
          modifier =
            Modifier.fillMaxWidth()
              .background(MaterialTheme.colorScheme.surfaceVariant)
              .padding(horizontal = 10.dp, vertical = 8.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = strings.colDate,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(0.95f),
          )
          Text(
            text = strings.colParticulars,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(2.4f),
          )
          Text(
            text = strings.colLf,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.weight(0.55f),
          )
          Text(
            text = strings.colDebit,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.End,
            color = AcademicTeal,
            modifier = Modifier.weight(1.1f),
          )
          Text(
            text = strings.colCredit,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.End,
            color = LedgerIndigo,
            modifier = Modifier.weight(1.1f),
          )
        }
        HorizontalDivider(color = MaterialTheme.colorScheme.outline)

        // Entry rows
        data.journalRows.forEach { row ->
          Row(
            modifier =
              Modifier.fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = row.date,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.weight(0.95f),
            )
            Text(
              text = if (row.isCreditLine) "    ${row.particulars}" else row.particulars,
              style = MaterialTheme.typography.bodyMedium,
              fontWeight = if (row.isCreditLine) FontWeight.Medium else FontWeight.SemiBold,
              color = MaterialTheme.colorScheme.onSurface,
              modifier = Modifier.weight(2.4f),
            )
            Text(
              text = row.ledgerFolio,
              style = MaterialTheme.typography.bodySmall,
              textAlign = TextAlign.Center,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.weight(0.55f),
            )
            Text(
              text = row.debitAmount,
              style = MaterialTheme.typography.bodyMedium,
              fontWeight = FontWeight.Bold,
              textAlign = TextAlign.End,
              color = AcademicTeal,
              modifier = Modifier.weight(1.1f),
            )
            Text(
              text = row.creditAmount,
              style = MaterialTheme.typography.bodyMedium,
              fontWeight = FontWeight.Bold,
              textAlign = TextAlign.End,
              color = LedgerIndigo,
              modifier = Modifier.weight(1.1f),
            )
          }
          HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        }

        // Narration row
        Row(
          modifier =
            Modifier.fillMaxWidth()
              .background(Color(0xFFFAF7F1))
              .padding(horizontal = 12.dp, vertical = 10.dp),
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Text(
            text = strings.narrationPrefix,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Text(
            text = data.narration,
            style = MaterialTheme.typography.bodySmall,
            fontStyle = FontStyle.Italic,
            color = MaterialTheme.colorScheme.onSurface,
          )
        }
      }
    }

    // Ledger Posting Tip
    Surface(
      shape = RoundedCornerShape(16.dp),
      color = StatusDoneBg.copy(alpha = 0.72f),
      border = BorderStroke(1.dp, StatusDoneText.copy(alpha = 0.25f)),
      modifier = Modifier.fillMaxWidth(),
    ) {
      Row(
        modifier = Modifier.padding(14.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.Top,
      ) {
        Icon(
          Icons.Rounded.Lightbulb,
          contentDescription = null,
          tint = StatusDoneText,
          modifier = Modifier.size(18.dp).padding(top = 2.dp),
        )
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
          Text(
            text = strings.ledgerTipTitle,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = StatusDoneText,
          )
          Text(
            text = data.ledgerTip,
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFF15472E),
          )
        }
      }
    }
  }
}

@Composable
private fun AccountAnalysisCard(acc: AccountAnalysis, strings: AppStrings) {
  val isDebit = acc.effect.equals("Debit", ignoreCase = true)
  val badgeBg = if (isDebit) AcademicTealContainer else LedgerIndigoContainer
  val badgeFg = if (isDebit) AcademicTeal else LedgerIndigo

  Surface(
    shape = RoundedCornerShape(14.dp),
    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(
      modifier = Modifier.padding(12.dp),
      verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = acc.accountName,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
          )
          Text(
            text = "${acc.accountType} · ${acc.natureHint}",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
        Box(
          modifier =
            Modifier.clip(RoundedCornerShape(8.dp))
              .background(badgeBg)
              .padding(horizontal = 10.dp, vertical = 4.dp),
        ) {
          Text(
            text = if (isDebit) "Dr." else "Cr.",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = badgeFg,
          )
        }
      }
      Text(
        text = "${strings.goldenRuleLabel}: ${acc.goldenRuleApplied}",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurface,
      )
    }
  }
}
