import java.util.Properties

plugins {
    id("com.android.application")
    kotlin("android")                  // Kotlin Android plugin
    kotlin("kapt")                     // For Hilt & Room
    id("com.google.dagger.hilt.android") version "2.52"
    id("org.jetbrains.kotlin.plugin.compose") // Required for Compose + Kotlin 2.0+
}

android {
    namespace = "com.example.recipefinderapp"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.recipefinderapp"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        val localProperties = Properties()
        val localFile = rootProject.file("local.properties")
        if (localFile.exists()) {
            localProperties.load(localFile.inputStream())
        }

        buildConfigField("String", "baseUrl", "${localProperties.getProperty("baseUrl", "")}")
        buildConfigField("String", "DB_NAME", "${localProperties.getProperty("DB_NAME", "")}")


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
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
        freeCompilerArgs = listOf("-Xjvm-default=all") // Optional, recommended for Kotlin 2.0+
    }

    buildFeatures {
        compose = true
        buildConfig=true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.14"
    }
    hilt {
        enableAggregatingTask = false
    }
}

dependencies {
    // --- Core AndroidX ---
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.5")

    // --- Compose ---
    // Use the latest Compose BOM compatible with Kotlin 2.0 and compiler 1.5.14
    implementation(platform("androidx.compose:compose-bom:2024.09.00"))
    androidTestImplementation(platform("androidx.compose:compose-bom:2024.09.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3:1.2.0")
    implementation("androidx.compose.material:material-icons-extended")
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")

    // --- Activity Compose ---
    implementation("androidx.activity:activity-compose:1.9.0")

    // --- Navigation ---
    implementation("androidx.navigation:navigation-compose:2.8.2")

    // --- ViewModel + Compose ---
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.5")

    // --- Hilt ---
    implementation("com.google.dagger:hilt-android:2.52")
    kapt("com.google.dagger:hilt-compiler:2.52")
    implementation("androidx.hilt:hilt-navigation-compose:1.2.0")

    // --- Retrofit + OkHttp ---
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

    // --- Room ---
    implementation("androidx.room:room-runtime:2.6.1")
    kapt("androidx.room:room-compiler:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")

    // --- Coil ---
    implementation("io.coil-kt:coil-compose:2.6.0")

    // --- Coroutines ---
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.1")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")

    // Fix Hilt + Kotlin 2.0+ issue with JavaPoet
    implementation("com.squareup:javapoet:1.13.0")

}
