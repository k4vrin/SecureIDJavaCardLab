plugins {
    java
}

description = "Simulator-first APDU regression tests for the SecureID applet."

dependencies {
    testImplementation(project(":secureid-card-applet"))
}
