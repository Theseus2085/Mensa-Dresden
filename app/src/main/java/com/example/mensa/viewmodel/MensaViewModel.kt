package com.example.mensa.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mensa.repository.MensaRepository
import com.example.mensa.ui.model.DayUi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.datetime.LocalDate
import kotlin.result.getOrNull
import kotlin.result.exceptionOrNull

sealed class UiState {
    object Loading : UiState()
    data class Success(val days: List<DayUi>?) : UiState()
    data class Error(val throwable: Throwable?) : UiState()
}

@HiltViewModel
class MensaViewModel @Inject constructor(
    private val repository: MensaRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    /** Load week for the given canteen (default: this week) */
    fun loadWeek(canteenId: Int, monday: LocalDate = LocalDate.now().withDayOfWeek(/* Monday */ 1)) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            when (val result = repository.getWeekMenu(canteenId, monday)) {
                is kotlin.result.Result.Success -> {
                    _uiState.value = UiState.Success(result.getOrNull())
                }
                is kotlin.result.Result.Failure -> {
                    _uiState.value = UiState.Error(result.exceptionOrNull())
                }
            }
        }
    }
}