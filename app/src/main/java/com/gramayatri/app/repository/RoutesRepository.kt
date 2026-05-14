package com.gramayatri.app.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.gramayatri.app.firebase.FirebaseRefs
import com.gramayatri.app.model.RouteSummary
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener

class RoutesRepository(
    private val refs: FirebaseRefs = FirebaseRefs(),
) {
    private val _routes = MutableLiveData<List<RouteSummary>>(emptyList())
    val routes: LiveData<List<RouteSummary>> = _routes

    private var listener: ValueEventListener? = null

    fun startListeningRoutes() {
        if (listener != null) return

        // Provide initial mock data so the app isn't empty if Firebase isn't configured
        _routes.value = getMockRoutes()

        listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    val list = snapshot.children.mapNotNull { child ->
                        val routeId = child.key ?: return@mapNotNull null
                        val routeName = child.child("routeName").getValue(String::class.java) ?: ""
                        val busStatusText = child.child("busStatusText").getValue(String::class.java) ?: ""
                        val lastPingAtMs = child.child("lastPingAtMs").getValue(Long::class.java) ?: 0L
                        val villagesCount = (child.child("villagesCount").getValue(Long::class.java) ?: 0L).toInt()
                        val etaStatusText = child.child("etaStatusText").getValue(String::class.java) ?: ""

                        RouteSummary(
                            routeId = routeId,
                            routeName = routeName,
                            busStatusText = busStatusText,
                            lastPingAtMs = lastPingAtMs,
                            villagesCount = villagesCount,
                            etaStatusText = etaStatusText,
                        )
                    }
                    _routes.postValue(list)
                }
            }

            override fun onCancelled(error: DatabaseError) {
                // Keep mock data if Firebase fails
            }
        }

        refs.routes().addValueEventListener(listener!!)
    }

    private fun getMockRoutes(): List<RouteSummary> {
        return listOf(
            RouteSummary(
                routeId = "tumakuru_sira",
                routeName = "Tumakuru → Sira Route",
                busStatusText = "Bus currently near Kallambella",
                lastPingAtMs = System.currentTimeMillis() - 120000,
                villagesCount = 4,
                etaStatusText = "ETA to Sira: 15 mins"
            ),
            RouteSummary(
                routeId = "hassan_belur",
                routeName = "Hassan → Belur Route",
                busStatusText = "No live status yet",
                lastPingAtMs = 0,
                villagesCount = 5,
                etaStatusText = "ETA: waiting for pings"
            ),
            RouteSummary(
                routeId = "mandya_maddur",
                routeName = "Mandya → Maddur Route",
                busStatusText = "No live status yet",
                lastPingAtMs = 0,
                villagesCount = 5,
                etaStatusText = "ETA: waiting for pings"
            )
        )
    }

    fun stopListeningRoutes() {
        listener?.let { refs.routes().removeEventListener(it) }
        listener = null
    }
}
