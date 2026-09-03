package com.example.scoutingapp.ui

import kotlinx.coroutines.flow.StateFlow

interface IScoutViewModel<S> {
    val uiState: StateFlow<S>
    val qrString: StateFlow<String?>

    fun generateQrString() : String
}