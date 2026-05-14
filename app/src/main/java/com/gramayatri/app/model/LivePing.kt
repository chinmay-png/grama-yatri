package com.gramayatri.app.model

data class LivePing(
    val pingId: String = "",
    val routeId: String = "",
    val stopId: String = "",
    val stopName: String = "",
    val reporterName: String = "",
    val reporterVillage: String = "",
    val pingType: String = "",
    val createdAtMs: Long = 0L,
)

