# Grama-Yatri (Mobility) — MASTER CURSOR AI PROMPT

Build a complete Android application named **“Grama-Yatri”** using **Android Studio + Kotlin + XML + Firebase Realtime Database + MVVM Architecture**.

The app is a **Community-Powered Rural Bus Tracking System** for Karnataka villages.

The idea:

“Village buses are unpredictable. Students, workers, and villagers often miss buses and wait hours for the next one. Grama-Yatri allows passengers themselves to update bus movement in real time by sending live pings. The app calculates ETA for upcoming villages and creates a live timetable powered by the community.”

The app should be lightweight, low-data usage, fast, and optimized for rural network conditions.

---

## TECH STACK

Use:

- Kotlin
- XML Layouts (NOT Jetpack Compose)
- MVVM Architecture
- Firebase Realtime Database
- Firebase Cloud Messaging (FCM)
- RecyclerView
- Material Design
- ViewBinding
- Navigation Component
- LiveData
- Retrofit (optional)
- SharedPreferences
- ConstraintLayout

Minimum SDK: 24

---

## CORE FEATURES

### 1. SPLASH SCREEN

Create a modern splash screen containing:

- App logo
- App name:
  “Grama-Yatri”
- Subtitle:
  “Community Powered Rural Mobility”

Add fade-in animation.
Navigate to Home Screen after 2–3 seconds.

Theme colors:

- Green
- White
- Blue
- Rural transport inspired UI

---

### 2. HOME DASHBOARD

Create a lightweight dashboard showing:

- Current route status
- Search route
- Nearby bus routes
- Active buses today
- Emergency alerts

Use RecyclerView cards.

Each route card should display:

- Route Name
- Bus Status
- Last Ping Time
- Number of villages
- ETA Status

Example:
“Tumakuru → Sira Route”
“Bus currently near Kallambella”

---

### 3. ROUTE VIEW SCREEN

Create a detailed route screen using:

- Vertical Timeline View OR Stepper UI

Display:

- Village stops list
- Estimated arrival time
- Current bus position
- Last updated by
- Delay status

Example:

1. Tumakuru
2. Kora
3. Kallambella
4. Sira

Highlight current stop.

Show:
“ETA to Sira: 15 mins”

---

### 4. COMMUNITY BUS PING FEATURE

This is the main feature.

Users can press:

- “I Am On The Bus”
- “Bus Just Passed Me”
- “Bus Reached This Stop”

When pressed:

- Upload timestamp
- Upload stop name
- Upload reporter name
- Update Firebase Realtime Database instantly

All users should receive updates in real time.

---

### 5. LIVE ETA CALCULATION

Implement ETA logic.

Each route contains:

- List of villages
- Average travel time between villages

Example:

- Tumakuru → Kora = 10 mins
- Kora → Kallambella = 15 mins

When a ping occurs:

- Automatically calculate ETA for all next villages
- Update UI instantly

Use Kotlin logic layer for calculations.

---

### 6. USER REPORT SOURCE

Every update must show:

“Reported by Ravi”
“Updated 2 mins ago”

Store:

- Username
- Time
- Stop location

Display credibility indicators.

---

### 7. BUS CANCELLATION ALERT SYSTEM

Allow users to report:

- Bus canceled
- Bus delayed
- Strike
- Breakdown

Push notification should appear using Firebase Cloud Messaging.

Example notification:

“Morning Sira Bus canceled today.”

---

### 8. FIREBASE IMPLEMENTATION

Use Firebase Realtime Database.

Create nodes for:

- Routes
- Stops
- LivePings
- Alerts
- Users

Database should sync instantly.

Handle offline caching.

---

### 9. LOW DATA & FAST UI REQUIREMENTS

Optimize app for rural conditions:

- Minimal API calls
- Lightweight images
- Fast RecyclerView loading
- Offline support
- Low memory usage

Use placeholders instead of heavy graphics.

