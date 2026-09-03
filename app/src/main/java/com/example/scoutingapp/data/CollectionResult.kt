package com.example.scoutingapp.data

sealed interface CollectionResult {
    data class Objective(
        val context: MatchContextData,
        val data: ObjectiveCollectionData
    ) : CollectionResult

    data class Subjective(
        val context: MatchContextData,
        val data: SubjectiveCollectionData
    ) : CollectionResult
}