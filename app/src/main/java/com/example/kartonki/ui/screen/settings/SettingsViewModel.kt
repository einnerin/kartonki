package com.example.kartonki.ui.screen.settings

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kartonki.data.LanguageAvailability
import com.example.kartonki.data.preferences.UserPreferencesRepository
import com.example.kartonki.data.remote.AccountDeletionRepository
import com.example.kartonki.data.remote.FirebaseAuthManager
import com.example.kartonki.data.remote.FirestoreUserRepository
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.common.api.ApiException
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

private const val TAG = "SettingsViewModel"

/** Supported native languages: code → display name */
val NATIVE_LANGUAGES: LinkedHashMap<String, String> = linkedMapOf(
    "ru" to "Русский",
    "en" to "English",
    "de" to "Deutsch",
    "fr" to "Français",
    "es" to "Español",
    "zh" to "中文",
    "ja" to "日本語",
    "ar" to "العربية",
)

private val ALL_STUDY_LANGUAGES: LinkedHashMap<String, String> = linkedMapOf(
    "en-ru" to "Английский 🇬🇧",
    "he-ru" to "Иврит 🇮🇱",
)

/** Study languages offered in Settings — only pairs enabled in [LanguageAvailability]. */
val STUDY_LANGUAGES: Map<String, String> =
    ALL_STUDY_LANGUAGES.filterKeys { LanguageAvailability.isEnabled(it) }

val CONTEXT_QUIZ_MODES: LinkedHashMap<String, String> = linkedMapOf(
    "foreign" to "На изучаемом языке",
    "native"  to "На родном языке",
    "both"    to "Оба варианта",
)

val DEFINITION_MODE_LABELS: LinkedHashMap<String, String> = CONTEXT_QUIZ_MODES

val QUIZ_TYPE_LABELS: LinkedHashMap<String, String> = linkedMapOf(
    "translation" to "Перевод (4 варианта)",
    "definition"  to "Определение",
    "fill_blank"  to "Вставка слова",
)

val PROBLEM_WORDS_SOURCE_LABELS: LinkedHashMap<String, String> = linkedMapOf(
    "both"     to "PvE + PvP вместе",
    "pve_only" to "Только PvE",
    "pvp_only" to "Только PvP",
)

val SEARCH_BACK_BEHAVIOR_LABELS: LinkedHashMap<String, String> = linkedMapOf(
    "clear"   to "Сбрасывать поиск",
    "restore" to "Восстанавливать поиск",
)

data class SettingsUiState(
    val isDarkTheme: Boolean = true,
    val username: String = "Игрок",
    val avatarChoice: String = "🎮",
    val languagePair: String = "en-ru",
    val nativeLanguage: String = "ru",
    val definitionQuizMode: String = "both",
    val enabledQuizTypes: Set<String> = setOf("translation", "definition", "fill_blank"),
    val problemWordsSource: String = "both",
    // Study settings
    val studyCorrectToCount: Int = 1,
    val showStudyCorrectToCountPicker: Boolean = false,
    // Problem words block
    val problemWordsEnabled: Boolean = true,
    val problemWordsMinEncounters: Int = 2,
    val problemWordsCorrectToLearn: Int = 1, // DEPRECATED: superseded by distinct-types mastery; kept in state only for flow back-compat
    val dismissedProblemWordCount: Int = 0,
    val showMinEncountersPicker: Boolean = false,
    val showCorrectToLearnPicker: Boolean = false, // DEPRECATED: picker removed from UI

    val isEditingName: Boolean = false,
    val nameInput: String = "",
    val showLanguagePicker: Boolean = false,
    val showStudyLanguagePicker: Boolean = false,
    val showDefinitionModePicker: Boolean = false,
    val showQuizTypesPicker: Boolean = false,
    val showProblemWordsSourcePicker: Boolean = false,
    val searchBackBehavior: String = "clear",
    val showSearchBackBehaviorPicker: Boolean = false,
    // Account
    val isSignedIn: Boolean = false,
    val isAnonymous: Boolean = true,
    val accountEmail: String = "",
    val accountDisplayName: String = "",
    val showSignOutDialog: Boolean = false,
    val signOutDone: Boolean = false,
    val isSigningIn: Boolean = false,
    val signInError: String? = null,
    // Account deletion (Google Play требует in-app delete с 2024)
    val showDeleteAccountDialog: Boolean = false,
    val isDeletingAccount: Boolean = false,
    val deleteAccountReauthRequired: Boolean = false,
    val deleteAccountError: String? = null,
    /** Сигнал UI запустить Google Sign-In для re-auth перед повторной попыткой delete. */
    val requestReauthForDelete: Boolean = false,
    // Tester mode (7 taps on app version)
    val testerModeEnabled: Boolean = false,
    // Display
    val lockPortraitOrientation: Boolean = false,
)

