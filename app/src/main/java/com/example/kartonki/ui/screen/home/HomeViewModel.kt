package com.example.kartonki.ui.screen.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kartonki.data.repository.StatsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val statsRepository: StatsRepository,
) : ViewModel() {

    private val _streak = MutableStateFlow(StatsRepository.Streak())
    val streak: StateFlow<StatsRepository.Streak> = _streak.asStateFlow()

    fun refresh() {
        viewModelScope.launch { _streak.value = statsRepository.getStreak() }
    }
}
