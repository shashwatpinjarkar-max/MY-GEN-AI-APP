package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.AppLanguage
import com.example.data.model.AppStrings
import com.example.ui.theme.AcademicTeal
import com.example.ui.theme.AcademicTealContainer
import com.example.ui.theme.OnAcademicTealContainer
import com.example.ui.theme.SaffronContainer
import com.example.ui.theme.SaffronOchre

@Composable
fun TopLanguageBar(
  strings: AppStrings,
  language: AppLanguage,
  bilingualMode: Boolean,
  onSelectLanguage: (AppLanguage) -> Unit,
  onToggleBilingual: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    color = MaterialTheme.colorScheme.surface,
    tonalElevation = 1.dp,
    modifier = modifier.fillMaxWidth(),
  ) {
    Column(modifier = Modifier.fillMaxWidth().statusBarsPadding()) {
      // Top identity + Bilingual Mode toggle row
      Row(
        modifier =
          Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.weight(1f),
        ) {
          Box(
            modifier =
              Modifier.size(36.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(AcademicTeal),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.Rounded.AutoStories,
              contentDescription = strings.appName,
              tint = Color(0xFFFAF8F3),
              modifier = Modifier.size(20.dp),
            )
          }
          Spacer(modifier = Modifier.width(10.dp))
          Column {
            Text(
              text = strings.appName,
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.onSurface,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
            Text(
              text = strings.boardSubtitle,
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 1,
            )
          }
        }

        val activeBg by
          animateColorAsState(
            targetValue = if (bilingualMode) SaffronContainer else MaterialTheme.colorScheme.surfaceVariant,
            label = "bilingualBg",
          )
        val activeBorder by
          animateColorAsState(
            targetValue = if (bilingualMode) SaffronOchre else MaterialTheme.colorScheme.outlineVariant,
            label = "bilingualBorder",
          )
        val activeText by
          animateColorAsState(
            targetValue = if (bilingualMode) Color(0xFF5A3400) else MaterialTheme.colorScheme.onSurfaceVariant,
            label = "bilingualText",
          )

        Surface(
          onClick = onToggleBilingual,
          shape = RoundedCornerShape(999.dp),
          color = activeBg,
          border = BorderStroke(1.dp, activeBorder),
          modifier =
            Modifier.minimumInteractiveComponentSize()
              .testTag("bilingual_mode_toggle"),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
          ) {
            Icon(
              imageVector = if (bilingualMode) Icons.Rounded.Check else Icons.Rounded.Translate,
              contentDescription = strings.bilingualHint,
              tint = activeText,
              modifier = Modifier.size(16.dp),
            )
            Text(
              text = strings.bilingualMode,
              style = MaterialTheme.typography.labelMedium,
              fontWeight = FontWeight.SemiBold,
              color = activeText,
              maxLines = 1,
            )
          }
        }
      }

      // Persistent English | हिन्दी | मराठी switcher row
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, bottom = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Surface(
          shape = RoundedCornerShape(14.dp),
          color = MaterialTheme.colorScheme.surfaceVariant,
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
          modifier = Modifier.weight(1f),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            AppLanguage.entries.forEach { lang ->
              val selected = lang == language
              val pillBg by
                animateColorAsState(
                  targetValue = if (selected) AcademicTeal else Color.Transparent,
                  label = "langBg",
                )
              val pillText by
                animateColorAsState(
                  targetValue = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                  label = "langText",
                )
              Box(
                modifier =
                  Modifier.weight(1f)
                    .minimumInteractiveComponentSize()
                    .clip(RoundedCornerShape(10.dp))
                    .background(pillBg)
                    .clickable(role = Role.Tab) { onSelectLanguage(lang) }
                    .testTag("lang_switch_${lang.code}"),
                contentAlignment = Alignment.Center,
              ) {
                Text(
                  text = lang.nativeLabel,
                  style = MaterialTheme.typography.labelLarge,
                  fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                  color = pillText,
                  maxLines = 1,
                  modifier = Modifier.padding(vertical = 8.dp),
                )
              }
            }
          }
        }
      }

      if (bilingualMode && language != AppLanguage.ENGLISH) {
        Row(
          modifier =
            Modifier.fillMaxWidth()
              .background(AcademicTealContainer.copy(alpha = 0.45f))
              .padding(horizontal = 16.dp, vertical = 5.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Box(
            modifier =
              Modifier.size(6.dp).clip(CircleShape).background(AcademicTeal)
          )
          Text(
            text = strings.bilingualHint,
            style = MaterialTheme.typography.labelSmall,
            color = OnAcademicTealContainer,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
      }

      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
    }
  }
}
