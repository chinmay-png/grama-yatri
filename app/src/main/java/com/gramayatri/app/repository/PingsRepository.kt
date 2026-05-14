package com.gramayatri.app.repository

import com.gramayatri.app.firebase.FirebaseRefs
import com.gramayatri.app.model.LivePing
import com.google.firebase.database.ServerValue

class PingsRepository(
    private val refs: FirebaseRefs = FirebaseRefs(),
) {
    fun submitPing(routeId: String, ping: LivePing) {
        val newRef = refs.livePings(routeId).push()
        val payload = hashMapOf<String, Any?>(
            "pingId" to (newRef.key ?: ""),
            "routeId" to routeId,
            "stopId" to ping.stopId,
            "stopName" to ping.stopName,
            "reporterName" to ping.reporterName,
            "reporterVillage" to ping.reporterVillage,
            "pingType" to ping.pingType,
            "createdAtMs" to ServerValue.TIMESTAMP,
        )
        newRef.setValue(payload)
    }
}

