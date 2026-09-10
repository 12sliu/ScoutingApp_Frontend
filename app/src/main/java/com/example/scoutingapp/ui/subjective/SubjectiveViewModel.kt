package com.example.scoutingapp.ui.subjective

import androidx.lifecycle.ViewModel
import com.example.scoutingapp.data.ObjectiveCollectionData
import com.example.scoutingapp.data.SubjectiveCollectionData
import com.example.scoutingapp.export.getSchemafromContext
import com.example.scoutingapp.ui.IScoutViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SubjectiveViewModel : ViewModel(), IScoutViewModel<SubjectiveCollectionData> {
    /**
     * State for this match
     */
    private val _uiState = MutableStateFlow(SubjectiveCollectionData())
    override val uiState: StateFlow<SubjectiveCollectionData> = _uiState.asStateFlow()
    val _qrString = MutableStateFlow(String())
    override val qrString: StateFlow<String> = _qrString.asStateFlow()

    override fun generateQrString(): String {
        generateQrString(getSchemafromContext())
        return "son"
    }
    fun updateState(newState: SubjectiveCollectionData) {
        _uiState.value = newState
    }
}
