package com.music.bitchord

/**
 * What NightChord leaves out of BitChord. The code behind each switch is kept so
 * upstream changes still merge; nothing in the app leads to it while it is off.
 */
object NightChordFeatures {
    /** Rich Presence, which needs the listener's Discord account token. */
    const val DISCORD = false

    /** Account sign-in, playlist import and Canvas, which need Spotify's session cookie. */
    const val SPOTIFY = false
}
