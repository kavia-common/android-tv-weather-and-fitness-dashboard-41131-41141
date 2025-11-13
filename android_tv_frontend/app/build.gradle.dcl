androidApplication {
    namespace = "org.example.app"

    dependencies {
        // Core project/library deps
        implementation("org.apache.commons:commons-text:1.11.0")
        implementation(project(":utilities"))

        // Compose BOM for aligned versions
        implementation(platform("androidx.compose:compose-bom:2024.10.01"))

        // Core Compose libraries (activity and UI)
        implementation("androidx.activity:activity-compose:1.9.3")
        implementation("androidx.compose.ui:ui")
        implementation("androidx.compose.ui:ui-tooling-preview")
        implementation("androidx.compose.material3:material3")
        implementation("androidx.compose.foundation:foundation")
        implementation("androidx.compose.runtime:runtime")

        // Navigation Compose (explicit version)
        implementation("androidx.navigation:navigation-compose:2.8.3")

        // AndroidX TV Compose artifacts (correct published coordinates)
        implementation("androidx.tv:tv-foundation:1.0.0-alpha12")
        implementation("androidx.tv:tv-material:1.0.0-alpha12")
        // Note: If these coordinates are unavailable in your environment, comment them out
        // and use the following alternative stable artifacts available on Google Maven:
        // implementation("androidx.tv:tv-material3:1.0.0-alpha10")
        // implementation("androidx.tv:tv-ui:1.0.0-alpha10")
    }
}
