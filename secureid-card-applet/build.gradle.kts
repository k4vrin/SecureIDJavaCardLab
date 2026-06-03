plugins {
    java
}

description = "JavaCard applet source for the SecureID simulated smart card."

// This module starts as plain Java so Phase 0 can build without a local JavaCard SDK.
// In the applet implementation phase, this module will adopt the JavaCard API and CAP task.
