package com.example.scoutingapp

import kotlinx.serialization.Serializable

@Serializable
data class ObjectiveQrRoute(
    val qr: String
)

@Serializable
data class SubjectiveQrRoute(
    val qr: String
)