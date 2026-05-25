# Customer Registration

Android assessment project for collecting customer information, submitting it to MockAPI, and showing a confirmation screen.

## Overview

| Area | Details |
| --- | --- |
| Language | Kotlin |
| UI | XML with ViewBinding |
| Architecture | MVVM |
| State | StateFlow |
| Networking | Retrofit + Gson |
| Async | Kotlin Coroutines |
| Navigation | Jetpack Navigation + Safe Args |
| DI | Manual dependency injection |

## Screens

- **Customer Form:** full name, email, phone number, and city dropdown
- **Success Screen:** confirmation message with submitted details

## Mock API

| Method | Endpoint |
| --- | --- |
| `POST` | `https://6a13f2b16c7db8aac053925b.mockapi.io/api/v1/customers` |

## Build

Open the project in Android Studio, sync Gradle, and run the `app` configuration.

Terminal build:

```powershell
gradlew.bat assembleDebug
```

## Architecture

```text
Fragment -> ViewModel -> Repository -> Retrofit API
```

The Fragment renders UI state and handles navigation. The ViewModel manages form state, validation, loading, and submission result. The Repository calls the Retrofit API service.

## Validation

| Field | Rule |
| --- | --- |
| Full Name | Required, minimum 2 characters, letters and spaces only |
| Email | Required, standard email format |
| Phone | Required, digits only, 7 to 15 digits |
| City | Required, selected from the dropdown options |
