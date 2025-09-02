import org.gradle.kotlin.dsl.implementation

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")

    kotlin("plugin.compose") version "2.2.10"

    id("com.google.devtools.ksp") version "2.2.10-2.0.2"

}

android {
    namespace = "com.example.enishopcomposecorrection"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.enishopcomposecorrection"
        minSdk = 27
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.6.0"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

kotlin{
    jvmToolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

dependencies {
    //Core
    implementation(libs.androidx.core.ktx)

    // Compose
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.navigation.runtime.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    //debugImplementation(libs.androidx.ui.test.manifest)

    implementation(libs.ui)
    implementation(libs.material3)
    implementation(libs.ui.tooling.preview)
    debugImplementation(libs.ui.tooling)

    // Compose UI Testing
    androidTestImplementation(libs.ui.test.junit4)
    debugImplementation(libs.ui.test.manifest)

    // Lifecycle
    implementation(libs.androidx.lifecycle.runtime.ktx.v292)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    // implementation ("androidx.lifecycle:lifecycle-runtime-compose:2.7.0")

    // Jetpack Compose ViewModel integration
    implementation(libs.androidx.lifecycle.viewmodel.compose)

    // implémentation du routage
    implementation(libs.androidx.navigation.compose.v253)

    //AsyncImage
    implementation(libs.coil.compose)

    // Ajout librairies Material-icon étendues
    implementation(libs.androidx.material.icons.extended)

    // Ajout implementation DataStore Preferences
    implementation(libs.androidx.datastore.preferences)

    var roomVersion = "2.7.2"

    // Room
    implementation("androidx.room:room-runtime:$roomVersion")
    implementation(libs.androidx.room.ktx) // pour suspend et Flow
    ksp("androidx.room:room-compiler:$roomVersion")

    // Coroutines
    implementation(libs.kotlinx.coroutines.android)
    implementation ("androidx.room:room-runtime:$roomVersion")

    implementation ("androidx.lifecycle:lifecycle-runtime-ktx:$roomVersion")
    implementation (libs.androidx.lifecycle.viewmodel.ktx)

    implementation ("androidx.lifecycle:lifecycle-viewmodel-compose:2.9.3")
    //Moshi
    implementation ("com.squareup.moshi:moshi:1.14.0")
    implementation ("com.squareup.moshi:moshi-kotlin:1.14.0")

    // Retrofit
    implementation ("com.squareup.retrofit2:converter-moshi:2.9.0")
}