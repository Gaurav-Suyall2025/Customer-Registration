# Customer Registration

Android assessment project with a customer registration form and success screen.

## Features

- Customer form with full name, email, phone number, and city selection
- Client-side validation before submission
- Disabled submit button until all fields are valid
- Retrofit POST request to MockAPI
- Loading state during submission
- Error feedback on API failure
- Success screen with submitted customer details

## Tech Stack

- Kotlin
- XML with ViewBinding
- MVVM
- StateFlow
- Kotlin Coroutines
- Retrofit with Gson
- Jetpack Navigation Component
- Navigation Safe Args
- Manual dependency injection

## Mock API

```text
https://6a13f2b16c7db8aac053925b.mockapi.io/api/v1/customers
```

## Build Instructions

Open the project in Android Studio, sync Gradle, and run the `app` configuration.

Command line build:

```bash
./gradlew assembleDebug
```

Windows:

```powershell
gradlew.bat assembleDebug
```

## Architecture

```text
Fragment -> ViewModel -> Repository -> Retrofit API
```

The Fragment observes UI state and handles navigation. The ViewModel manages form state, validation, loading, and submission result. The Repository calls the Retrofit API service.

## Validation

- Full name: required, minimum 2 characters, letters and spaces only
- Email: required, standard email format
- Phone: required, digits only, 7 to 15 digits
- City: required, selected from the dropdown options
