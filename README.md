# Tourism Aggregator — Android App

A **$0-upfront** native Android app that aggregates tourism sectors: places to visit, stays, transport options, and activities. Users can discover destinations, get directions, book stays/activities, and pay via integrated payment portals linked to partner establishments.

> 🧪 **Demo Mode:** The app currently runs in demo mode with placeholder data and no live API connections. Copy `.env.example` to `.env` and set `DEMO_MODE=true` to use mock data. Replace keys with real provider credentials when you're ready to go live.

> 🚧 Replace `[YOUR-USERNAME]` and `[YOUR-REPO-NAME]` with your actual GitHub details.

## 🔗 GitHub

- **Repository:** https://github.com/DarkReaper3008/tourism-app
- **Issues / Bug reports:** https://github.com/DarkReaper3008/tourism-app/issues
- **Projects / Roadmap:** https://github.com/DarkReaper3008/tourism-app/projects

## 📱 Tech Stack

| Layer | Tool / Repo | Notes |
|-------|-------------|-------|
| Language | Kotlin | Official Android language |
| UI | Jetpack Compose + Material 3 | Declarative UI, no XML |
| Navigation | Navigation Compose | Type-safe screen routing |
| Dependency Injection | Hilt (`google/hilt`) | Reduces boilerplate |
| Local Database | Room (`androidx/room`) | Offline-first data |
| Networking | Retrofit + Kotlinx Serialization | API calls & JSON |
| Images | Coil (`coil-kt/coil`) | Image loading & caching |
| Maps | OpenStreetMap + OSMDroid / MapLibre | Free alternative to Google Maps |
| Directions | OpenRouteService / OSRM | Geocoding & routing |
| Backend / Auth | Supabase (free tier) | Postgres, Auth, Storage |
| Payments | Stripe / Stripe Connect | Per-transaction pricing, $0 monthly |
| Error tracking | Sentry (free tier) | Optional crash reporting |
| Docs / AI context | Context 7 (`upstash/context7`) | Up-to-date API docs for agents |

## 📂 Folder Structure

```
/docs               # PRD, TRD, error logs, architecture decisions
/src                # Android source code (Kotlin + Compose)
  /main
    /java/com/tourism/app
      /ui           # Compose screens & components
      /domain       # Use cases & business logic
      /data         # Repositories, Room entities, Retrofit services
      /di           # Hilt modules
    /res            # Values, themes, icons
.env.example        # Copy to .env and fill in secrets
.gitignore          # Git ignore rules for Android
```

## 🚀 Getting Started

1. Clone the repo:
   ```bash
   git clone https://github.com/DarkReaper3008/tourism-app.git
   cd [YOUR-REPO-NAME]
   ```

2. Copy environment template:
   ```bash
   copy .env.example .env
   # Edit .env and add your API keys
   ```

3. Open in **Android Studio** (Hedgehog or newer recommended).

4. Sync Gradle and run on an emulator or physical device.

## 📜 Documentation

- [Product Requirements Document (PRD)](./PRD.md)
- [Technical Requirements Document (TRD)](./TRD.md)
- [Known Errors & Fixes](./ERRORS.md)

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/your-feature`)
3. Commit your changes (`git commit -m "feat: add ..."`)
4. Push to the branch (`git push origin feature/your-feature`)
5. Open a Pull Request

## 📄 License

MIT License — see [LICENSE](./LICENSE) for details.

---

**Disclaimer:** Replace all `[YOUR-USERNAME]` and `[YOUR-REPO-NAME]` placeholders with your actual GitHub details before publishing.