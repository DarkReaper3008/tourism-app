# Technical Requirements Document (TRD)

**Project:** Travel Shield — Android App  
**Version:** 1.0 (Demo Mode)  
**GitHub:** https://github.com/DarkReaper3008/tourism-app

---

## 1. Architecture

- **Pattern:** Clean Architecture + MVVM (state repository pattern for Demo Mode)
- **UI Layer:** Jetpack Compose, Material 3, Navigation Compose
- **State Layer:** `DemoStateRepository` — single source of truth backed by `SharedPreferences`
- **Persistence:** Android `SharedPreferences` (offline-first, survives restarts)
- **Navigation:** Single `NavHost` in `MainActivity` with 13 routes
- **Dependency Injection:** Manual (repository passed as constructor parameter) — lightweight, no Dagger/Hilt needed for Demo Mode
- **Async:** Kotlin Coroutines not required (all operations are local/instant in Demo Mode)

---

## 2. Build Configuration

| Setting | Value |
|---------|-------|
| Root project name | TravelShield |
| Application ID | `com.tourism.app` |
| Display name | Travel Shield |
| Version | 1.0.0-demo (versionCode 1) |
| minSdk | 24 (Android 7.0) |
| compileSdk / targetSdk | 35 |
| Java / Kotlin target | 17 |
| Language | Kotlin 2.0.21 |
| UI Toolkit | Jetpack Compose (Compose BOM 2024.12.01) |
| Code shrinker | R8 enabled for release builds only (`isMinifyEnabled = true`) |
| Serialization | Gson 2.10.1 (for SharedPreferences object serialization) |
| Gradle | 8.10.2 (wrapper committed) |

---

## 3. Tech Stack

| Component | Library | Purpose |
|-----------|---------|---------|
| UI | Jetpack Compose + Material 3 | Declarative UI, theming |
| Navigation | Navigation Compose 2.8.5 | 13-route NavHost |
| Local storage | SharedPreferences + Gson | Offline Demo Mode persistence |
| Icons | Material Icons Extended | Placeholder vector icons |
| Build | AGP 8.7.3 + Gradle 8.10.2 | Compilation and CI/CD |

---

## 4. Brand Palette (Mockup-Matched)

| Token | Hex | Usage |
|-------|-----|-------|
| Navy | #0B2545 | Splash/hero overlays, logo backdrop, closing banner |
| Action Blue | #1A6FE8 | Primary buttons, active tabs/filter chips, highlights |
| Action Blue Dark | #1254B3 | Pressed states, gradient endpoints |
| Action Blue Soft | #E7F1FC | Light backgrounds, chips |
| Screen Background | #F5F7FA | App background |
| Card Surface | #FFFFFF | Card backgrounds |
| Border Soft | #E1E8F0 | Card borders, dividers |
| Primary Text | #142133 | Headlines, body text |
| Secondary Text | #607085 | Captions, muted text |
| Confirmed Badge BG | #E4F6EC | Confirmed status background |
| Confirmed Badge Text | #1E8E5A | Confirmed status text |
| Rating Amber | #F5A623 | Rating stars |
| Deal Red | #D93F3C | Deal codes, discount badges |

---

## 5. Route Map (13 Screens)

| Route | Screen | Bottom Nav | Persistence |
|-------|--------|------------|-------------|
| `welcome` | Splash / Launch | Hidden | — |
| `sign_up` | Create Account | Hidden | SharedPreferences (name, phone) |
| `verify` | Verify Phone & Profile | Hidden | SharedPreferences (OTP, profile toggles) |
| `explore` | Search Your Destination | Visible | SharedPreferences (search prefs) |
| `stay` | Book Your Stay | Hidden | SharedPreferences (bookings) |
| `transport` | Find Your Transport | Hidden | SharedPreferences (bookings) |
| `rent` | Vehicle Rentals | Hidden | SharedPreferences (bookings) |
| `places` | Explore Places & Activities | Hidden | SharedPreferences (itinerary) |
| `itinerary` | Build Your Itinerary | Visible | SharedPreferences (itinerary items) |
| `deals` | Get Deals & Discounts | Visible | Clipboard (copied codes) |
| `bookings` | Manage Your Bookings | Visible | SharedPreferences (bookings, cancellations) |
| `trip_ready` | Enjoy Your Trip! | Hidden | — |
| `safety` | Travel Shield Safety Hub | Visible | SharedPreferences (docs, emergency contacts, sharing) |

