package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.AppLanguage
import com.example.data.model.ChapterStatus
import com.example.data.model.ElectiveSubject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONObject

private val Context.studyDataStore: DataStore<Preferences> by
  preferencesDataStore(name = "hsc_commerce_prefs")

data class StoredStudyPrefs(
  val language: AppLanguage = AppLanguage.ENGLISH,
  val bilingualMode: Boolean = true,
  val electiveSubject: ElectiveSubject = ElectiveSubject.SP,
  val chapterStatuses: Map<String, ChapterStatus> = defaultStatuses(),
)

private fun defaultStatuses(): Map<String, ChapterStatus> =
  mapOf(
    "bk_1" to ChapterStatus.DONE,
    "bk_2" to ChapterStatus.REVISING,
    "econ_1" to ChapterStatus.DONE,
    "ocm_1" to ChapterStatus.REVISING,
    "sp_1" to ChapterStatus.REVISING,
  )

class StudyPreferencesRepository(private val context: Context) {
  private val keyLanguage = stringPreferencesKey("language_code")
  private val keyBilingual = booleanPreferencesKey("bilingual_mode")
  private val keyElective = stringPreferencesKey("elective_subject")
  private val keyChapterStatuses = stringPreferencesKey("chapter_statuses_json")

  val preferencesFlow: Flow<StoredStudyPrefs> =
    context.studyDataStore.data.map { prefs ->
      val lang =
        AppLanguage.entries.firstOrNull { it.code == prefs[keyLanguage] }
          ?: AppLanguage.ENGLISH
      val bilingual = prefs[keyBilingual] ?: true
      val elective =
        if (prefs[keyElective] == ElectiveSubject.MATHS.name) ElectiveSubject.MATHS
        else ElectiveSubject.SP
      val statuses = decodeStatuses(prefs[keyChapterStatuses])
      StoredStudyPrefs(
        language = lang,
        bilingualMode = bilingual,
        electiveSubject = elective,
        chapterStatuses = statuses,
      )
    }

  suspend fun setLanguage(language: AppLanguage) {
    context.studyDataStore.edit { it[keyLanguage] = language.code }
  }

  suspend fun setBilingualMode(enabled: Boolean) {
    context.studyDataStore.edit { it[keyBilingual] = enabled }
  }

  suspend fun setElectiveSubject(elective: ElectiveSubject) {
    context.studyDataStore.edit { it[keyElective] = elective.name }
  }

  suspend fun setChapterStatus(chapterId: String, status: ChapterStatus) {
    context.studyDataStore.edit { prefs ->
      val current = decodeStatuses(prefs[keyChapterStatuses]).toMutableMap()
      current[chapterId] = status
      prefs[keyChapterStatuses] = encodeStatuses(current)
    }
  }

  private fun decodeStatuses(raw: String?): Map<String, ChapterStatus> {
    if (raw.isNullOrBlank()) return defaultStatuses()
    return try {
      val json = JSONObject(raw)
      buildMap {
        val keys = json.keys()
        while (keys.hasNext()) {
          val k = keys.next()
          put(k, ChapterStatus.fromKey(json.optString(k)))
        }
      }
    } catch (_: Exception) {
      defaultStatuses()
    }
  }

  private fun encodeStatuses(statuses: Map<String, ChapterStatus>): String {
    val json = JSONObject()
    statuses.forEach { (id, status) -> json.put(id, status.key) }
    return json.toString()
  }
}
