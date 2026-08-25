package com.example.scoutingapp.ui.viewModels

import androidx.lifecycle.ViewModel
import com.example.scoutingapp.data.SubjectiveScoutUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SubjectiveScoutViewModel : ViewModel() {
    /**
     * State for this match
     */
    private val _uiState = MutableStateFlow(SubjectiveScoutUIState())
    val uiState: StateFlow<SubjectiveScoutUIState> = _uiState.asStateFlow()

    fun updateState(newState: SubjectiveScoutUIState) {
        _uiState.value = newState
    }
}