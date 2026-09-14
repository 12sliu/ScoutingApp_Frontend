package com.example.scoutingapp.data

/**
 * A class that stores generic data that works for both
 * objective and generic.
 *
 * @property matchNumber - stores the match number being scouted.
 * @property scoutName - stores the name of the scout being recorded.
 * scoutName can be compressed (to a letter/tag) if needed
 * @property teamNumber - number of team being scouted
 */
data class MatchContextData(
    val matchNumber: Int = 167,
    val scoutName: String = "MR TEST",
    val teamNumber: Int = 8173
)