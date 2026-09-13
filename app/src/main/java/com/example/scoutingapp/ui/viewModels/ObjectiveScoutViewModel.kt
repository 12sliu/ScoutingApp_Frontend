package com.example.scoutingapp.ui.viewModels

import androidx.compose.ui.res.stringResource
import androidx.lifecycle.ViewModel
import com.example.scoutingapp.R
import com.example.scoutingapp.data.ObjectiveScoutUIState
import com.example.scoutingapp.data.SubjectiveScoutUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ObjectiveScoutViewModel : ViewModel() {
    /**
     * State for this match
     */
    private val _uiState = MutableStateFlow(ObjectiveScoutUIState())
    val uiState: StateFlow<ObjectiveScoutUIState> = _uiState.asStateFlow()

    fun onShoot(amount: Int) {
        _uiState.update { currentState ->
            currentState.copy(shotBalls = uiState.value.shotBalls + amount)
        }
    }

    fun onPass(amount: Int) {
        _uiState.update { currentState ->
            currentState.copy(passedBalls = uiState.value.passedBalls + amount)
        }
    }

    fun onHang(amount: Int) {
        _uiState.update { currentState ->
            currentState.copy(endHang = amount)
        }
    }

    fun onIncapacitated(elapsed : Int){
        val isIncap = uiState.value.isIncapacitated
        val incapTime = uiState.value.incapacitatedTime
        _uiState.update { currentState ->
            currentState.copy(
            isIncapacitated = !isIncap,
            incapacitatedTime = if (isIncap)
                incapTime + elapsed
            else incapTime)
        }
    }

    fun onAutohang(){
        _uiState.update { currentState ->
            currentState.copy(autoHang = !uiState.value.autoHang)
        }
    }

    fun onPenalty(minorPen : Int, majorPen : Int){
        _uiState.update { currentState ->
            currentState.copy(
                minorPens = uiState.value.minorPens + minorPen,
                majorPens = uiState.value.majorPens + majorPen
            )
        }
    }
}