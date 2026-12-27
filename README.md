# Travel Shield — Android App

A **$0-upfront, offline-first** native Android travel aggregator built with **Kotlin, Jetpack Compose, and Material 3**. The app covers the full travel lifecycle: discover destinations, book stays/transport/rentals, build itineraries, claim partner deals, manage bookings, and access a safety hub — all in **Demo Mode** with no live network calls and no required API keys.

**GitHub:** https://github.com/DarkReaper3008/tourism-app

---

## 🧪 Demo Mode

The app runs entirely offline. All data is persisted locally via `SharedPreferences` and survives app restarts. No Supabase, Stripe, or OpenRouteService keys are required.

- **Demo phone:** `+91 98765 43210`
- **Demo OTP:** `472915`
- **Demo destination:** Goa

---

## 📱 Tech Stack

| Layer | Tool |
|-------|------|
| Language | Kotlin 2.0.21 |
| UI | Jetpack Compose + Material 3 |
| Navigation | Navigation Compose 2.8.5 |
| Local storage | SharedPreferences + Gson |
| Icons | Material Icons Extended (placeholder vectors) |
| Build | AGP 8.7.3 + Gradle 8.10.2 |
| minSdk / targetSdk | 24 / 35 |

---

## 🎨 Brand Palette

| Token | Hex | Usage |
|-------|-----|-------|
| Navy | #0B2545 | Hero banners, logo backdrop |
| Action Blue | #1A6FE8 | Primary buttons, active chips |
| Action Blue Dark | #1254B3 | Pressed states |
| Background | #F5F7FA | App background |
| Card | #FFFFFF | Card surfaces |
| Border | #E1E8F0 | Card borders |
| Primary Text | #142133 | Headlines |
| Secondary Text | #607085 | Captions |
| Confirmed Badge | #E4F6EC / #1E8E5A | Confirmed status |
| Rating Amber | #F5A623 | Rating stars |
| Deal Red | #D93F3C | Deal codes, discounts |

---

## 🗺 Route Map (13 Screens)

| Route | Screen | Bottom Nav |
|-------|--------|------------|
| `welcome` | Splash / Launch | Hidden |
| `sign_up` | Create Account | Hidden |
| `verify` | Verify Phone & Profile | Hidden |
| `explore` | Search Your Destination | Visible |
| `stay` | Book Your Stay | Hidden |
| `transport` | Find Your Transport | Hidden |
| `rent` | Vehicle Rentals | Hidden |
| `places` | Explore Places & Activities | Hidden |
| `itinerary` | Build Your Itinerary | Visible |
| `deals` | Get Deals & Discounts | Visible |
| `bookings` | Manage Your Bookings | Visible |
| `trip_ready` | Enjoy Your Trip! | Hidden |
| `safety` | Travel Shield Safety Hub | Visible |

---

## 🛠 Build & Run (Android Studio)

This machine has no local JDK/Android SDK. Open the project in **Android Studio** (Hedgehog or newer) to compile and run:

1. Clone: `git clone https://github.com/DarkReaper3008/tourism-app.git`
2. Open `D:\opencode` (or cloned path) in Android Studio
3. Sync Gradle and run on an emulator or physical device (API 24+)

---

## 🚀 CI/CD — Download Debug APK

GitHub Actions builds a debug APK on every push/PR to `master` and on manual dispatch.

1. Go to the **Actions** tab on GitHub
2. Select the **Android CI** workflow run
3. Download the **app-debug-apk** artifact
4. Install `app-debug.apk` on any Android device (API 24+)

**Workflow file:** `.github/workflows/android-ci.yml`

---

## 🛡️ Safety Principle

> **Travel Shield is not a replacement for police, hospitals, emergency responders, insurance companies, or professional services.**

Displayed prominently on the Safety Hub screen.

---

## 📄 License

MIT License.

---

**Related:** [PRD.md](./PRD.md) | [TRD.md](./TRD.md) | [ERRORS.md](./ERRORS.md)