pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        mavenCentral()
        // The JavaCard template uses this repository for jCardSim and helper tooling.
        // Keep it available now, but avoid depending on JavaCard artifacts until the simulator phase.
        maven("https://javacard.pro/maven")
    }
}

rootProject.name = "SecureIDJavaCardLab"

include(
    "secureid-card-applet",
    "card-simulator",
    "apdu-client-java",
    "mock-hsm-key-service",
)
