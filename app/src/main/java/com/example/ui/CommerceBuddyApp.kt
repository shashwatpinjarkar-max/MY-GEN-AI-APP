package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Balance
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Balance
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.model.AppLanguage
import com.example.data.model.AppStrings
import com.example.data.model.StudyTab
import com.example.data.model.stringsFor
import com.example.ui.components.TopLanguageBar
import com.example.ui.screens.AnswerFormatterScreen
import com.example.ui.screens.ExplainerScreen
import com.example.ui.screens.ExplorerScreen
import com.example.ui.screens.JournalCoachScreen
import com.example.ui.screens.QuizFlashcardsScreen
import com.example.ui.theme.AcademicTeal
import com.example.ui.theme.AcademicTealContainer
import com.example.ui.theme.HscCommerceTheme
import com.example.ui.theme.OnAcademicTealContainer
import com.example.ui.viewmodel.StudyViewModel

private data class NavDestination(
  val tab: StudyTab,
  val label: String,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
)

@Composable
fun CommerceBuddyApp(viewModel: StudyViewModel = viewModel()) {
  val state by viewModel.uiState.collectAsStateWithLifecycle()
  val strings = stringsFor(state.language)
  val useDevanagari = state.language != AppLanguage.ENGLISH

  // Allow hardware/gesture Back on secondary tabs to return to Chapters Explorer
  BackHandler(enabled = state.selectedTab != StudyTab.EXPLORER) {
    viewModel.selectTab(StudyTab.EXPLORER)
  }

  HscCommerceTheme(darkTheme = false, useDevanagariPrimary = useDevanagari) {
    val destinations =
      listOf(
        NavDestination(StudyTab.EXPLORER, strings.tabExplorer, Icons.Rounded.MenuBook, Icons.Outlined.MenuBook),
        NavDestination(StudyTab.EXPLAINER, strings.tabExplainer, Icons.Rounded.AutoAwesome, Icons.Outlined.AutoAwesome),
        NavDestination(StudyTab.JOURNAL, strings.tabJournal, Icons.Rounded.Balance, Icons.Outlined.Balance),
        NavDestination(StudyTab.QUIZ, strings.tabQuiz, Icons.Rounded.Quiz, Icons.Outlined.Quiz),
        NavDestination(StudyTab.FORMATTER, strings.tabFormatter, Icons.Rounded.Description, Icons.Outlined.Description),
      )

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
      val useNavRail = maxWidth >= 600.dp

      Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.navigationBars,
        topBar = {
          TopLanguageBar(
            strings = strings,
            language = state.language,
            bilingualMode = state.bilingualMode,
            onSelectLanguage = viewModel::selectLanguage,
            onToggleBilingual = viewModel::toggleBilingualMode,
          )
        },
        bottomBar = {
          if (!useNavRail) {
            NavigationBar(
              containerColor = MaterialTheme.colorScheme.surface,
              tonalElevation = 2.dp,
            ) {
              destinations.forEach { dest ->
                val selected = state.selectedTab == dest.tab
                NavigationBarItem(
                  selected = selected,
                  onClick = { viewModel.selectTab(dest.tab) },
                  icon = {
                    Icon(
                      imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                      contentDescription = dest.label,
                    )
                  },
                  label = {
                    Text(
                      text = dest.label,
                      maxLines = 1,
                      overflow = TextOverflow.Ellipsis,
                    )
                  },
                  colors =
                    NavigationBarItemDefaults.colors(
                      selectedIconColor = OnAcademicTealContainer,
                      selectedTextColor = AcademicTeal,
                      indicatorColor = AcademicTealContainer,
                    ),
                  modifier = Modifier.testTag("nav_tab_${dest.tab.route}"),
                )
              }
            }
          }
        },
      ) { innerPadding ->
        Row(
          modifier = Modifier.fillMaxSize().padding(innerPadding)
        ) {
          if (useNavRail) {
            NavigationRail(
              containerColor = MaterialTheme.colorScheme.surface,
              modifier = Modifier.fillMaxHeight(),
            ) {
              destinations.forEach { dest ->
                val selected = state.selectedTab == dest.tab
                NavigationRailItem(
                  selected = selected,
                  onClick = { viewModel.selectTab(dest.tab) },
                  icon = {
                    Icon(
                      imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                      contentDescription = dest.label,
                    )
                  },
                  label = { Text(dest.label, maxLines = 1) },
                  modifier = Modifier.testTag("rail_tab_${dest.tab.route}"),
                )
              }
            }
          }

          Box(
            modifier = Modifier.weight(1f).fillMaxHeight(),
            contentAlignment = Alignment.TopCenter,
          ) {
            ActiveScreenContent(
              tab = state.selectedTab,
              strings = strings,
              viewModel = viewModel,
              modifier = Modifier.widthIn(max = 760.dp).fillMaxSize(),
            )
          }
        }
      }
    }
  }
}

@Composable
private fun ActiveScreenContent(
  tab: StudyTab,
  strings: AppStrings,
  viewModel: StudyViewModel,
  modifier: Modifier = Modifier,
) {
  val state by viewModel.uiState.collectAsStateWithLifecycle()
  Crossfade(targetState = tab, label = "screenTab", modifier = modifier) { currentTab ->
    when (currentTab) {
      StudyTab.EXPLORER ->
        ExplorerScreen(
          state = state,
          strings = strings,
          onSelectElective = viewModel::selectElective,
          onSelectSubjectFilter = viewModel::selectSubjectFilter,
          onToggleChapter = viewModel::toggleChapterExpanded,
          onUpdateStatus = viewModel::updateChapterStatus,
          onOpenExplainer = viewModel::openChapterInExplainer,
          onOpenQuiz = viewModel::openChapterInQuiz,
          onOpenFormatter = viewModel::openChapterInFormatter,
          onOpenJournal = viewModel::openChapterInJournal,
        )

      StudyTab.EXPLAINER ->
        ExplainerScreen(
          state = state,
          strings = strings,
          onInputChange = viewModel::updateExplainerInput,
          onExplain = viewModel::runExplainer,
        )

      StudyTab.JOURNAL ->
        JournalCoachScreen(
          state = state,
          strings = strings,
          onInputChange = viewModel::updateJournalInput,
          onAnalyze = viewModel::analyzeJournal,
        )

      StudyTab.QUIZ ->
        QuizFlashcardsScreen(
          state = state,
          strings = strings,
          onSelectChapter = viewModel::selectQuizChapter,
          onSelectMode = viewModel::selectQuizMode,
          onAnswerMcq = viewModel::answerMcq,
          onAnswerTf = viewModel::answerTrueFalse,
          onResetAnswers = viewModel::resetQuizAnswers,
          onFlipCard = viewModel::flipFlashcard,
          onStepCard = viewModel::stepFlashcard,
          onReload = viewModel::loadQuizForChapter,
        )

      StudyTab.FORMATTER ->
        AnswerFormatterScreen(
          state = state,
          strings = strings,
          onInputChange = viewModel::updateFormatterInput,
          onFormat = viewModel::formatNotes,
        )
    }
  }
}
