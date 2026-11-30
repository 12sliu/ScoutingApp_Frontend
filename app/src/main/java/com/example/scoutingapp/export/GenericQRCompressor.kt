package com.example.scoutingapp.export

import com.example.scoutingapp.data.CollectionResult

/**
 * Compressor that takes a QrSchema to compress a given CollectionResult into a string
 * NOTE: Do not use "/" or "|" in raw text, schema will break.
 */
class GenericQRCompressor(val schema: QrSchema, val compressionType: String) : IQRCompressor {

    // guess who found the require() function?
    private fun validateText(
        name: String,
        value: String,
        maxLength: Int? = null
    ) {
        require(!(value.contains(schema.fieldSeparator))) {
            "$name must not contain '${schema.fieldSeparator}'."
        }
        require(!(value.contains(schema.sectionSeparator))) {
            "$name must not contain '${schema.sectionSeparator}'."
        }

        if (maxLength != null) {
            require(value.length <= maxLength) {
                "$name must contain at most $maxLength characters."
            }
        }
    }

    private fun validate(result: CollectionResult) {
        require(schema.fieldSeparator.isNotEmpty()) {
            "Field separator was not empty."
        }
        require(schema.sectionSeparator.isNotEmpty()) {
            "Section separator was not empty."
        }


        require(result.context.teamNumber > 0) {
            "Team number was not positive."
        }
        require(result.context.matchNumber > 0) {
            "Match number was not positive."
        }
        require(result.context.scoutName.isNotBlank()) {
            "Scout name was not blank."
        }

        validateText("Scout name", result.context.scoutName)

        require(compressionType.isNotBlank()) {
            "Compression type was not blank."
        }
        validateText("Compression type", compressionType)

        when (result) {
            is CollectionResult.Objective -> {
                val data = result.data

                require(data.shotBalls >= 0) {
                    "Shot balls was not negative."
                }
                require(data.passedBalls >= 0) {
                    "Passed balls was not negative."
                }
                require(data.minorPens >= 0) {
                    "Minor penalties was not negative."
                }
                require(data.majorPens >= 0) {
                    "Major penalties was not negative."
                }
                require(data.endHang in 0..2) {
                    "End hang was not between 0 and 2."
                }
                require(
                    data.incapacitatedTime.isFinite() &&
                            data.incapacitatedTime >= 0f
                ) {
                    "Incapacitated time was not finite and non-negative."
                }
            }

            is CollectionResult.Subjective -> {
                val data = result.data

                require(data.agility in 0..5) {
                    "Agility was not between 0 and 5."
                }
                require(data.fieldAwareness in 0..5) {
                    "Field awareness was not between 0 and 5."
                }
                require(data.defense in 0..5) {
                    "Defense was not between 0 and 5."
                }
                require(data.reliability in 0..5) {
                    "Reliability was not between 0 and 5."
                }

                validateText("Team notes", data.teamNotes, maxLength = 400)
                validateText("Match notes", data.matchNotes, maxLength = 400)
            }
        }
    }

    override fun compressQR(
        result: CollectionResult
    ): String {
        validate(result)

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
                val autoHang = if (result.data.autoHang) "1" else "0" // use 1 character to save space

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
                val defendedOn = if (result.data.defendedOn) 1 else 0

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
