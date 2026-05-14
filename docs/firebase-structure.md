# Firebase Realtime Database structure

Grama-Yatri uses Firebase Realtime Database with these top-level nodes:

```
routes/
  {routeId}/
    routeName: string
    villagesCount: number
    busStatusText: string
    etaStatusText: string
    lastPingAtMs: number
    stops/
      {stopId}/
        name: string
        sequence: number
    livePings/
      {pingId}/
        routeId: string
        stopId: string
        stopName: string
        reporterName: string
        reporterVillage: string
        pingType: string        # ON_BUS | PASSED_ME | REACHED_STOP
        createdAtMs: number

alerts/
  {alertId}/
    routeId: string
    title: string
    message: string
    severity: string           # INFO | WARNING | CRITICAL
    createdAtMs: number
    reportedBy: string

users/
  {userId}/
    name: string
    village: string
    reportsSubmitted: number
    trustScore: number
    favoriteRouteId: string?
```

## Offline support

Offline persistence is enabled in `GramaYatriApp` via:

- `FirebaseDatabase.getInstance().setPersistenceEnabled(true)`

