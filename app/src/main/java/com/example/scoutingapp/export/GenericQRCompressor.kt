package com.example.scoutingapp.export

import com.example.scoutingapp.data.CollectionResult

/**
 * Compressor that takes a QrSchema to compress a given CollectionResult into a string
 * NOTE: Do not use "/" or "|" in raw text, schema will break.
 */
class GenericQRCompressor(val schema: QrSchema) : IQRCompressor {

    override fun compress(
        result: CollectionResult,
        compressionType: String
    ): String {
        val fieldSeparator : String = schema.fieldSeparator
        val sectionSeparator : String = schema.sectionSeparator
        var qrString = ""

        /**
         * Generic fields
         * "N" is added to mark compression method as normal
         */
        qrString += schema.genericFields.first{it.name == "schemaVersion"}.marker + schema.schemaVersion + fieldSeparator
        qrString += schema.genericFields.first{it.name == "teamNumber"}.marker + result.context.teamNumber.toString() + fieldSeparator
        qrString += schema.genericFields.first{it.name == "scoutName"}.marker + result.context.scoutName + fieldSeparator
        qrString += schema.genericFields.first{it.name == "matchNumber"}.marker + result.context.matchNumber.toString() + fieldSeparator
        qrString += schema.genericFields.first{it.name == "compressionType"}.marker + compressionType + fieldSeparator

        when (result) {
            is CollectionResult.Objective -> {
                val autoHang = if (result.data.autoHang) "1$fieldSeparator" else "0$fieldSeparator" // use 1 character to save space

                qrString += "O$sectionSeparator"
                qrString += schema.objectiveFields.first{it.name == "shotBalls"}.marker + result.data.shotBalls.toString() + fieldSeparator
                qrString += schema.objectiveFields.first{it.name == "passedBalls"}.marker + result.data.passedBalls.toString() + fieldSeparator
                qrString += schema.objectiveFields.first{it.name == "minorPens"}.marker + result.data.minorPens.toString() + fieldSeparator
                qrString += schema.objectiveFields.first{it.name == "majorPens"}.marker + result.data.majorPens.toString() + fieldSeparator
                qrString += schema.objectiveFields.first{it.name == "endHang"}.marker + result.data.endHang.toString() + fieldSeparator
                qrString += schema.objectiveFields.first{it.name == "autoHang"}.marker + autoHang + fieldSeparator
                qrString += schema.objectiveFields.first{it.name == "incapacitatedTime"}.marker + result.data.incapacitatedTime.toString()
            }
            is CollectionResult.Subjective -> {
                val deadBot = if (result.data.deadRobot) 1 else 0
                val defendedOn = if (result.data.deadRobot) 1 else 0

                qrString += "S$sectionSeparator"
                qrString += schema.subjectiveFields.first{it.name == "fieldAwareness"}.marker + result.data.fieldAwareness + fieldSeparator
                qrString += schema.subjectiveFields.first{it.name == "defense"}.marker + result.data.defense + fieldSeparator
                qrString += schema.subjectiveFields.first{it.name == "reliability"}.marker + result.data.reliability + fieldSeparator
                qrString += schema.subjectiveFields.first{it.name == "defendedOn"}.marker + defendedOn + fieldSeparator
                qrString += schema.subjectiveFields.first{it.name == "deadRobot"}.marker + deadBot + fieldSeparator
                qrString += schema.subjectiveFields.first{it.name == "matchNotes"}.marker + result.data.matchNotes + fieldSeparator
                qrString += schema.subjectiveFields.first{it.name == "teamNotes"}.marker + result.data.teamNotes + fieldSeparator
                qrString += schema.subjectiveFields.first{it.name == "agility"}.marker + result.data.agility
            }
        }
        return qrString
    }
}
