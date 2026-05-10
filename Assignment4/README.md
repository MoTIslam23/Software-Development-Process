# Assignment 4 - SDPEncryptor (Android App)

An Android application that provides a user-friendly interface for Affine Cipher encryption.

## Features

- Text input field for the message to encrypt
- Configurable **scale** (must be coprime to 62) and **shift** (1-61) parameters
- Real-time input validation with inline error messages
- Encrypts alphanumeric characters while preserving special characters and whitespace

## How It Works

The app applies the Affine Cipher formula:

```
E(x) = (scale * x + shift) mod 62
```

over a 62-character alphabet: `0-9, a-z, A-Z`

## Project Structure

```
SDPEncryptor/
  app/src/main/java/.../MainActivity.java   # Encryption logic and UI handling
  app/src/main/res/layout/activity_main.xml  # UI layout
  app/src/test/java/.../SmallTestExamples.java  # Robolectric UI tests
  app/src/test/java/.../SanityCheck.java     # Compile-time ID validation
```

## Build & Run

```bash
cd SDPEncryptor
./gradlew build        # Build the project
./gradlew test         # Run unit tests (Robolectric)
```

Or open in Android Studio and run on an emulator/device (API 34+).

## Tech Stack

- Java, Android SDK (API 34)
- Robolectric for headless UI testing
- Gradle 8.10.2
