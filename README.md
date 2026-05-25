# Customer Registration

Two-screen Android app for collecting customer details, submitting them to a MockAPI endpoint, and showing the submitted details on a success screen.

## Tech Stack

- Kotlin
- XML UI with ViewBinding
- MVVM architecture
- Jetpack Navigation Component
- Retrofit 2 with Gson converter
- Kotlin Coroutines with `viewModelScope`
- StateFlow for UI state
- Manual dependency injection through an application-level container
- Navigation Safe Args for typed screen arguments

## Setup

1. Open the project in Android Studio.
2. Let Gradle sync finish.
3. Run the `app` configuration on an emulator or Android device.

To build from terminal:

```bash
./gradlew assembleDebug
```

On Windows:

```bash
gradlew.bat assembleDebug
```

## Mock API

Base URL:

```text
https://6a13f2b16c7db8aac053925b.mockapi.io/api/v1/
```

Endpoint:

```text
POST /customers
```

Request body:

```json
{
  "name": "Customer Name",
  "email": "customer@example.com",
  "phone": "9876543210",
  "city": "Dubai"
}
```

## Architecture Notes

The app follows a simple MVVM flow:

```text
CustomerRegistrationFragment -> CustomerRegistrationViewModel -> CustomerRepository -> CustomerApiService
```

The Fragment only handles UI rendering, user input, and navigation. The ViewModel owns form values, validation state, loading state, and submit result state through `StateFlow`. The Repository keeps API access separate from UI logic. Retrofit handles the POST request to MockAPI.

Manual dependency injection is used because the dependency graph is small. `CustomerRegistrationApp` creates the app container, and the ViewModel receives the repository from that container. Safe Args passes the submitted customer details to the success screen as typed arguments.

## Validation Rules

- Full name is required, must be at least 2 characters, and accepts letters/spaces only.
- Email is required and must match a standard address format such as `user@example.com`.
- Phone is required, digits only, and must be 7 to 15 digits.
- City is required and must be selected from the predefined dropdown options.

The submit button remains disabled until all fields are valid.
