# VærSmart

VærSmart is a gamified weather app tailored towards the 9-13 age group made for IN2000 by team-1. 

## Description
The app attempts to solve the problem of low app usage of the YR weather app by presenting the weather with a simple interface, and using gamification to motivate the user group to learn more about the weather.

The main screen of the app consists of a scenery depiciting the current weather that changes to reflect future weather by swiping horizontally on the screen. The scenery consists of a tree on a plain, mountains in the background and sun/moon, all of which change depending on the time and weather.
Swiping on the screen fastforwards the time showing future weather forecast and the sun's approximate location in the sky. On the bottom is a random daily fun fact that can be either expanded with more information or collapsed. On the top of the screen there is a location search bar, the current temperature and an icon describing current weather. The main screen also has a more detailed table of the future weather which can be accessed by clicking on >table<.

The app has two other screens, one containing fun facts and one containing a quiz, which can be navigated to by using the bottombar available on all screens. The fun facts and quiz screens organize fun facts and quizzes by categories, e.g. thunder, clouds and sun. The quiz screen shows the user 2-3 questions about the selected category and gives feedback based on number of correct answers. 

For the app to work as intented it needs to access precise GPS location and permission to send push notifications. The system asks the user for these permissions the first time the app is opened. 

## Built with
* Kotlin
* Jetpack Compose
* Android Studio
* Gradle

## Getting Started

### Dependencies
* Ktor: Used for handling api calls and de/seriliazation. see: https://github.com/ktorio/ktor
* Android version: the app targets android API level 34 with a minimum SDK version of 26 (Android 8.0)
* MockK: used for unit tests. see: https://mockk.io/
* Junit: used for unit testing. see: https://junit.org/
* Android studio should be able to handle those dependencies without any input needed

### Installing
* First clone the repository with:
```
git clone https://github.uio.no/IN2000-V24/team-1.git
```
* Open the repo with Android studio (last opened with version: Jellyfish)
* Place your api key in the Data/Apikey.kt file

### Executing program
* Build the app
* Run it on either an emulator or android device using debugging features

## Help
* If you encounter build issue, try to invalidate caches and clean build in Android Studio.

## Disclaimer
* The questions in the quizzes are meant as a beta version, and the amount is therefore limited.

## Authors
* Abdulrahman Ghazi (abudlrag@uio.no)
* Bahaa Aldeen Ghazal (bahaaalg@uio.no)
* Kristine Bjellvåg Braathen (kribb@uio.no)
* Mathea Heen Berge (matheahb@uio.no)
* Milla Løvstad Solberg (millals@uio.no)
* Mohamed Zalat (mohamedz@uio.no)

## APIs used
* LocationSearch provided by openStreetMap.org
* Locationforecast 2.0 provided by MET
* Metalerts 2.0 provided by MET
* Sunrise API provided by MET

## License
The app is licensed under GPL 3.0 

### Libraries Used
* The Icons used in the app are provided by NRK under the license CC BY 4.0 DEED: https://github.com/nrkno/yr-weather-symbols
* The weather data, sunrise data and metAlerts data are provided by met.no under the NLOD 2.0 license
* The location search data is provided by openstreetmap.org under the ODbL license 
* The KTOR library used for handling api calls is provided by ktorio under the Apache 2.0 license
* The Junit5 library provided by Junit used for unit testing under the Eclipse Public 1.0 license
* The MockK library provided by MockK under the Apache 2.0 license
