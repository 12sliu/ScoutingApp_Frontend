package com.example.scoutingapp.export

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class QrSchema(
    val version: Int,
    // neat trick for custom names!
    // json can have different name to kotlin
    @SerialName("field_separator")
    val fieldSeparator: String,
    @SerialName("schema_ver")
    val schemaVersion: String,
    @SerialName("section_separator")
    val sectionSeparator: String,
    @SerialName("generic_fields")
    val genericFields: List<QrField>,
    @SerialName("objective_fields")
    val objectiveFields: List<QrField>,
    @SerialName("subjective_fields")
    val subjectiveFields: List<QrField>
) {
    init {
        // validating separators to make sure they aren't empty
        // otherwise schema explodes
        require(fieldSeparator.length == 1)
        require(sectionSeparator.length == 1)
    }
}

@Serializable
data class QrField(
    val name: String,
    val marker: String,
    val type: QrFieldType
) {
    // bit of validation for schema
    init {
        require(marker.length == 1)
    }
}

// Redundant as frontend does not use field types
// Included for completeness
@Serializable
enum class QrFieldType {
    @SerialName("integer")
    INTEGER,

    @SerialName("boolean")
    BOOLEAN,

    @SerialName("string")
    STRING
}