val AVATAR_EMOJI_OPTIONS = listOf(
    "🎮", "🃏", "👑", "🐉", "⚔️", "🏆",
    "🦊", "🦁", "🐺", "🦅", "🌟", "💎",
    "🧙", "🔮", "🎯", "🏹",
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val prefs: UserPreferencesRepository,
    private val authManager: FirebaseAuthManager,
    private val userRepository: FirestoreUserRepository,
    private val accountDeletion: AccountDeletionRepository,
    @ApplicationContext private val appContext: Context,
) : ViewModel() {

    private val WEB_CLIENT_ID = "75116979020-g8b7ug8lknrfbrid1alk9agtqd2skn78.apps.googleusercontent.com"

    /**
     * Если delete-account встретил RECENT_LOGIN_REQUIRED, мы запускаем reauth-flow:
     * Google Sign-In, после успешного возврата — повторяем deleteAccount(). Этот
     * флаг переживает между state-обновлениями и нужен только VM.
     */
    private var pendingDeleteAfterSignIn: Boolean = false

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            prefs.testerModeEnabled.collect { enabled ->
                _uiState.update { it.copy(testerModeEnabled = enabled) }
            }
        }
        viewModelScope.launch {
            prefs.lockPortraitOrientation.collect { lock ->
                _uiState.update { it.copy(lockPortraitOrientation = lock) }
            }
        }
        viewModelScope.launch {
            authManager.currentUser.collect { profile ->
                val signedInWithAccount = profile != null && profile.isAnonymous == false
                _uiState.update {
                    it.copy(
                        isSignedIn = profile != null,
                        isAnonymous = profile?.isAnonymous ?: true,
                        accountEmail = profile?.email ?: "",
                        accountDisplayName = profile?.displayName ?: "",
                        // Clear spinner as soon as auth state reflects successful sign-in,
                        // regardless of whether the sign-in Task coroutine has completed.
                        isSigningIn = if (signedInWithAccount) false else it.isSigningIn,
                    )
                }
            }
        }
        viewModelScope.launch {
            combine(
                combine(
                    prefs.isDarkTheme,
                    prefs.username,
                    prefs.avatarChoice,
                    prefs.languagePair,
                    prefs.nativeLanguage,
                    prefs.definitionQuizMode,
                ) { values ->
                    SettingsUiState(
                        isDarkTheme          = values[0] as Boolean,
                        username             = values[1] as String,
                        avatarChoice         = values[2] as String,
                        languagePair         = values[3] as String,
                        nativeLanguage       = values[4] as String,
                        definitionQuizMode   = values[5] as String,
                    )
                },
                prefs.quizTypesEnabled,
            ) { base, enabledTypes ->
                base.copy(enabledQuizTypes = enabledTypes)
            }.collect { state ->
                _uiState.update { current ->
                    state.copy(
                        isEditingName                = current.isEditingName,
                        nameInput                    = current.nameInput,
                        showLanguagePicker           = current.showLanguagePicker,
                        showStudyLanguagePicker      = current.showStudyLanguagePicker,
                        showDefinitionModePicker     = current.showDefinitionModePicker,
                        showQuizTypesPicker          = current.showQuizTypesPicker,
                        showProblemWordsSourcePicker = current.showProblemWordsSourcePicker,
                        searchBackBehavior           = current.searchBackBehavior,
                        showSearchBackBehaviorPicker = current.showSearchBackBehaviorPicker,
                        // Preserve settings loaded by separate coroutines — they must not
                        // be reset to defaults when any other preference changes
                        // (race condition with the shared prefsFlow).
                        studyCorrectToCount          = current.studyCorrectToCount,
                        showStudyCorrectToCountPicker = current.showStudyCorrectToCountPicker,
                        problemWordsSource           = current.problemWordsSource,
                        problemWordsEnabled          = current.problemWordsEnabled,
                        problemWordsMinEncounters    = current.problemWordsMinEncounters,
                        problemWordsCorrectToLearn   = current.problemWordsCorrectToLearn,
                        dismissedProblemWordCount    = current.dismissedProblemWordCount,
                        showMinEncountersPicker      = current.showMinEncountersPicker,
                        showCorrectToLearnPicker     = current.showCorrectToLearnPicker,
                        // Preserve account state set by the authManager collector above
                        isSignedIn                   = current.isSignedIn,
                        isAnonymous                  = current.isAnonymous,
                        accountEmail                 = current.accountEmail,
                        accountDisplayName           = current.accountDisplayName,
                        // Preserve flags driven by their own dedicated collectors —
                        // otherwise main combine() rebuild zeroes them.
                        testerModeEnabled            = current.testerModeEnabled,
                        lockPortraitOrientation      = current.lockPortraitOrientation,
                    )
                }
            }
        }
        // Collect problemWordsSource and problem words settings in separate coroutines
        viewModelScope.launch {
            prefs.problemWordsSource.collect { source ->
                _uiState.update { it.copy(problemWordsSource = source) }
            }
        }
        viewModelScope.launch {
            prefs.problemWordsEnabled.collect { v ->
                _uiState.update { it.copy(problemWordsEnabled = v) }
            }
        }
        viewModelScope.launch {
            prefs.problemWordsMinEncounters.collect { v ->
                _uiState.update { it.copy(problemWordsMinEncounters = v) }
            }
        }
        viewModelScope.launch {
            prefs.problemWordsCorrectToLearn.collect { v ->
                _uiState.update { it.copy(problemWordsCorrectToLearn = v) }
            }
        }
        // Refresh dismissed-word count when the problem-words block is shown.
        refreshDismissedCount()
        viewModelScope.launch {
            prefs.studyCorrectToCount.collect { v ->
                _uiState.update { it.copy(studyCorrectToCount = v) }
            }
        }
        viewModelScope.launch {
            prefs.searchBackBehavior.collect { v ->
                _uiState.update { it.copy(searchBackBehavior = v) }
            }
        }
    }

    fun onThemeToggle(isDark: Boolean) = viewModelScope.launch { prefs.setDarkTheme(isDark) }

    fun onLockPortraitToggle(lock: Boolean) = viewModelScope.launch {
        prefs.setLockPortraitOrientation(lock)
    }

    fun onShowLanguagePicker() = _uiState.update { it.copy(showLanguagePicker = true) }
    fun onDismissLanguagePicker() = _uiState.update { it.copy(showLanguagePicker = false) }
    fun onNativeLanguageSelected(code: String) = viewModelScope.launch {
        prefs.setNativeLanguage(code)
        _uiState.update { it.copy(showLanguagePicker = false) }
    }

    fun onStartEditName() = _uiState.update {
        it.copy(isEditingName = true, nameInput = it.username)
    }

    fun onNameInputChange(value: String) = _uiState.update { it.copy(nameInput = value) }

    fun onSaveName() = viewModelScope.launch {
        val name = _uiState.value.nameInput.trim().ifBlank { "Игрок" }
        prefs.setUsername(name)
        _uiState.update { it.copy(isEditingName = false) }
    }

    fun onCancelEditName() = _uiState.update { it.copy(isEditingName = false) }

    fun onShowStudyLanguagePicker() = _uiState.update { it.copy(showStudyLanguagePicker = true) }
    fun onDismissStudyLanguagePicker() = _uiState.update { it.copy(showStudyLanguagePicker = false) }
    fun onStudyLanguageSelected(pair: String) = viewModelScope.launch {
        prefs.setLanguagePair(pair)
        _uiState.update { it.copy(showStudyLanguagePicker = false) }
    }

    fun onShowDefinitionModePicker() = _uiState.update { it.copy(showDefinitionModePicker = true) }
    fun onDismissDefinitionModePicker() = _uiState.update { it.copy(showDefinitionModePicker = false) }
    fun onDefinitionModeSelected(mode: String) {
        prefs.setDefinitionQuizMode(mode)
        _uiState.update { it.copy(showDefinitionModePicker = false) }
    }

    fun onShowQuizTypesPicker() = _uiState.update { it.copy(showQuizTypesPicker = true) }
    fun onDismissQuizTypesPicker() = _uiState.update { it.copy(showQuizTypesPicker = false) }
    fun onQuizTypeToggled(key: String) {
        val current = _uiState.value.enabledQuizTypes.toMutableSet()
        if (key in current && current.size > 1) current.remove(key)  // keep at least one enabled
        else current.add(key)
        prefs.setQuizTypesEnabled(current)
    }

    fun onShowProblemWordsSourcePicker() = _uiState.update { it.copy(showProblemWordsSourcePicker = true) }
    fun onDismissProblemWordsSourcePicker() = _uiState.update { it.copy(showProblemWordsSourcePicker = false) }
    fun onProblemWordsSourceSelected(source: String) {
        prefs.setProblemWordsSource(source)
        _uiState.update { it.copy(showProblemWordsSourcePicker = false) }
    }

    fun onShowSearchBackBehaviorPicker() = _uiState.update { it.copy(showSearchBackBehaviorPicker = true) }
    fun onDismissSearchBackBehaviorPicker() = _uiState.update { it.copy(showSearchBackBehaviorPicker = false) }
    fun onSearchBackBehaviorSelected(mode: String) {
        prefs.setSearchBackBehavior(mode)
        _uiState.update { it.copy(showSearchBackBehaviorPicker = false) }
    }

    // ── Study settings ────────────────────────────────────────────────────────
    fun onShowStudyCorrectToCountPicker() = _uiState.update { it.copy(showStudyCorrectToCountPicker = true) }
    fun onDismissStudyCorrectToCountPicker() = _uiState.update { it.copy(showStudyCorrectToCountPicker = false) }
    fun onStudyCorrectToCountSelected(n: Int) {
        prefs.setStudyCorrectToCount(n)
        _uiState.update { it.copy(showStudyCorrectToCountPicker = false) }
    }

    // ── Problem words block ────────────────────────────────────────────────────
    fun onProblemWordsEnabledToggle(enabled: Boolean) = prefs.setProblemWordsEnabled(enabled)

    fun onShowMinEncountersPicker() = _uiState.update { it.copy(showMinEncountersPicker = true) }
    fun onDismissMinEncountersPicker() = _uiState.update { it.copy(showMinEncountersPicker = false) }
    fun onMinEncountersSelected(n: Int) {
        prefs.setProblemWordsMinEncounters(n)
        _uiState.update { it.copy(showMinEncountersPicker = false) }
    }

    /**
     * Recomputes the dismissed-words count. Public so the Settings screen can
     * call it on resume — the count drifts when the user restores entries on
     * the dedicated DismissedProblemWordsScreen and pops back here.
     */
    fun refreshDismissedCount() {
        _uiState.update { it.copy(dismissedProblemWordCount = prefs.getDismissedProblemWordIds().size) }
    }

    /** Clears the "removed from problem-words" list so those words can show up again. */
    fun onRestoreDismissedProblemWords() {
        prefs.clearDismissedProblemWordIds()
        refreshDismissedCount()
    }

    fun onSignOutClick() = _uiState.update { it.copy(showSignOutDialog = true) }
    fun onSignOutDismiss() = _uiState.update { it.copy(showSignOutDialog = false) }
    fun onSignOutConfirmed() {
        authManager.signOut(appContext, WEB_CLIENT_ID)
        _uiState.update { it.copy(showSignOutDialog = false, signOutDone = true) }
    }
    fun onSignOutNavigated() = _uiState.update { it.copy(signOutDone = false) }

    // ── Account deletion ──────────────────────────────────────────────────────
    fun onDeleteAccountClick() = _uiState.update {
        it.copy(showDeleteAccountDialog = true, deleteAccountError = null)
    }
    fun onDeleteAccountDismiss() = _uiState.update { it.copy(showDeleteAccountDialog = false) }
    fun onDeleteAccountConfirmed() = viewModelScope.launch {
        _uiState.update { it.copy(showDeleteAccountDialog = false, isDeletingAccount = true) }
        runDelete()
    }
    fun onDeleteReauthRequiredDismiss() = _uiState.update {
        it.copy(deleteAccountReauthRequired = false)
    }
    /** Юзер согласился войти заново для подтверждения удаления. */
    fun onReauthForDeleteRequested() {
        pendingDeleteAfterSignIn = true
        _uiState.update {
            it.copy(deleteAccountReauthRequired = false, requestReauthForDelete = true)
        }
    }
    /** UI вызывает после launch'а Sign-In intent, чтобы погасить флаг. */
    fun onReauthLaunched() = _uiState.update { it.copy(requestReauthForDelete = false) }
    fun dismissDeleteAccountError() = _uiState.update { it.copy(deleteAccountError = null) }

    private suspend fun runDelete() {
        when (val r = accountDeletion.deleteAccount()) {
            AccountDeletionRepository.Result.Success -> {
                authManager.signOut(appContext, WEB_CLIENT_ID)
                _uiState.update { it.copy(isDeletingAccount = false, signOutDone = true) }
            }
            AccountDeletionRepository.Result.ReauthRequired -> {
                _uiState.update {
                    it.copy(isDeletingAccount = false, deleteAccountReauthRequired = true)
                }
            }
            AccountDeletionRepository.Result.NotSignedIn -> {
                // Аккаунта уже нет — считаем успехом, выкидываем на login.
                _uiState.update { it.copy(isDeletingAccount = false, signOutDone = true) }
            }
            is AccountDeletionRepository.Result.Error -> {
                _uiState.update {
                    it.copy(isDeletingAccount = false, deleteAccountError = r.message)
                }
            }
        }
    }

    fun getGoogleSignInIntent(context: Context): Intent =
        authManager.getGoogleSignInIntent(context, WEB_CLIENT_ID)

    fun handleGoogleSignInResult(data: Intent?) {
        viewModelScope.launch {
            _uiState.update { it.copy(isSigningIn = true, signInError = null) }
            try {
                val task = GoogleSignIn.getSignedInAccountFromIntent(data)
                val account = task.getResult(ApiException::class.java)
                val idToken = account.idToken ?: run {
                    Log.e(TAG, "idToken is null — SHA-1 not registered in Firebase Console")
                    _uiState.update { it.copy(isSigningIn = false, signInError = "Ошибка: ID токен не получен. Проверьте SHA-1 в Firebase Console.") }
                    return@launch
                }
                authManager.firebaseSignInWithGoogle(idToken)
                    .onSuccess { profile ->
                        userRepository.saveProfile(profile)
                        _uiState.update { it.copy(isSigningIn = false) }
                        if (pendingDeleteAfterSignIn) {
                            pendingDeleteAfterSignIn = false
                            _uiState.update { it.copy(isDeletingAccount = true) }
                            runDelete()
                        }
                    }
                    .onFailure { e ->
                        val msg = e.message?.takeIf { it.isNotBlank() } ?: e.javaClass.simpleName
                        Log.e(TAG, "Google sign-in failed: $msg", e)
                        pendingDeleteAfterSignIn = false
                        _uiState.update { it.copy(isSigningIn = false, signInError = "Ошибка входа: $msg") }
                    }
            } catch (e: ApiException) {
                val msg = when (e.statusCode) {
                    10 -> "DEVELOPER_ERROR — SHA-1 не зарегистрирован в Firebase Console"
                    12500 -> "Вход не выполнен"
                    12501 -> "Вход отменён"
                    else -> "Ошибка Google Sign-In (код ${e.statusCode})"
                }
                Log.e(TAG, msg, e)
                pendingDeleteAfterSignIn = false
                _uiState.update { it.copy(isSigningIn = false, signInError = msg) }
            } catch (e: Exception) {
                val msg = e.message?.takeIf { it.isNotBlank() } ?: e.javaClass.simpleName
                Log.e(TAG, "handleGoogleSignInResult exception: $msg", e)
                pendingDeleteAfterSignIn = false
                _uiState.update { it.copy(isSigningIn = false, signInError = msg) }
            }
        }
    }

    fun dismissSignInError() = _uiState.update { it.copy(signInError = null) }

    fun onEmojiAvatarSelected(emoji: String) = viewModelScope.launch {
        prefs.setAvatarChoice(emoji)
    }

    fun onPhotoSelected(uri: Uri) = viewModelScope.launch {
        try {
            appContext.contentResolver.takePersistableUriPermission(
                uri,
                Intent.FLAG_GRANT_READ_URI_PERMISSION,
            )
        } catch (_: SecurityException) { /* some pickers don't grant persistable permission */ }
        prefs.setAvatarChoice(uri.toString())
    }

    /**
     * 7 тапов по версии приложения в Settings переключают флаг tester-mode.
     * Когда включён — user_id="tester" в Firebase Analytics; отфильтровать в дашборде.
     */
    fun onTesterModeToggled(newState: Boolean) = viewModelScope.launch {
        prefs.setTesterModeEnabled(newState)
        _uiState.update { it.copy(testerModeEnabled = newState) }
    }
}
