plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    kotlin("plugin.serialization") version "1.9.10"

}

android {
    namespace = "no.uio.ifi.in2000.team1.vrapp"
    compileSdk = 34

    defaultConfig {
        applicationId = "no.uio.ifi.in2000.team1.vrapp"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner =  "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.1"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {

    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
    implementation("androidx.activity:activity-compose:1.9.0")
    implementation(platform("androidx.compose:compose-bom:2024.05.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("com.google.firebase:firebase-crashlytics-buildtools:3.0.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
    implementation("androidx.navigation:navigation-runtime-ktx:2.7.7")
    implementation("androidx.test.ext:junit-ktx:1.1.5")
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test:core:1.5.0")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    testImplementation("androidx.arch.core:core-testing:2.2.0")
    testImplementation ("io.mockk:mockk:1.12.1")

    androidTestImplementation(platform("androidx.compose:compose-bom:2024.05.00"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.8.0")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    implementation ("io.ktor:ktor-serialization-kotlinx-json:2.3.8") //this is for the @Serializable
    implementation( "io.ktor:ktor-client-json:2.3.8")
    implementation("io.ktor:ktor-client-cio:2.3.8")
    implementation("io.ktor:ktor-client-content-negotiation:2.3.8")// is for ContentNegotiation
    implementation("io.ktor:ktor-serialization-gson:2.3.8")
    implementation ("com.jakewharton.threetenabp:threetenabp:1.3.1")
    //noinspection GradleCompatible,GradleCompatible
    implementation ("com.google.android.gms:play-services-location:21.2.0")
    implementation("androidx.compose.ui:ui:1.6.7")
    implementation("androidx.compose.material:material:1.6.7")
    //implementation("androidx.compose.ui:ui-tooling-preview:${compose_version}")
    //androidTestImplementation("androidx.compose.ui:ui-test-junit4:${compose_version}")
    //debugImplementation("androidx.compose.ui:ui-tooling:${compose_version}")
    implementation ("androidx.work:work-runtime-ktx:2.9.0")
    implementation ("androidx.fragment:fragment-ktx:1.7.0")
    testImplementation("junit:junit:4.13.2")


    implementation("androidx.navigation:navigation-compose:2.7.7")
    implementation("com.google.android.gms:play-services-afs-native:19.0.3")
    // usen for Surface
    implementation ("org.jetbrains.kotlin:kotlin-stdlib:1.9.21")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.8.0")

}
