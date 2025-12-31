package com.simats.ewaste

import java.io.Serializable

data class RecyclingCenter(
    val id: Int,
    val name: String,
    val address: String,
    val price: String,
    val rating: Double,
    val distanceKm: Double?,
    val authorized: Boolean,
    val latitude: Double,
    val longitude: Double
) : Serializable
