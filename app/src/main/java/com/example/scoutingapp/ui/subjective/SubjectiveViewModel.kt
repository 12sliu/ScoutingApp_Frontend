package com.example.scoutingapp.ui.subjective

import androidx.lifecycle.ViewModel
import com.example.scoutingapp.data.SubjectiveCollectionData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SubjectiveViewModel : ViewModel() {
    /**
     * State for this match
     */
    private val _uiState = MutableStateFlow(SubjectiveCollectionData())
    val uiState: StateFlow<SubjectiveCollectionData> = _uiState.asStateFlow()

    fun updateState(newState: SubjectiveCollectionData) {
        _uiState.value = newState
    }
}