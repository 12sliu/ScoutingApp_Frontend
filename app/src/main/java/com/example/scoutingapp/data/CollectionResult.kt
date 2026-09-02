package com.example.scoutingapp.data

sealed interface CollectionResult {
    data class Objective(
        val context: MatchContext,
        val data: ObjectiveScoutUIState
    ) : CollectionResult

    data class Subjective(
        val context: MatchContext,
        val data: SubjectiveScoutUIState
    ) : CollectionResult
}