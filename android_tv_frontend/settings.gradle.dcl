pluginManagement {
    repositories {
        // Keep both Google and Maven Central available for plugins and dependencies
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    id("org.gradle.experimental.android-ecosystem").version("0.1.43")
}

rootProject.name = "example-android-app"

include("app")
include("list")
include("utilities")

// Declarative defaults kept minimal and within supported keys only
defaults {
    androidApplication {
        jdkVersion = 17
        compileSdk = 34
        minSdk = 30

        // Enable Compose for application modules
        compose {
            enabled = true
        }

        versionCode = 1
        versionName = "0.1"
        applicationId = "org.gradle.experimental.android.app"
    }

    androidLibrary {
        jdkVersion = 17
        compileSdk = 34
        minSdk = 30

        // Enable Compose for library modules
        compose {
            enabled = true
        }
    }
}
