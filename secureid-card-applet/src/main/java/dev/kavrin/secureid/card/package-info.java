/**
 * JavaCard applet package.
 *
 * <p>Keep this package small and conservative. Real JavaCard applet code cannot use the
 * full normal Java runtime, so later implementation should avoid collections, streams,
 * dynamic allocation inside APDU handlers, and string-heavy parsing.</p>
 */
package dev.kavrin.secureid.card;
