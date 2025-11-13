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

        // Unit test dependencies (JUnit 5)
        testImplementation("org.junit.jupiter:junit-jupiter-api:5.11.3")
        testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.11.3")
        testImplementation("org.jetbrains.kotlin:kotlin-test:2.0.21")

        // Note: TV-specific Compose artifacts removed to avoid unresolved dependencies in this environment.
        // When available, prefer official AndroidX TV Compose artifacts (e.g., tv-material3, tv-foundation/ui).
        // For now, core Material3 + Foundation are sufficient for this module to compile.
    }

    // Configure unit test options for JUnit Platform
    testOptions {
        unitTests {
            // Use JUnit Platform for JUnit 5 tests
            all {
                useJUnitPlatform = true
            }
        }
    }
}
