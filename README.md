# Rick and Morty App

An Android application that serves as a directory for characters from the popular show *Rick and Morty*. This project demonstrates best practices in modern Android development, including Clean Architecture, MVVM, and the latest Jetpack libraries.

## App Overview
The **Rick and Morty App** provides a seamless interface for fans and developers alike to browse through the vast universe of characters. It consumes the [Rick and Morty API](https://rickandmortyapi.com/) to fetch real-time data about character statuses, species, origins, and more.

The primary purpose of this app is to showcase a scalable, maintainable codebase that handles network states gracefully, and offers a smooth user experience.

## Features
- **Character Directory:** Browse a comprehensive list of Rick and Morty characters.
- **Detailed Character Profiles:** View in-depth information including status (Alive/Dead), species, last known location, and origin.
- **Error Handling:** Robust UI states for network failures and empty results.
- **Responsive Design:** Optimized for different screen sizes and orientations.

## Screenshots

| Character List                    | List Error                      |
| --------------------------------- | ------------------------------- |
| ![](screenshots/success_state_list_ic.jpeg) | ![](screenshots/error_state_list_ic.jpeg) |

| Character Detail                    | Detail Error                      |
| ----------------------------------- | --------------------------------- |
| ![](screenshots/success_state_detail_ic.jpeg) | ![](screenshots/error_state_detail_ic.jpeg) |

## Architecture Explanation
This project follows **Clean Architecture** principles combined with the **MVVM (Model-View-ViewModel)** pattern.

- **Separation of Concerns:** The app is divided into layers (Data, Domain, and UI) to ensure that the business logic is independent of the UI and data sources.
- **Unidirectional Data Flow:** Data flows from the Repository to the ViewModel as a State, which the UI observes.
- **Scalability:** By using UseCases in the Domain layer, adding new features becomes straightforward without bloating the ViewModels.
- **Testability:** The architecture allows for easy unit testing of business logic (Domain) and UI logic (ViewModels) by mocking the data sources.

## Tech Stack / Libraries
- **Language:** [Kotlin](https://kotlinlang.org/)
- **Asynchronous Programming:** Kotlin Coroutines & Flow
- **Dependency Injection:** Hilt (Dagger-based)
- **Networking:** Retrofit & OkHttp
- **JSON Parsing:** Moshi
- **Image Loading:** Coil or Glide
- **Jetpack Components:**
    - ViewModel
    - StateFlow
    - Navigation Component
    - Room (for local caching)
- **UI:** Material Design 3 Components

## Project Structure
The project is structured into clear packages to maintain high cohesion and low coupling:


## How to Build and Run the App
1. **Clone the Repository:**
2. **Checkout the Feature Branch:**
   The source code for this project is located in the `feat/rick-morty` branch.
3. **Open in Android Studio:** Select `File > Open` and navigate to the project folder.
4. **Sync Gradle:** Wait for the project to sync and download all necessary dependencies.
5. **Run the App:** Select an emulator or physical device and click the **Run** button.

## API Reference
This app uses the [Rick and Morty API](https://rickandmortyapi.com/).
- **Base URL:** `https://rickandmortyapi.com/api/`
- **Endpoints Used:**
    - `/character`: To get all characters (supports pagination).
    - `/character/{id}`: To get a single character by ID.

## Future Improvements
- [ ] **Offline Mode:** Implement Room database for full offline persistence.
- [ ] **Advanced Filtering:** Add a UI for filtering by species, gender, and type.
- [ ] **Pagination:** Implement the Paging 3 library for smoother infinite scrolling.
- [ ] **Unit Tests:** Increase code coverage for the Domain and Data layers.
