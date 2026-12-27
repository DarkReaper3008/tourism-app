# Product Requirements Document (PRD)

**Project:** Tourism Aggregator — Android App  
**Version:** 1.0  
**Status:** Draft  
**GitHub:** https://github.com/DarkReaper3008/tourism-app

---

## 1. Overview

Build a **zero-cost-to-start** native Android application that brings together multiple tourism sectors into one place:

- Where to go (points of interest, landmarks, attractions)
- Where to stay (hotels, hostels, vacation rentals, campsites)
- How to get there (transport, directions, routes)
- What to do (activities, tours, experiences)

Users should be able to discover, explore, and book/pay through linked partner establishments.

## 2. Objectives

| Goal | Success Metric |
|------|----------------|
| Launch MVP on Android with <$0 monthly cost | App published to Google Play (or internal testing) |
| Cover 3+ tourism sectors per destination | 50+ listings in pilot city |
| Enable booking/payment flow | 10% conversion from view to partner redirect/checkout |
| Keep code maintainable and error-documented | <5 repeated bugs in first month |

### Demo Mode (Current)
The app runs in demo mode by default (`DEMO_MODE=true`). All listing data, map markers, and booking flows use mock placeholders. No live API calls are made. Switch to live mode by replacing the placeholder keys in `.env` with real provider credentials.

## 3. Target Users

- **Tourists / travelers** searching for local experiences
- **Budget-conscious travelers** who want free discovery tools
- **Partner establishments** (hotels, activity providers) seeking visibility
- **App admin** who curates and verifies listings

## 4. Core Features

### 4.1 Discovery & Search
- Browse destinations by category (stay, activity, landmark, transport)
- Search by city, region, or keyword
- Filter by price, rating, availability, and amenities
- Map-based view using OpenStreetMap (free tiles)

### 4.2 Listings
- Detail page per place/stay/activity:
  - Name, description, address, coordinates
  - Photos (stored in Supabase Storage or Cloudflare R2)
  - Operating hours, contact info, website link
  - Reviews & ratings
  - "Book now" / "Visit website" call-to-action

### 4.3 Directions & Routing
- Show route from user location to destination
- Integration with OpenRouteService or OSRM for directions
- Option to open in Google Maps / Waze / OsmAnd external apps

### 4.4 User Accounts
- Sign up / sign in (email + social via Supabase Auth)
- Save favorite listings
- View booking history

### 4.5 Payments & Booking (MVP Options)

**Option A — Directory / Affiliate (Recommended for $0 start)**
- App links out to partner's own booking site
- No payment processing on our side
- Earn affiliate commission (optional later)

**Option B — Marketplace (Phase 2)**
- In-app checkout via Stripe Connect
- Split payment between platform and partner
- Requires Stripe account verification

### 4.6 Admin / Content Management
- Add, edit, deactivate listings
- Approve partner submissions
- Basic analytics (views, clicks, conversions)

## 5. User Stories

| As a | I want to | So that |
|------|-----------|---------|
| Traveler | Search for hotels in a city | I can find a place to stay |
| Traveler | See a destination on a map | I know where it is and how to get there |
| Traveler | Click "Book now" | I can reserve through the partner |
| Partner owner | Submit my business listing | Tourists can find me |
| Admin | Verify a listing | Quality data is shown to users |
| Developer | Check ERRORS.md | I don't repeat the same bug twice |

## 6. Non-Functional Requirements

- **Cost:** $0/month to start (use free tiers only)
- **Platform:** Android (API 24+, Kotlin, Jetpack Compose)
- **Offline:** Basic listing data available offline via Room database
- **Performance:** App launch <2s, list scroll at 60fps
- **Accessibility:** TalkBack support, sufficient color contrast
- **Privacy:** No unnecessary data collection; GDPR-friendly where applicable

## 7. Out of Scope (MVP)

- iOS version
- Native Google Maps (paid; use OSM instead)
- In-app chat/messaging
- Multi-language (beyond English at launch)
- Dynamic pricing engine

## 8. Roadmap

| Phase | Timeline | Deliverable |
|-------|----------|-------------|
| Phase 1 | Weeks 1–4 | MVP: listings, map, OSM directions, auth, affiliate links |
| Phase 2 | Weeks 5–8 | Payments (Stripe Connect), favorites, booking history |
| Phase 3 | Weeks 9–12 | Admin dashboard, partner portal, reviews system |
| Phase 4 | Month 4+ | Push notifications, offline maps, iOS (Flutter/Compose Multiplatform) |

## 9. Risks

| Risk | Mitigation |
|------|------------|
| Map tile rate limits | Cache tiles; use OpenRouteService free tier wisely |
| Partner data quality | Admin verification step before publishing |
| Payment compliance | Start with affiliate links; add Stripe Connect later |
| Play Store fees | $25 one-time developer fee (unavoidable) |

---

**Related:** [TRD.md](./TRD.md) | [ERRORS.md](./ERRORS.md) | [README.md](./README.md)