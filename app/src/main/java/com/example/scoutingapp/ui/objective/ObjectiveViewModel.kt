package com.example.scoutingapp.ui.objective

import Stack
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

    private val undoStack : Stack<EditAction> = Stack<EditAction>()
    private val redoStack : Stack<EditAction> = Stack<EditAction>()
    private val previousHangStack : Stack<Int> = Stack<Int>()

    private val _uiState = MutableStateFlow(ObjectiveCollectionData())
    val uiState: StateFlow<ObjectiveCollectionData> = _uiState.asStateFlow()

    private fun onShoot(amount: Int) {
        _uiState.update { currentState ->
            currentState.copy(shotBalls = uiState.value.shotBalls + amount)
        }
    }

    private fun onPass(amount: Int) {
        _uiState.update { currentState ->
            currentState.copy(passedBalls = uiState.value.passedBalls + amount)
        }
    }

    private fun onHang(amount: Int) {
        _uiState.update { currentState ->
            currentState.copy(endHang = amount)
        }
    }

    private fun onIncapacitated(elapsed : Float){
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

    private fun onAutohang(){
        _uiState.update { currentState ->
            currentState.copy(autoHang = !uiState.value.autoHang)
        }
    }

    private fun onPenalty(minorPen : Int, majorPen : Int){
        _uiState.update { currentState ->
            currentState.copy(
                minorPens = uiState.value.minorPens + minorPen,
                majorPens = uiState.value.majorPens + majorPen
            )
        }
    }

    private fun handleAction(action : EditAction, undo : Boolean){
        when (action) {
            EditAction.onAutohang -> onAutohang()
            is EditAction.onBallsShot -> {
                if (undo) {}
                else {}
            }
            is EditAction.onHang -> {
                if (undo) {onHang(action.level)}
                else {onHang(action.level)}
            }
            is EditAction.onIncapacitated -> {
                if (undo) {onIncapacitated(action.time)}
                else {onIncapacitated(action.time)}
            }
            is EditAction.onPass -> {
                if (undo) {onPass(-action.balls)}
                else {onPass(action.balls)}
            }
            is EditAction.onPenalty -> {
                if (undo) {onPenalty(-action.minorPen, -action.majorPen)}
                else {onPenalty(action.minorPen, action.majorPen)}
            }
            is EditAction.onShoot -> {
                if (undo) {onShoot(-action.balls)}
                else {onShoot(action.balls)}
            }
        }
    }

    fun run(action : EditAction) {
        // Once a new action is performed, previously undone actions
        // should no longer be available to redo else the user gets confused
        // "Why did a random action happen when I hit redo?"
        handleAction(action, false)
        undoStack.push(action)
        redoStack.clear()
    }

    fun redo() {
        if (!redoStack.isEmpty())  {
            val action : EditAction = redoStack.pop()
            handleAction(action, false)
            undoStack.push(action)
        }
    }

    fun undo() {
        if (!(undoStack.isEmpty())){
            val action : EditAction = undoStack.pop()
            handleAction(action, undo = true)
            redoStack.push(action)
        }
    }

    // Yes, this is an empty interface.
    // It is meant to signify that a class represents an action
    // It is also sealed so that the when statement above does not
    // need an "else", because all possible cases are accounted for
    sealed interface EditAction {
        // Whether nested classes can access their parent class members
        // is language-dependent. Kotlin supports this through the
        // "inner" keyword. However, this action only stores its own
        // data, so it does not need to be inner
        data class onBallsShot(val balls : Int) : EditAction
        data class onShoot(val balls : Int) : EditAction
        data class onPass(val balls : Int) : EditAction
        data class onHang(val level : Int) : EditAction
        data class onIncapacitated(val time : Float) : EditAction
        // onAutoHang happens to execute without any data being passed in
        object onAutohang : EditAction
        data class onPenalty(val minorPen : Int, val majorPen : Int) : EditAction
    }
}