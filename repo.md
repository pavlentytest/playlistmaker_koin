# Playlist Maker Android App

## Overview
Playlist Maker is a modern Android application for discovering, managing, and organizing music playlists. The app allows users to search for tracks using the iTunes API, create custom playlists, manage favorites, and enjoy a personalized music experience with both light and dark theme support.

## Features
- **Music Search**: Search for tracks using iTunes API integration
- **Playlist Management**: Create, edit, and delete custom playlists
- **Favorites**: Mark tracks as favorites for quick access
- **Audio Player**: Built-in audio player with playback controls
- **Theme Support**: Light and dark theme options
- **Offline Storage**: Local database for playlists and favorites
- **Modern UI**: Built with Jetpack Compose and Material Design 3

## Technical Stack

### Language & Platform
- **Language**: Kotlin 2.2.0
- **Platform**: Android
- **Min SDK**: 31 (Android 12)
- **Target SDK**: 36
- **Compile SDK**: 36

### Architecture
- **Pattern**: MVVM (Model-View-ViewModel) with Clean Architecture
- **UI Framework**: Jetpack Compose
- **Navigation**: Navigation Compose
- **Dependency Injection**: Koin 4.1.0
- **Database**: Room 2.7.2
- **Networking**: Retrofit 3.0.0 + OkHttp 5.1.0
- **Image Loading**: Glide Compose 1.0.0-beta01

### Key Dependencies
```kotlin
// UI & Compose
androidx.compose.bom = "2025.07.00"
androidx.navigation.compose = "2.9.3"
androidx.material3
androidx.material.icons

// Database
androidx.room = "2.7.2"

// Networking
retrofit = "3.0.0"
okhttp = "5.1.0"
gson = "2.13.1"

// Dependency Injection
koin = "4.1.0"

// Image Loading
glide-compose = "1.0.0-beta01"
```

## Project Structure

```
app/src/main/java/ru/yandex/practicum/playlistmaker/
├── App.kt                          # Application class with Koin setup
├── di/                            # Dependency injection modules
│   └── KoinModule.kt              # Koin modules configuration
├── ui/                            # User interface layer
│   ├── activity/
│   │   └── MainActivity.kt        # Main activity
│   ├── navigation/
│   │   ├── Destination.kt         # Navigation destinations
│   │   └── PlaylistHost.kt        # Navigation host setup
│   ├── screen/                    # Compose screens
│   │   ├── MainScreen.kt          # Main dashboard screen
│   │   ├── favorites/
│   │   │   └── FavoritesScreen.kt # Favorites management
│   │   ├── playlist/              # Playlist screens
│   │   ├── settings/              # Settings screen
│   │   └── song/                  # Search and audio player
│   ├── theme/                     # App theming
│   └── view_model/                # ViewModels
├── data/                          # Data layer
│   ├── dto/                       # Data transfer objects
│   ├── network/                   # Network implementation
│   │   └── api/                   # API services
│   └── database/                  # Room database
│       └── entity/                # Database entities
└── domain/                        # Domain layer
    ├── NetworkClient.kt           # Network client interface
    └── TracksRepository.kt        # Repository interface
```

## Key Components

### Screens
1. **MainScreen**: Dashboard with navigation to main features
2. **SearchScreen**: Music search with iTunes API integration
3. **AudioPlayerScreen**: Music player with playback controls
4. **PlaylistsScreen**: View and manage all playlists
5. **PlaylistScreen**: Individual playlist details
6. **NewPlaylistScreen**: Create new playlists
7. **FavoritesScreen**: Manage favorite tracks
8. **SettingScreen**: App settings and preferences

### Data Layer
- **Room Database**: Local storage for playlists, tracks, and favorites
- **Retrofit Client**: iTunes API integration for music search
- **Repository Pattern**: Clean separation between data sources and business logic

### Dependency Injection
- **Koin Modules**:
  - `databaseModule`: Room database and DAOs
  - `networkModule`: Retrofit and API services
  - `repositoryModule`: Repository implementations
  - `viewModelModule`: ViewModel instances

## Build & Installation

### Prerequisites
- Android Studio Narwhal or later
- Android SDK 36
- Kotlin 2.2.0

### Build Commands
```bash
# Build debug APK
./gradlew assembleDebug

# Build release APK
./gradlew assembleRelease

# Install on connected device
./gradlew installDebug

# Run unit tests
./gradlew test

# Run instrumentation tests
./gradlew connectedAndroidTest
```

### Build Configuration
- **Build System**: Gradle with Kotlin DSL
- **AGP Version**: 8.12.0
- **Java Version**: 11
- **Proguard**: Disabled in debug, configurable for release

## API Integration

### iTunes Search API
The app integrates with iTunes Search API for music discovery:
- **Base URL**: `https://itunes.apple.com/`
- **Endpoint**: `/search`
- **Parameters**: 
  - `term`: Search query
  - `media`: "music"
  - `entity`: "song"
  - `limit`: 50 (default)

## Database Schema

### Entities
- **TrackEntity**: Track information and metadata
- **PlaylistEntity**: Playlist details
- **PlaylistWithTracks**: Relationship between playlists and tracks
- **Word**: Search history storage

### DAOs
- **WordDao**: Search history operations
- **PlaylistDao**: Playlist and track operations

## Permissions
- `INTERNET`: Required for iTunes API access and music streaming

## Testing
- **Unit Tests**: Located in `app/src/test/java/`
- **Instrumentation Tests**: Located in `app/src/androidTest/java/`
- **Testing Framework**: JUnit 4.13.2, Espresso 3.6.1

## Development Guidelines

### Code Style
- Follow Kotlin coding conventions
- Use Jetpack Compose for UI development
- Implement MVVM pattern with Clean Architecture
- Use Koin for dependency injection

### Git Workflow
- Feature branches for new development
- Code review required for main branch
- Conventional commit messages

## Contributing
1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## License
This project is part of Yandex Practicum coursework.

## Contact
For questions or support, please refer to the course materials or contact your mentor.
