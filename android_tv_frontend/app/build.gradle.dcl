androidApplication {
    namespace = "org.example.app"

    dependencies {
        // Existing dependencies
        implementation("org.apache.commons:commons-text:1.11.0")
        implementation(project(":utilities"))

        // Compose BOM for version alignment
        implementation(platform("androidx.compose:compose-bom:2024.06.00"))

        // Core Compose libraries
        implementation("androidx.activity:activity-compose:1.9.2")
        implementation("androidx.compose.ui:ui")
        implementation("androidx.compose.ui:ui-tooling-preview")
        implementation("androidx.compose.material3:material3")
        implementation("androidx.compose.foundation:foundation")
        implementation("androidx.compose.runtime:runtime")
        implementation("androidx.navigation:navigation-compose:2.8.0")

        // TV Compose libraries
        implementation("androidx.tv:tv-foundation:1.0.0-alpha10")
        implementation("androidx.tv:tv-material:1.0.0-alpha10")
    }
}
