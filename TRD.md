# Technical Requirements Document (TRD)

**Project:** Tourism Aggregator — Android App  
**Version:** 1.0  
**GitHub:** https://github.com/DarkReaper3008/tourism-app

---

## 1. Architecture

- **Pattern:** Clean Architecture + MVVM (Model-View-ViewModel)
- **UI Layer:** Jetpack Compose, Material 3, Navigation Compose
- **Domain Layer:** Use cases, repository interfaces, domain models
- **Data Layer:** Room (local), Retrofit (remote), Supabase client, Repositories
- **Dependency Injection:** Hilt
- **Async / Concurrency:** Kotlin Coroutines + Flow

## 2. Tech Stack

| Component | Library / Repo | Version (approx.) | Purpose |
|-----------|----------------|-------------------|---------|
| Language | Kotlin | 1.9+ | App code |
| UI | Jetpack Compose | Latest stable | Declarative UI |
| Navigation | `androidx.navigation:navigation-compose` | Latest | Screen routing |
| DI | `google/hilt` | 2.50+ | Injection |
| Local DB | `androidx.room` | Latest | Offline storage |
| Networking | `square/retrofit` | Latest | REST API |
| JSON | `Kotlinx.serialization` | Latest | Model serialization |
| Images | `coil-kt/coil` | Latest | Image loading |
| Auth | Supabase Auth | — | Login / signup |
| Backend | Supabase (Postgres, Edge Functions) | Free tier | Database & logic |
| Maps | OSMDroid / MapLibre Native | — | Free map rendering |
| Directions | OpenRouteService API | Free tier | Geocoding + routing |
| Payments | Stripe Android SDK | — | In-app payments (Phase 2) |
| Crash reporting | Sentry | Free tier | Error tracking |
| Docs / AI context | Context 7 (`upstash/context7`) | — | Up-to-date API docs |

## 3. Module Structure (suggested)

```
app/
  src/main/java/com/tourism/app/
    di/               # Hilt modules (AppModule, NetworkModule, DatabaseModule)
    domain/
      model/          # Domain entities (Place, Stay, Activity, User, Booking)
      repository/     # Repository interfaces
      usecase/        # Use cases (GetPlaces, SearchActivities, BookStay)
    data/
      local/          # Room DAOs, entities, database
      remote/         # Retrofit services, Supabase client, DTOs
      repository/     # Repository implementations
      mapper/         # DTO <-> Domain model mappers
    ui/
      theme/          # Compose Material theme, colors, typography
      components/     # Reusable Compose components (cards, buttons, maps)
      screens/        # Compose screens (Home, Search, Detail, Booking, Profile)
      viewmodel/      # ViewModels with Hilt
      route/          # Navigation Compose routes
    util/             # Extensions, constants, error handling
  res/                # Values, drawables, navigation graph
```

## 4. Data Models (key entities)

### Place
```
id: UUID
name: String
description: String?
category: Enum (LANDMARK, PARK, MUSEUM, etc.)
address: String?
latitude: Double
longitude: Double
phone: String?
website: String?
images: List<String> (storage URLs)
rating: Float?
createdAt: Timestamp
updatedAt: Timestamp
isActive: Boolean
```

### Stay
```
id: UUID
placeId: UUID (FK)
type: Enum (HOTEL, HOSTEL, APARTMENT, CAMPSITE)
pricePerNight: Double?
amenities: List<String>
bookingUrl: String? (affiliate/partner link)
```

### Activity
```
id: UUID
placeId: UUID (FK)
durationMinutes: Int?
price: Double?
bookingUrl: String?
```

### Booking (Phase 2)
```
id: UUID
userId: UUID
itemType: Enum (STAY, ACTIVITY)
itemId: UUID
amount: Double
currency: String (e.g., USD)
status: Enum (PENDING, COMPLETED, FAILED, REFUNDED)
stripePaymentIntentId: String?
createdAt: Timestamp
```

## 5. API / Integration Layer

### Supabase
- **Tables:** `profiles`, `places`, `stays`, `activities`, `bookings`, `reviews`
- **Auth:** Email/password + OAuth (Google, Apple)
- **Storage:** Listing images (bucket: `listing-images`)
- **Edge Functions:** Optional serverless logic for webhook handling (Stripe)

### OpenRouteService
- Endpoints: Geocoding (address → coordinates), Directions (A → B)
- Rate limit: Free tier (requests per day)
- Required: API key in `.env`

### Stripe (Phase 2)
- Android SDK: Payment sheet or Payment Element
- Server: Stripe Connect for marketplace payouts (optional)

## 6. Navigation (Compose)

| Route | Screen | Args |
|-------|--------|------|
| `/home` | HomeScreen | — |
| `/search` | SearchScreen | query: String? |
| `/place/{id}` | PlaceDetailScreen | placeId: String |
| `/map` | MapScreen | — |
| `/booking/{id}` | BookingScreen | itemId: String, type: String |
| `/profile` | ProfileScreen | — |
| `/login` | LoginScreen | — |
| `/favorites` | FavoritesScreen | — |

## 7. State Management

- UI state exposed as Kotlin `Flow` or Compose `StateFlow`
- ViewModels scoped to navigation graph via Hilt
- Repository pattern abstracts local (Room) vs remote (Supabase/Retrofit)
- Offline-first: Read from Room first, sync from remote in background

## 8. Build Configuration

- **Min SDK:** 24 (Android 7.0)
- **Target SDK:** 34+
- **Compile SDK:** 34+
- **Build tool:** Gradle (Kotlin DSL)
- **Code shrinker:** R8 enabled for release builds (`isMinifyEnabled = true`)
- **Signing:** Debug keystore for dev; Play Store upload key for release

## 9. Testing Strategy

| Type | Tool | Coverage Goal |
|------|------|---------------|
| Unit | JUnit 5 + Kotlin Test | ViewModels, Use Cases, Mappers |
| UI | Compose UI Test | Key screens (Home, Detail, Booking) |
| Instrumented | Espresso | Navigation, auth flows |

## 10. CI/CD

- GitHub Actions workflow:
  1. Run Detekt/KtLint (static analysis)
  2. Run unit tests
  3. Assemble debug APK
  4. (Optional) Deploy to Firebase App Distribution / Google Play Internal Testing

## Demo Mode Configuration

When `DEMO_MODE=true` in `.env`:
- All data is served from local mock data (no network calls)
- Supabase client is not initialized
- Map uses static placeholder coordinates
- Payments are simulated (no Stripe calls)

When `DEMO_MODE=false`:
- Live Supabase, OpenRouteService, and Stripe integrations activate
- Real API keys required in `.env`

## 11. Security

- API keys stored in `.env` (never committed)
- Supabase Row Level Security (RLS) enabled on all tables
- No sensitive user data logged
- Stripe tokens handled via SDK, never raw card numbers

---

**Related:** [PRD.md](./PRD.md) | [ERRORS.md](./ERRORS.md) | [README.md](./README.md)