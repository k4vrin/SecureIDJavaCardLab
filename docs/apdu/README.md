# APDU Documentation

This folder will hold the command contract for the SecureID applet.

Each command document should include:

- `CLA`
- `INS`
- `P1`
- `P2`
- `Lc`
- request data format
- `Le`
- response data format
- success status word
- failure status words
- at least one raw APDU example

The goal is to keep applet code, simulator tests, Java CLI commands, and docs aligned.
