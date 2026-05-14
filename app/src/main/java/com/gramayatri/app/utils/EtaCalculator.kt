package com.gramayatri.app.utils

/**
 * Stateless ETA calculator used by ViewModels.
 * Times are in minutes.
 */
object EtaCalculator {
    data class Segment(val fromStopId: String, val toStopId: String, val avgMinutes: Int)
    data class Eta(val stopId: String, val etaMinutesFromNow: Int)

    fun calculateEtas(
        currentStopId: String,
        orderedStopIds: List<String>,
        segments: List<Segment>,
    ): List<Eta> {
        val idx = orderedStopIds.indexOf(currentStopId)
        if (idx < 0) return emptyList()

        val nextStops = orderedStopIds.drop(idx + 1)
        if (nextStops.isEmpty()) return emptyList()

        val segmentMap = segments.associateBy { "${it.fromStopId}__${it.toStopId}" }
        var acc = 0
        val etas = mutableListOf<Eta>()

        var prev = currentStopId
        for (next in nextStops) {
            val seg = segmentMap["${prev}__${next}"]
            acc += (seg?.avgMinutes ?: 10)
            etas += Eta(stopId = next, etaMinutesFromNow = acc)
            prev = next
        }

        return etas
    }
}

