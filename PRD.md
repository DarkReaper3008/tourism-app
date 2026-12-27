# Product Requirements Document (PRD)

**Project:** Travel Shield — Android App  
**Version:** 1.0 (Demo Mode)  
**Status:** Active Development  
**GitHub:** https://github.com/DarkReaper3008/tourism-app

---

## 1. Overview

Travel Shield is a **$0-upfront, offline-first** native Android application that aggregates multiple tourism sectors into one place:

- **Where to go** — places of interest, landmarks, attractions
- **Where to stay** — hotels, resorts, homestays
- **How to get there** — flights, trains, buses with directions
- **What to do** — activities, tours, experiences

The app follows a **12-step booking and itinerary aggregator flow** plus an integrated **Safety Hub** (13th screen). It runs entirely in **Demo Mode** with offline mock data — zero live network calls, zero required API keys (Supabase, Stripe, OpenRouteService).

Partner establishments are linked via a **commission/affiliate model**: Travel Shield earns a commission when users book through partner offers. No payment processing happens inside the app in Demo Mode.

---

## 2. Pitch Deck Alignment

The app implements the **"Smart Travel Safety & Assistance Platform"** pitch deck concept:

| Pitch Deck Element | App Implementation |
|-------------------|-------------------|
| ₹2,00,000 initial budget | ₹70k MVP/dev, ₹25k security/hosting, ₹20k UI/UX, ₹30k marketing, ₹25k testing/pilot, ₹30k legal/admin/contingency |
| Freemium pricing tiers | Free (₹0), Premium Monthly (₹99/month), Premium Annual (₹799/year), Institutional Custom — tagged as planning assumptions pending user testing |
| Illustrative revenue | 2,000 subscribers × ₹70 ARPU = ₹1,40,000/month or ₹16,80,000/year |
| Safety-first positioning | Integrated Safety Hub with emergency contacts, document vault, alerts, and mandatory disclaimer |
| Partner commission model | Deals screen with partner promo codes; Travel Shield earns commission on partner bookings |

---

## 3. Objectives

| Goal | Success Metric |
|------|----------------|
| Launch MVP on Android with <$0 monthly cost | Debug APK produced via GitHub Actions; installable on any Android device |
| Run entirely offline in Demo Mode | Zero live API calls; all data persisted via SharedPreferences |
| Cover 3+ tourism sectors in Goa demo dataset | Stays, transport, rentals, places, activities, deals |
| 12-step flow + Safety Hub | All 13 screens navigable end-to-end |
| Safety disclaimer prominently displayed | Mandatory safety principle shown on Safety Hub |

---

## 4. Target Users

- **Tourists / travelers** planning trips to Goa (demo destination)
- **Budget-conscious travelers** seeking free discovery and booking tools
- **Partner establishments** (hotels, transport, rentals, activity providers) seeking visibility via commission model
- **Safety-conscious travelers** needing emergency contacts and document checklist

---

## 5. Core Features (12-Step Flow + Safety Hub)

| Step | Route | Screen | Key Interactions |
|------|-------|--------|-----------------|
| 1 | `welcome` | Splash / Launch | Gradient hero banner, Get Started / Log In, demo-mode badge |
| 2 | `sign_up` | Create Account | Name, email, +91 phone, password; alternative sign-up chips; tip card |
| 3 | `verify` | Verify Phone & Profile | 6-digit OTP (sample 472915), 45s resend timer, profile toggles |
| 4 | `explore` | Search Your Destination | Search card (Goa, dates, travellers), category strip, popular destinations, quick access |
| 5 | `stay` | Book Your Stay | Filter chips (All/Hotels/Resorts/Homestays), demo listings, Select → confirmed booking |
| 6 | `transport` | Find Your Transport | Mode tabs (Flights/Trains/Buses), seeded carriers, Book → confirmed booking |
| 7 | `rent` | Vehicle Rentals | Bike/Car tabs, seeded vehicles, multi-day total, Book → confirmed booking |
| 8 | `places` | Explore Places & Activities | Filter chips (All/Beaches/Forts/Nature/Heritage), Add to Itinerary |
| 9 | `itinerary` | Build Your Itinerary | Day 1/2/3 tabs, seeded Day 1 timeline, + Add Activity, Trip Ready |
| 10 | `deals` | Get Deals & Discounts | Filter chips, promo cards with copy-to-clipboard codes, how-it-works |
| 11 | `bookings` | Manage Your Bookings | Upcoming/Past tabs, booking details dialog, modify/cancel, Trip Summary |
| 12 | `trip_ready` | Enjoy Your Trip! | Closing banner, category strip, back to Explore/Bookings/Safety |
| 13 | `safety` | Safety Hub | Trip profile, emergency contacts, doc vault, alerts, checklist, freemium teaser, disclaimer |

