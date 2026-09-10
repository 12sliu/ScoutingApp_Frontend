package com.example.scoutingapp.data

sealed interface CollectionResult {
    val context : MatchContextData
    data class Objective(
        override val context: MatchContextData,
        val data: ObjectiveCollectionData
    ) : CollectionResult

    data class Subjective(
        override val context: MatchContextData,
        val data: SubjectiveCollectionData
    ) : CollectionResult
}