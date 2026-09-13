package com.example.scoutingapp.data

/**
 * Data class that represents the current UI state for subjective scouting screen.
 *
 * test
 */
data class SubjectiveCollectionData(
    val teamNotes: String = "",
    val matchNotes: String = "",
    val agility: Int = 0,
    val fieldAwareness: Int = 0,
    val defense: Int = 0,
    val reliability: Int = 0,
    val deadRobot: Boolean = false,
    val defendedOn: Boolean = false,
) : ICollectionData
