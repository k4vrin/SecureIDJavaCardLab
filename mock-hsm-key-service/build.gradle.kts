plugins {
    application
}

description = "Test-only key derivation and record-integrity helper for personalization flows."

application {
    mainClass.set("dev.kavrin.secureid.hsm.MockHsmApp")
}
