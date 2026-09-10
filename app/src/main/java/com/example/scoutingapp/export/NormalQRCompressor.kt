package com.example.scoutingapp.export

import com.example.scoutingapp.data.CollectionResult

object NormalQRCompressor {
    fun compress(
        result: CollectionResult,
        schema : HashMap<String, HashMap<String, Any>>
    ): String {

        var qrString = "N|"
        when (result) {
            is CollectionResult.Objective -> {
                qrString += "O|"
            }
            is CollectionResult.Subjective -> {
                qrString += "S|"
            }
        }

        return qrString
    }
}
