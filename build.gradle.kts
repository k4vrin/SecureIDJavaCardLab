plugins {
    base
}

allprojects {
    group = "dev.kavrin.secureid"
    version = "0.1.0-SNAPSHOT"
}

subprojects {
    plugins.withType<JavaPlugin> {
        extensions.configure<JavaPluginExtension> {
            toolchain {
                languageVersion.set(JavaLanguageVersion.of(25))
            }
        }

        dependencies {
            add("testImplementation", platform("org.junit:junit-bom:5.10.3"))
            add("testImplementation", "org.junit.jupiter:junit-jupiter")
            add("testRuntimeOnly", "org.junit.platform:junit-platform-launcher")
        }

        tasks.withType<JavaCompile>().configureEach {
            options.encoding = "UTF-8"
            // Keep the first phase simple and aligned with the installed JDK.
            // Later JavaCard CAP builds will compile applet bytecode with JavaCard-compatible settings.
            options.release.set(25)
        }

        tasks.withType<Test>().configureEach {
            useJUnitPlatform()
        }
    }
}

tasks.register<Exec>("checkPython") {
    group = LifecycleBasePlugin.VERIFICATION_GROUP
    description = "Compile Python personalization sources without installing third-party packages."

    workingDir = rootDir
    commandLine(
        "python3",
        "-m",
        "compileall",
        "-q",
        "personalization-tool-python/secureid_personalizer",
    )
}

tasks.named("check") {
    dependsOn("checkPython")
}