---

## 6. Demo Mode Local Persistence

`DemoStateRepository` manages all on-device state via `SharedPreferences` (`travelshield_demo` preferences file):

- **Auth:** isSignedUp, userName, userPhone, otpVerified
- **Profile:** profilePhotoAdded, travelPreferencesAdded, locationSet
- **Itinerary:** List of `ItineraryItem` (day, time, title, subtitle, completed)
- **Bookings:** List of `BookingItem` (title, subtitle, price, status, dateRange)
- **Documents:** List of `DocItem` (title, subtitle, checked)
- **Safety:** emergencyContactName/Phone/Relation, trustedContactSharing

All changes are saved immediately via `SharedPreferences.Editor.apply()` and restored on app launch.

---

## 7. CI/CD — GitHub Actions APK Build

**Workflow:** `.github/workflows/android-ci.yml`

**Triggers:** Push/PR to `master`, manual `workflow_dispatch`

**Steps:**
1. Checkout repository (`actions/checkout@v4`)
2. Set up JDK 17 (Temurin) (`actions/setup-java@v4`)
3. Set up Gradle 8.10.2 (`gradle/actions/setup-gradle@v4`)
4. Grant execute permission for `gradlew`
5. Run `./gradlew assembleDebug --no-daemon`
6. Upload `app/build/outputs/apk/debug/app-debug.apk` as GitHub Actions artifact (`actions/upload-artifact@v4`, 30-day retention)

**Artifact:** Downloadable from the GitHub Actions run page under "app-debug-apk".

**Security:** No keystores, `.env` secrets, or build outputs committed to the repository.

---

## 8. Modules & File Layout

```
app/src/main/java/com/tourism/app/
  MainActivity.kt                    # NavHost + all 13 routes
  ui/
    theme/
      Theme.kt                       # Brand palette, Material3 theme
    components/
      Components.kt                  # Buttons, cards, search, inputs, chips, etc.
      BottomNav.kt                   # Bottom navigation bar, tabs
    screens/
      WelcomeScreen.kt               # Step 1
      SignUpScreen.kt                # Step 2
      VerifyScreen.kt                # Step 3
      ExploreScreen.kt               # Step 4
      StayScreen.kt                  # Step 5
      TransportScreen.kt             # Step 6
      RentScreen.kt                  # Step 7
      PlacesScreen.kt                # Step 8
      ItineraryScreen.kt             # Step 9
      DealsScreen.kt                 # Step 10
      BookingsScreen.kt              # Step 11
      TripReadyScreen.kt             # Step 12
      SafetyScreen.kt                # Step 13 (Safety Hub)
  data/
    DemoModels.kt                    # Data models + seeded demo data
    DemoStateRepository.kt           # Offline state repository (SharedPreferences)
  ui/Routes.kt                       # Route constants
```

---

## 9. CI Pitfalls & Mitigations

| Pitfall | Mitigation |
|---------|------------|
| Kotlin 2.0 Compose compiler not declared | `org.jetbrains.kotlin.plugin.compose` in version catalog + root + app build files; no deprecated `composeOptions` |
| AGP 8.7.3 + Gradle version mismatch | Gradle 8.10.2 wrapper committed; CI uses matching version |
| Missing `gradlew` executable | `chmod +x gradlew` step in CI |
| No local Android SDK for verification | CI compiles via GitHub Actions; local verification requires Android Studio |
| R8 minification breaking debug | Enabled only for release builds; debug builds unaffected |

---

**Related:** [PRD.md](./PRD.md) | [README.md](./README.md) | [ERRORS.md](./ERRORS.md)