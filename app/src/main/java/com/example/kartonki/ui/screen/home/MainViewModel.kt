package com.example.kartonki.ui.screen.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kartonki.data.preferences.UserPreferencesRepository
import com.example.kartonki.data.repository.CollectionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    prefs: UserPreferencesRepository,
    collectionRepository: CollectionRepository,
) : ViewModel() {
    init {
        // Words, preset decks and the starter collection load while the splash is on screen,
        // so the first «Изучать слова» / «Мои колоды» after an install or update opens at once.
        viewModelScope.launch { collectionRepository.ensureStarterPack() }
    }

    val isDarkTheme: StateFlow<Boolean> = prefs.isDarkTheme
        .stateIn(viewModelScope, SharingStarted.Eagerly, true)

    val nativeLanguage: StateFlow<String> = prefs.nativeLanguage
        .stateIn(viewModelScope, SharingStarted.Eagerly, "ru")

    val lockPortraitOrientation: StateFlow<Boolean> = prefs.lockPortraitOrientation
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    val autoSpeakAfterAnswer: StateFlow<Boolean> = prefs.autoSpeakAfterAnswer
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)
}
