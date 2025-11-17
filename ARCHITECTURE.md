# Architecture

## Overview
This document outlines the architecture of our Android application using the Model-View-ViewModel (MVVM) pattern. Our application architecture ensures low coupling and high cohesion across different components, which gives easier maintenance and scalability.


## API Level and Compatibility
The application targets Android API level 34  with a minimum SDK version of 26 (Android 8.0). This choice is  based on utilities and liberties that are used in the application, like `ZonedDateTime` and `LocalDateTime` for formating time.

## Development Environment

- **Android Studio**: Used for coding, debugging, and testing.
- **Gradle**: Used for built
- **Git**: Used for version control.

## Components
### Model
The Model layer is responsible for data management. It interacts directly with data sources such as APIs, and file systems to fetch, process, and maintain data. The Model layer is structured into two main components:

- **DataSource**: Manages the retrieval of data from various sources, ensuring safe and stable operations. The DataSource is designed to handle data fetching without crashing under vast majority of circumstances.
  
- **Repository**: Processes data retrieved by DataSources. It filters and prepares data for the UI layer, ensuring that the data is ready and usable.

This relationship between DataSource and Repository is consistent throughout the app. For example, LocationForecastDataSource is responsible for fetching data from the MET "LocationForecast" API, while LocationDataRepository processes and filters the data from the DataSource.

### View
The View layer is responsible for presentation and user interaction. It includes all user-facing elements such as buttons, text fields, images, and layouts. The View layer collects UI states from the Viewmodel which represent the data thats shown, and updates dynamically when an UI event happen in the ViewModel.

This relationship can be observed in elements such as HomePageScreen, FactsCategoryScreen, and QuizCategoryScreen within the project. Most screens are connected with a ViewModel to monitor the data displayed to the UI and to observe user interactions. However, some screens do not have a ViewModel and function as gateways to other screens. An example of this is the FunFactsScreen, which iterates through an enum, offering users a choice among the enum elements.

### ViewModel
The ViewModel acts as a bridge between the Model and the View. It contains presentation logic and maintains the data needed by the View to present output to the user. The ViewModel retrieves data from the Model (Repository), processes it, and prepares it for display, often transforming data to simplify presentation in the View.

A very importent ViewModel within the application is the `HomePageViewModel`, which utilizes all the repositories to create a dynamic and advanced homepage.

### Utilites

#### LocalAppStorage 
Manages local file storage.
This class provides functionality to store, fetch, append, and delete JSON and text files
within the designated persistent and cache directories of the app.
#### LocationRequest
Provides utilities for requesting and obtaining location data.
This object handles requesting location permissions and fetching the last known location.
#### NetworkConnectivityService
Checks for internet connectivity in the app.
This service checks the available network capabilities and determines if the internet is available.

#### PreferencesManager
Manages application preferences stored in SharedPreferences.
This object allows for the initialization of SharedPreferences, and provides methods
to get or set preference values of various types (String, Int, Boolean, Float, Long),
and remove them from the SharedPreferences.

#### NotificationService

Manages the push notification for the application.

## Architecture Benefits
Our application's architecture separates concerns across different files within the layers, resulting in low coupling. For example, each DataSource operates independently from others.

Furthermore, each component has well-defined responsibilities that contribute to the application’s high cohesion. Examples include:
- **LocalAppStorage**: Manages reading from and writing to the cache.
- **PreferencesManager**: Handles saving to and retrieving from `SharedPreferences`.
- Each DataSource has its own specific data source from which it fetches data.

This structured approach enhances the maintainability and scalability of the application.

## Libraries and Tools
#### Compose and UI
- **Jetpack Compose**: Utilized for modern UI development in Kotlin, enabling a more flexible and interactive UI .
- **Material3**: Provides Material Design components that are integrated with Compose.
#### Networking
- **Ktor Client**: Used for making HTTP requests and handling connections.
- **Ktor Serialization**: Facilitates JSON serialization and deserialization for network communication with REST APIs.
#### Persistence and Local Storage

- **SharedPreferences**: Provides a way to store key-value pairs locally to maintain state and user preferences.
#### Location Services
- **Google Play Services Location**: Offers tools for location retrieval and geofencing, ensuring the application can efficiently handle real-time location updates.
#### Testing and Debugging
- **JUnit & Espresso**: For unit and UI testing to ensure code quality and app stability.
- **MockK**: A Kotlin-focused mocking library that facilitates the testing of interactions between components.

