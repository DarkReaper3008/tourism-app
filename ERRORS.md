# Known Errors & Fixes

**Project:** Travel Shield — Android App  
**GitHub:** https://github.com/DarkReaper3008/tourism-app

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

### [26-12-28] Gradle sync fails: "SDK location not found"

**Symptom:** Android Studio shows `SDK location not found.`

**Cause:** Android SDK not installed or `local.properties` missing.

**Fix:**
1. Install Android SDK via Android Studio SDK Manager.
2. Create `local.properties` in project root:
   ```
   sdk.dir=C:\\Users\\<YOUR-USER>\\AppData\\Local\\Android\\Sdk
   ```
3. Sync project.

**Prevention:** Keep `local.properties` in `.gitignore`; never commit it.

---

### [26-12-28] Kotlin 2.0 Compose compiler compatibility

**Symptom:** Compilation fails with Compose compiler version mismatch or `composeOptions` not recognized.

**Cause:** Kotlin 2.0+ bundles the Compose compiler in the `org.jetbrains.kotlin.plugin.compose` plugin. The deprecated `composeOptions { kotlinCompilerExtensionVersion }` block is no longer needed and may conflict.

**Fix:**
- Declare `kotlin-compose` plugin in `gradle/libs.versions.toml` and apply in `app/build.gradle.kts`.
- Do **not** add `composeOptions` in `android { }`.
- Ensure Compose BOM version is compatible with Kotlin 2.0.21 (using `composeBom = "2024.12.01"`).

**Prevention:** Use the version catalog for all Compose/Kotlin versions; avoid mixing alpha/stable Compose artifacts.

---

### [26-12-28] GitHub Actions assembleDebug fails

**Symptom:** CI build fails during Gradle setup or compilation.

**Cause:** Gradle wrapper version mismatch with AGP 8.7.3; missing `gradlew` execute permission; JDK version mismatch.

**Fix:**
- Commit `gradle/wrapper/gradle-wrapper.properties` with Gradle 8.10.2.
- Add `chmod +x gradlew` step in CI.
- Use `actions/setup-java@v4` with Temurin JDK 17.
- Use `gradle/actions/setup-gradle@v4` with `gradle-version: 8.10.2`.

**Prevention:** Keep wrapper Gradle version aligned with AGP requirements; test CI via `workflow_dispatch`.

---

### [26-12-28] PowerShell `&&` command chaining not supported

**Symptom:** `git add . && git commit ...` fails with "The token '&&' is not a valid statement separator."

**Cause:** PowerShell does not support `&&` as a command separator.

**Fix:** Run commands separately:
```powershell
git add .
git commit -m "message"
```

**Prevention:** Use separate lines or `; ` (semicolon) in PowerShell, or use Git Bash.

---

## 2. Compose / UI Errors

### [26-12-28] Compose preview not showing

**Symptom:** `@Composable` preview renders blank or fails to load.

**Cause:** Missing Compose BOM or tooling dependency.

**Fix:** Ensure `androidx.compose.ui.tooling` is in `debugImplementation` and `androidx.compose.ui.tooling.preview` in `implementation`.

**Prevention:** Pin Compose BOM version; keep tooling dependencies aligned.

---

## 3. Navigation Errors

### [26-12-28] NavHost route not found

**Symptom:** `IllegalDestinationException` when navigating to a route.

**Cause:** Route string mismatch between `Routes.kt` and `NavHost` `composable()` declarations.

**Fix:** Keep all route constants in `Routes.kt` and reference them consistently across screens and `MainActivity.kt`.

**Prevention:** Use `Routes` object constants everywhere; never hardcode route strings.

---

## Template to add your own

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