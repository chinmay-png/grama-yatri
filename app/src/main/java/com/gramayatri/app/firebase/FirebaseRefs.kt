package com.gramayatri.app.firebase

import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class FirebaseRefs(private val db: FirebaseDatabase = FirebaseDatabase.getInstance()) {
    fun routes(): DatabaseReference = db.getReference(FirebasePaths.ROUTES)
    fun route(routeId: String): DatabaseReference = routes().child(routeId)
    fun stops(routeId: String): DatabaseReference = route(routeId).child(FirebasePaths.STOPS)
    fun livePings(routeId: String): DatabaseReference = route(routeId).child(FirebasePaths.LIVE_PINGS)
    fun alerts(): DatabaseReference = db.getReference(FirebasePaths.ALERTS)
    fun users(): DatabaseReference = db.getReference(FirebasePaths.USERS)
}

