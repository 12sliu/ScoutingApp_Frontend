package com.example.scoutingapp.ui.objective

import androidx.lifecycle.ViewModel
import com.example.scoutingapp.data.CollectionResult
import com.example.scoutingapp.data.MatchContextData
import com.example.scoutingapp.data.ObjectiveCollectionData
import com.example.scoutingapp.export.IQRCompressor
import com.example.scoutingapp.export.QrSchema
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ObjectiveViewModel : ViewModel(){
    /**
     * State for this match
     */
    private val _uiState = MutableStateFlow(ObjectiveCollectionData())
    val uiState: StateFlow<ObjectiveCollectionData> = _uiState.asStateFlow()
    val _qrString = MutableStateFlow(String())
    val qrString: StateFlow<String> = _qrString.asStateFlow()

    fun generateQrString(
        compressor : IQRCompressor,
        matchContext : MatchContextData,
        schema: QrSchema,
        objectiveState : ObjectiveCollectionData
    ): String {
        return compressor.compress(
            result = CollectionResult.Objective( matchContext, objectiveState),
            schema = schema)
    }

    fun onShoot(amount: Int) {
        _uiState.update { currentState ->
            currentState.copy(shotBalls = uiState.value.shotBalls + amount)
        }
    }

    fun onPass(amount: Int) {
        _uiState.update { currentState ->
            currentState.copy(shotBalls = uiState.value.passedBalls + amount)
        }
    }

    fun onHang(amount: Int) {
        _uiState.update { currentState ->
            currentState.copy(endHang = amount)
        }
    }

    fun onIncapacitated(elapsed : Float){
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
            currentState.copy(minorPens = uiState.value.minorPens + minorPen,
                majorPens = uiState.value.minorPens + majorPen)
        }
    }
}