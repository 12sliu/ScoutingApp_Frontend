//package com.example.scoutingapp.ui
//
//import com.example.scoutingapp.data.ICollectionData
//import com.example.scoutingapp.data.MatchContextData
//import com.example.scoutingapp.data.ObjectiveCollectionData
//import com.example.scoutingapp.export.IQRCompressor
//import com.example.scoutingapp.export.QrSchema
//import kotlinx.coroutines.flow.StateFlow
//
//interface IScoutViewModel<S> {
//    val uiState: StateFlow<S>
//    val qrString: StateFlow<String?>
//
//    fun generateQrString(
//        compressor : IQRCompressor,
//        matchContext : MatchContextData,
//        schema: QrSchema,
//        state : ICollectionData
//    ) : String
//}