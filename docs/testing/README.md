# Testing Notes

The project is simulator-first.

Early tests should focus on raw APDU behavior:

- install or load the applet in jCardSim
- select the applet by AID
- transmit a command APDU
- assert exact response bytes and status word

Physical-card tests are optional and should be marked clearly so normal CI and local learning work do not require hardware.
