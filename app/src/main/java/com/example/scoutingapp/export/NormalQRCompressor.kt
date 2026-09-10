package com.example.scoutingapp.export

import com.example.scoutingapp.data.CollectionResult
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

object NormalQRCompressor : IQRCompressor {
    override fun compress(
        result: CollectionResult,
        schema : QrSchema
    ): String {

        val fieldSeparator : String = schema.fieldSeparator
        val sectionSeparator : String = schema.sectionSeparator

        var qrString = "${schema.version}" + fieldSeparator + "N" + fieldSeparator
        when (result) {
            is CollectionResult.Objective -> {
                qrString += "O$sectionSeparator"


                qrString += result.
            }
            is CollectionResult.Subjective -> {
                qrString += "S|$sectionSeparator"
            }
        }
        return qrString
    }
}
