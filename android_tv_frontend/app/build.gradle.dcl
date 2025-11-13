androidApplication {
    namespace = "org.example.app"

    // Note: Keep module-level configuration minimal; defaults are set in settings.gradle.dcl.

    dependencies {
        // Existing dependencies
        implementation("org.apache.commons:commons-text:1.11.0")
        implementation(project(":utilities"))

        // Compose BOM for version alignment (Kotlin 2.0.x compatible)
        implementation(platform("androidx.compose:compose-bom:2024.10.01"))

        // Core Compose libraries
        implementation("androidx.activity:activity-compose:1.9.3")
        implementation("androidx.compose.ui:ui")
        implementation("androidx.compose.ui:ui-tooling-preview")
        implementation("androidx.compose.material3:material3")
        implementation("androidx.compose.foundation:foundation")
        implementation("androidx.compose.runtime:runtime")
        implementation("androidx.navigation:navigation-compose:2.8.3")

        // TV Compose libraries
        implementation("androidx.tv:tv-foundation:1.0.0-alpha12")
        implementation("androidx.tv:tv-material:1.0.0-alpha12")
    }
}
