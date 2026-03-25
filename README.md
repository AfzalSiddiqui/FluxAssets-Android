# flux-android-assets

**Centralized app resources for the Flux Android Design System.** All your strings, images, and icons — type-safe, localized, and multi-language ready.

`flux-android-assets` provides a **single source of truth** for all app-driven resources. Type-safe accessors and Material Icons mappings prevent typos and make refactoring safe. This separation keeps `flux-android-foundation` generic and fully app-independent.

---

## Features

- **Type-safe access** — Structured accessors with autocompletion, no raw strings
- **Multi-language support** — English and Arabic via Android `strings.xml`
- **RTL-ready** — Full support for Arabic, Hebrew, and other RTL languages
- **24 Material Icons** — Categorized icon references using Material Icons
- **Single source of truth** — All app resources in one module
- **Easy to extend** — Add new strings, images, or languages without modifying components

---

## Installation

```kotlin
// settings.gradle.kts
includeBuild("../flux-android-assets")
```

```kotlin
// build.gradle.kts
dependencies {
    implementation("com.fluxds:assets")
}
```

```kotlin
import com.fluxds.assets.strings.FluxStrings
import com.fluxds.assets.images.FluxImages
```

---

## Localized Strings (FluxStrings)

Access all app strings through type-safe accessors organized by feature:

### Categories

| Category | Keys |
|----------|------|
| **Common** | `ok`, `cancel`, `done`, `save`, `delete`, `edit`, `close`, `retry`, `loading`, `error`, `success` |
| **Auth** | `login`, `logout`, `signUp`, `email`, `password`, `forgotPassword` |
| **Dashboard** | `title`, `welcome` |
| **Payment** | `title`, `amount`, `pay`, `confirmPayment` |

### Usage

```kotlin
// Type-safe string access
val strings = FluxStrings(context)

Text(text = strings.common.ok)            // "OK"
Text(text = strings.auth.login)           // "Login"
Text(text = strings.payment.pay)          // "Pay"
Text(text = strings.dashboard.welcome)    // "Welcome"
```

### Supported Languages

| Language | Code | Direction | File |
|----------|------|-----------|------|
| English | `en` | LTR | `res/values/strings.xml` |
| Arabic | `ar` | RTL | `res/values-ar/strings.xml` |

Add new languages by creating a new `values-<code>/strings.xml` file in `res/`.

---

## Icon References (FluxImages)

Material Icons organized by category — all accessed as type-safe `ImageVector` properties:

| Category | Icons |
|----------|-------|
| **Navigation** | `home`, `profile`, `settings`, `notifications`, `search`, `back`, `forward` |
| **Editing** | `close`, `check`, `plus`, `minus`, `trash`, `edit`, `share` |
| **Media** | `heart`, `star` |
| **Status** | `warning`, `error`, `success`, `info` |
| **Financial** | `creditCard` |
| **Security** | `lock`, `eye`, `eyeSlash` |

### Usage

```kotlin
// Use with FluxIcon from flux-android-foundation
FluxIcon(
    imageVector = FluxImages.Navigation.home,
    size = FluxIconSize.MEDIUM
)

// Use directly with Compose Icon
Icon(
    imageVector = FluxImages.Status.success,
    contentDescription = "Success",
    tint = colors.success
)
```

---

## File Structure

```
flux-android-assets/
|-- settings.gradle.kts
|-- build.gradle.kts
|-- gradle.properties
|-- LICENSE
|-- README.md
+-- src/main/
    |-- AndroidManifest.xml
    |-- java/com/fluxds/assets/
    |   |-- strings/
    |   |   +-- FluxStrings.kt        (4 categories, 23 string keys)
    |   +-- images/
    |       +-- FluxImages.kt         (6 categories, 24 icon refs)
    +-- res/
        |-- values/
        |   +-- strings.xml           (English translations)
        +-- values-ar/
            +-- strings.xml           (Arabic translations)
```

---

## Adding New Resources

### Add a new string

1. Add the string to `res/values/strings.xml`:
   ```xml
   <string name="settings_title">Settings</string>
   ```
2. Add the accessor to `FluxStrings.kt`:
   ```kotlin
   object Settings {
       val title: String get() = context.getString(R.string.settings_title)
   }
   ```
3. Add translations to `res/values-ar/strings.xml`

### Add a new language

1. Create a new folder: `res/values-fr/`
2. Add `strings.xml` with all translated keys
3. Android picks it up automatically based on device locale

---

## License

MIT License - Copyright (c) 2026 Afzal Siddiqui
