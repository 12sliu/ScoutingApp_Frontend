package com.example.scoutingapp.data

/**
 * Data class that represents the current UI state for subjective scouting screen.
 */
data class ObjectiveCollectionData(
    val shotBalls : Int = 0,
    val passedBalls : Int = 0,
    val minorPens : Int = 0,
    val majorPens : Int = 0,
    val endHang : Int = 0,
    val autoHang : Boolean = false,
    val incapacitatedTime : Float = 0f,
    val isIncapacitated : Boolean = false
) : ICollectionData