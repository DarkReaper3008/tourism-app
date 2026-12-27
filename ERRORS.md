# Known Errors & Fixes

**Project:** Tourism Aggregator — Android App  
**GitHub:** https://github.com/[YOUR-USERNAME]/[YOUR-REPO-NAME]

This file documents errors we've already solved so they are **not repeated**. When you encounter a new error, add it here using the format below.

---

## How to Log a New Error

Use this template:

```
### [YY-MM-DD] Error Title

**Symptom:** What you saw (crash, logcat output, build failure)

**Cause:** Root cause

**Fix:** What you changed (file, line, config)

**Prevention:** How to avoid it next time

**Links:** Related issue/PR/commit
```

---

## 1. Build / Gradle Errors

### [26-12-27] Gradle sync fails: "SDK location not found"

**Symptom:** Android Studio shows `SDK location not found. Define location with sdk.dir in the local.properties file or with an ANDROID_HOME environment variable.`

**Cause:** `local.properties` missing or Android SDK not installed.

**Fix:**
1. Install Android SDK via Android Studio SDK Manager.
2. Create `local.properties` in project root:
   ```
   sdk.dir=C:\\Users\\<YOUR-USER>\\AppData\\Local\\Android\\Sdk
   ```
3. Sync project.

**Prevention:** Keep `local.properties` in `.gitignore`; never commit it.

---

## 2. Compose / UI Errors

### [26-12-27] Compose preview not showing / blank preview

**Symptom:** `@Composable` preview renders blank or fails to load in Android Studio.

**Cause:** Missing Compose dependencies or wrong Compose BOM version mismatch.

**Fix:**
- Ensure `androidx.compose.bom:compose-bom` is in `libs.versions.toml` or `build.gradle`.
- Invalidate caches / restart Android Studio.

**Prevention:** Pin Compose BOM version; avoid mixing alpha/stable Compose artifacts.

---

## 3. Map / Location Errors

### [26-12-27] OpenStreetMap tiles not loading (blank map)

**Symptom:** Map shows grid/blank tiles instead of streets.

**Cause:** OSM tile server blocked requests due to missing user-agent or excessive requests.

**Fix:**
- Set a custom `user-agent` in OSMDroid/MapLibre config.
- Cache tiles locally; respect OSM tile usage policy.
- Consider MapTiler or Thunderforest free tier if OSM limits are hit.

**Prevention:** Do not abuse tile servers; implement offline map caching for production.

---

## 4. Auth / Supabase Errors

### [26-12-27] Supabase client initialization fails: "Missing API URL"

**Symptom:** App crashes on launch with Supabase error about missing supabase URL/key.

**Cause:** `.env` variables not loaded or missing from build config.

**Fix:**
- Add Supabase URL and anon key to `.env`.
- Load via `BuildConfig` or a secrets plugin (e.g., `gradle-secrets` or manual `buildConfigField`).

**Prevention:** Never hardcode keys; use `.env.example` as template.

---

## 5. Payment Errors

### [26-12-27] Stripe payment sheet not presenting

**Symptom:** Clicking "Pay" does nothing or throws `IllegalStateException`.

**Cause:** Stripe not initialized or missing publishable key in Android manifest / code.

**Fix:**
- Initialize Stripe in Application class or Activity `onCreate`.
- Verify publishable key is not test/live mismatched.

**Prevention:** Wrap Stripe calls in try/catch; log errors to Sentry.

---

## 6. Network Errors

### [26-12-27] Cleartext HTTP traffic not permitted

**Symptom:** `Cleartext HTTP traffic to [domain] not permitted` when calling Retrofit API.

**Cause:** Android blocks unencrypted HTTP by default (API 28+).

**Fix:**
- Use HTTPS for all production endpoints.
- For local development only, add `network_security_config.xml` with `cleartextTrafficPermitted="true"` and reference it in `AndroidManifest.xml`.

**Prevention:** Always use HTTPS in production; never ship cleartext config to release.

---

## 7. Room / Database Errors

### [26-12-27] Room schema mismatch / migration missing

**Symptom:** `IllegalStateException: A migration from 1 to 2 was required but not found.`

**Cause:** Entity changed but database version not incremented or migration not provided.

**Fix:**
- Increment `databaseVersion` in `@Database`.
- Provide `Migration` object or use `fallbackToDestructiveMigration()` for dev.

**Prevention:** Plan schema changes carefully; use migrations for production.

---

**Template to add your own:**

```
### [YY-MM-DD] <Error Title>

**Symptom:**  
**Cause:**  
**Fix:**  
**Prevention:**  
**Links:**  
```

---

**Related:** [PRD.md](./PRD.md) | [TRD.md](./TRD.md) | [README.md](./README.md)