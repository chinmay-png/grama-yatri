package com.gramayatri.app.model

data class RouteSummary(
    val routeId: String = "",
    val routeName: String = "",
    val busStatusText: String = "",
    val lastPingAtMs: Long = 0L,
    val villagesCount: Int = 0,
    val etaStatusText: String = "",
)