---

### 10. LOGIN SYSTEM

Simple authentication:

- Mobile Number Login
  OR
- Name + Village login

Keep authentication simple.

Store locally using SharedPreferences.

---

### 11. PROFILE SCREEN

Create profile page showing:

- User name
- Village
- Reports submitted
- Trust score
- Favorite route

Add badge system:

- Active Reporter
- Trusted Passenger
- Early Bird

---

### 12. DARK MODE SUPPORT

Implement:

- Light Mode
- Dark Mode

Persist settings.

---

### 13. OFFLINE SUPPORT

If internet is unavailable:

- Show last known ETA
- Cache recent routes
- Queue ping updates for later sync

---

### 14. SAMPLE ROUTES DATA

Generate sample Karnataka rural routes:

1. Tumakuru → Sira
2. Hassan → Belur
3. Mandya → Maddur
4. Chitradurga → Hiriyur
5. Shivamogga → Sagar

Each route should contain:

- 5–10 villages
- Avg travel times
- Simulated live bus status

---

### 15. FIREBASE DATABASE STRUCTURE

Generate proper Firebase structure:

routes/
route_id/
stops/
livePings/
alerts/
users/

Include example JSON structure.

---

### 16. UI DESIGN REQUIREMENTS

Design style:

- Minimal
- Clean
- Rural-friendly
- Low bandwidth optimized

Use:

- Rounded cards
- Timeline indicators
- Green-blue gradients
- Big readable fonts
- Accessibility-friendly design

---

### 17. REQUIRED SCREENS

Generate complete screens:

1. Splash Screen
2. Login Screen
3. Home Dashboard
4. Route Details
5. Live Timeline Screen
6. Alert Screen
7. Profile Screen
8. Settings Screen

---

### 18. MVVM ARCHITECTURE

Generate proper architecture:

- activities
- fragments
- adapters
- models
- repositories
- viewmodels
- firebase
- utils

Use clean coding practices.

---

### 19. ERROR HANDLING

Handle properly:

- No internet
- Firebase failure
- Invalid route
- Empty ETA
- App crashes
- Duplicate reports

Use Toasts/Snackbars.

---

### 20. EXTRA GEN AI FEATURE

Add optional GenAI-inspired feature:

“Smart Delay Prediction”

If multiple users report delay:
Show AI-style prediction:

“Bus likely delayed by 20 mins due to traffic.”

Simulate AI logic if API unavailable.

---

### 21. SUCCESS CRITERIA IMPLEMENTATION

Ensure:

1. Live ETA updates instantly for all users
2. Reporter source is displayed
3. Firebase sync works correctly
4. UI is extremely lightweight and fast
5. Timeline updates smoothly
6. Notifications work correctly
7. Offline-first behavior is robust (cached routes + queued pings)

---

### 22. OUTPUT REQUIREMENTS

Generate:

- Complete Kotlin code
- XML layouts
- Firebase integration
- MVVM implementation
- RecyclerView adapters
- Timeline View implementation
- ETA logic
- FCM notification setup
- Gradle dependencies
- Manifest permissions
- Sample data
- Comments in code

Also generate:

- README.md
- Firebase setup guide
- Architecture explanation
- Installation steps

---

### 23. FINAL EXPECTATION

The final app should feel like:

“A real-world rural mobility startup app designed for Karnataka villages.”

It should look professional enough for:

- College project
- Smart India Hackathon
- Internship showcase
- Resume project
- GitHub portfolio

---

## HOW TO USE IN CURSOR

Paste the full prompt.

Then ask Cursor step-by-step:

1. “Generate complete project structure first”
2. “Generate all XML layouts”
3. “Generate Firebase integration”
4. “Generate ETA calculation logic”
5. “Generate Timeline UI”
6. “Generate Live Update system”
7. “Connect all screens”
8. “Fix all Gradle and import issues”

This gives cleaner and more stable code generation.

