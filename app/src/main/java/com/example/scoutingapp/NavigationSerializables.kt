package com.example.scoutingapp

import kotlinx.serialization.Serializable

/**
 * Used as the destination route for QR
 *
 * @property the compressed QR string
 */
@Serializable
data class QrRoute(
    val qr: String
)