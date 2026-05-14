package com.gramayatri.app.model

data class UserProfile(
    val name: String = "",
    val village: String = "",
    val reportsSubmitted: Int = 0,
    val trustScore: Int = 0,
    val favoriteRouteId: String? = null,
)

