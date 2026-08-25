package com.babymomo.voice.clipboard

/**
 * Manages clipboard output behavior.
 * Only writes to Android clipboard when the user has explicitly enabled the option.
 * Never silently overwrites clipboard contents when disabled.
 */
interface ClipboardOutputManager {

    /** Whether automatic clipboard copying is enabled */
    val isEnabled: Boolean

    /** Set clipboard enabled state */
    fun setEnabled(enabled: Boolean)

    /** Copy text to Android clipboard and show confirmation */
    fun copyToClipboard(text: String): Boolean

    /** Read current clipboard content (for user reference only) */
    fun readClipboard(): String?
}