plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.compose.compiler)
}

android {
    namespace = "dev.logickoder.retrostash.example"
    compileSdk {
        version = release(libs.versions.android.sdk.version.get().toInt()) {
            minorApiLevel = libs.versions.android.sdk.minor.get().toInt()
        }
    }

    defaultConfig {
        applicationId = "dev.logickoder.retrostash.example"
        minSdk = 24
        targetSdk = libs.versions.android.sdk.version.get().toInt()
        versionCode = 1
        versionName = "1.0"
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

    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(project(":composeApp"))
    implementation(libs.activity.compose)
    implementation(libs.coroutines.android)
}
