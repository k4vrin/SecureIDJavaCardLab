plugins {
    application
}

description = "Host-side APDU CLI for simulator and optional real-card workflows."

application {
    mainClass.set("dev.kavrin.secureid.client.SecureIdClientApp")
}
