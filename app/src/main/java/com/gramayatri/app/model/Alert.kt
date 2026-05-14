package com.gramayatri.app.model

data class Alert(
    val alertId: String = "",
    val routeId: String = "",
    val title: String = "",
    val message: String = "",
    val severity: String = "",
    val createdAtMs: Long = 0L,
    val reportedBy: String = "",
)

