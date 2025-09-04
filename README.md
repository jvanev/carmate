# Car Mate

---

An Android application providing an easier access to Bulgarian government services related to your
vehicle.

Easily check your car's:

- Insurance policy
- Vignette
- Tickets from traffic police
- Periodic technical inspection

## Screenshots

---

![Insurance Screen](screenshots/Screenshot_Inspection.png)
![Vignette Screen](screenshots/Screenshot_Vignette.png)

## Information

---

In this app you'll find:

- User Interface built with Jetpack Compose
- A single-activity architecture, using Navigation Compose
- A presentation layer that contains Compose screens with a ViewModel per screen
- Reactive UIs using Kotlin coroutines and Flows
- A data layer consisting of repositories abstracting the data access
- Dependency injection using Hilt
- Networking using Retrofit

## TODO

- [ ] Store user data for easier subsequent checks
- [ ] Use AlarmManager and NotificationManager to schedule regular checks and notify the user about
  events of interest

## Installation

To build and run the project:

1. Clone the repository
2. Open in Android Studio (latest version available)
3. Add the properties below to your local.properties file
4. Sync Gradle and run on a device or emulator

**local.properties**

```
# Enables additional debugging functionality
DEBUG_ENABLED = True

FINE_API_URL = https://example.com/
INSPECTION_API_URL = https://example.com/
INSURANCE_API_URL = https://example.com/
VIGNETTE_API_URL = https://example.com/
```

### Disclaimer

This app is a personal project and is not affiliated with any Bulgarian government institution.  
The URLs to the public APIs used in this app are omitted for legal and ethical reasons.
