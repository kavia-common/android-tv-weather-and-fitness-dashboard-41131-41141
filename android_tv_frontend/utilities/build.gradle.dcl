androidLibrary {
    namespace = "org.gradle.experimental.android.utilities"

    dependencies {
        api(project(":list"))
    }

    testOptions {
        unitTests {
            all {
                failOnNoDiscoveredTests = false
            }
        }
    }
}
