androidLibrary {
    namespace = "org.gradle.experimental.android.utilities"

    tasks {
        withType("org.gradle.api.tasks.testing.Test") {
            configureEach {
                it.setProperty("failOnNoMatchingTests", false)
                it.setProperty("failOnNoTests", false)
                val useJUnitPlatform = it::class.java.methods.firstOrNull { m -> m.name == "useJUnitPlatform" && m.parameterCount == 0 }
                if (useJUnitPlatform != null) {
                    useJUnitPlatform.invoke(it)
                }
            }
        }
    }

    dependencies {
        api(project(":list"))
    }
}
