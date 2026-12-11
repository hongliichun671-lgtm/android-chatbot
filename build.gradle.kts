plugins {
    id('com.android.application')
    id('org.jetbrains.kotlin.android')
    id('com.google.devtools.kapt')
    id('androidx.navigation.safeargs'
}

android {
    namespace 'com.example.androidchatbot'
    compileSdk 34

    defaultConfig {
        applicationId 'com.example.androidchatbot'
        minSdk 21
        targetSdk 34
        versionCode 1
        versionName '1.0'
    }

    buildTypes {
        release {
            minifyEnabled false
            proguardFiles(getDefaultProguardFile('proguard-android-optimize'), 'proguard-rules.pro')
        }
    }

    compileOptions {
        sourceCompatibility JavaVersion.VERSION_17
        targetCompatibility JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = '17'
    }
}

dependencies {
    // Jetpack Compose BOM
    implementation(platform('androidx.compose:compose-bom:2024.01.00'))
    implementation('androidx.compose.ui:ui')
    implementation('androidx.compose.ui:ui-tooling-preview')
    implementation('androidx.compose.material3:material3')
    implementation('androidx.compose.runtime:runtime-livedata')
    implementation('androidx.compose.material3:material3')

    // Core KTX
    implementation('androidx.lifecycle:lifecycle-viewmodel-ktx:2.9.0')
    implementation('androidx.lifecycle:lifecycle-runtime-ktx:2.9.0')
    implementation('androidx.activity:activity-compose:1.8.2')

    // Retrofit & OkHttp
    implementation('com.squareup.retrofit2:retrofit:2.11.0')
    implementation('com.squareup.retrofit2:converter-gson:2.11.0')
    implementation('com.squareup.okhttp3:okhttp:4.12.0')

    // Coroutines
    implementation('org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.0')
    implementation('org.jetbrains.kotlinx:kotlinx-coroutines-playground:1.8.0')

    // Hilt (optional, if using DI)
    implementation('com.google.dagger:hilt-android:2.48')
    kapt('com.google.dagger:hilt-android-compiler:2.48')
}

// Kotlin compiler options
kotlin {
    compilerOptions {
        freeCompilerArgs = ['-Xopt-in=kotlinx.coroutines.ExperimentalCoroutinesApi']
    }
}

// Compose compiler
composeOptions {
    kotlinCompilerExtensionVersion = '1.5.0'
    kotlinCompilerVersion = '1.8.0'
}

// Navigation Navigation Safe Args
navigation {
    safeArgs {
        javaPackage 'com.example.androidchatbot.nav'
    }
}

// Lint configurations
lintOptions {
    disable 'InvalidPackage'
    disable 'Wakelock'
}