---

## 6. Demo Data (Goa Dataset)

**Demo Mode disclaimer:** All prices, ratings, and carrier names are sample/illustrative values.

**Stays (₹/night):**
- Taj Exotica Resort & Spa — Hotel — Baga Beach, Goa — ₹8,500 — 4.6 ★ (2.4k reviews)
- The Lalit Golf & Spa Resort — Resort — Candolim, Goa — ₹6,800 — 4.4 ★ (1.8k reviews)
- Siolim House Homestay — Homestay — Siolim, Goa — ₹2,500 — 4.7 ★ (512 reviews)

**Transport (Mumbai → Goa):**
- Flights: IndiGo 06:45–08:20 (₹4,999), Air India 10:15–12:00 (₹5,800), Vistara 14:30–16:10 (₹6,200)
- Trains: Rajdhani Express 07:10–13:40 (₹1,850), Shatabdi Express 08:30–14:15 (₹1,450), Intercity Express 15:00–21:20 (₹1,200)
- Buses: Volvo Sleeper 21:00–06:30 (₹1,200), ABC Travels 22:15–07:45 (₹950), RedBus Express 23:00–08:30 (₹850)

**Vehicle Rentals (₹/day):**
- Honda Activa (Bike) — ₹300 — 4.6 ★
- Royal Enfield Classic (Bike) — ₹700 — 4.8 ★
- Hyundai i20 (Car) — ₹2,000 — 4.5 ★

**Places (Goa):**
- Baga Beach (Beach, Free, 4.6 ★)
- Fort Aguada (Fort, ₹50 entry, 4.4 ★)
- Dudhsagar Falls (Nature, ₹100, 4.7 ★)
- Scuba Diving (Activity, ₹2,500, 4.8 ★)

**Deals:**
- DEMO-HOTEL40 — Up to 40% OFF selected hotels
- DEMO-BIKE20 — Flat 20% OFF bike rentals
- DEMO-ACT15 — Special activity offers

**Known data note:** The mockup demo data labels Taj Exotica at "Baga Beach" and The Lalit at "Candolim" — these are illustrative Goa location labels from the pitch deck mockup and may not reflect precise real-world geography. Vistara is listed as a demo flight carrier.

---

## 7. User Stories

| As a | I want to | So that |
|------|-----------|---------|
| Traveler | Search for stays in Goa | I can find a place to stay |
| Traveler | See transport options | I know how to get there |
| Traveler | Add places to itinerary | I can plan my day-by-day schedule |
| Traveler | Copy deal codes | I can use partner discounts at checkout |
| Traveler | View emergency contacts | I can access safety info offline |
| Partner | List my property | Travelers can discover and book me |
| Admin | Demo the full flow offline | Stakeholders can evaluate without API setup |

---

## 8. Non-Functional Requirements

- **Cost:** $0/month to run in Demo Mode (no cloud services required)
- **Platform:** Android (minSdk 24, targetSdk 35), Kotlin + Jetpack Compose + Material 3
- **Offline-first:** All data stored locally via SharedPreferences; survives app restarts
- **Persistence:** Sign-up, OTP verification, profile toggles, itinerary items, bookings, document checklist, emergency contacts, trusted contact sharing
- **Performance:** App launch <2s, smooth scrolling at 60fps
- **Accessibility:** Content descriptions on icons, sufficient contrast, scrollable layouts
- **Privacy:** No sensitive file uploads; document vault stores metadata-only checklist

---

## 9. Out of Scope (Demo MVP)

- Live network calls to Supabase, Stripe, OpenRouteService, or any external API
- In-app payment processing (Stripe Connect)
- iOS version
- Native Google Maps (uses emoji/placeholder visuals)
- Multi-language support
- Real document upload/encryption

---

## 10. Safety Principle (Mandatory)

> **Travel Shield is not a replacement for police, hospitals, emergency responders, insurance companies, or professional services.**

This disclaimer is displayed prominently on the Safety Hub screen.

---

**Related:** [TRD.md](./TRD.md) | [README.md](./README.md) | [ERRORS.md](./ERRORS.md)