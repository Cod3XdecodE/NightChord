package com.music.bitchord.ui.components

import android.os.SystemClock
import android.view.Window
import android.view.WindowManager
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.music.bitchord.data.settings.AppSettings
import com.music.bitchord.playback.SleepTimer
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow

/** The last touch, which brings a dimmed screen back for a moment. */
object NightScreen {
    internal val wokenAt = MutableStateFlow(0L)

    /** Called from `Activity.onUserInteraction`, so for every move of a finger too. */
    fun wake() {
        val now = SystemClock.elapsedRealtime()
        if (now - wokenAt.value > WAKE_STEP_MS) wokenAt.value = now
    }

    private const val WAKE_STEP_MS = 500L
}

/**
 * Night mode's dark screen: while a sleep timer runs, [window] drops to its lowest
 * brightness under a scrim once it has been left alone. Lay it over the content; it
 * takes no touches of its own.
 */
@Composable
fun NightDim(window: Window) {
    val enabled by AppSettings.sleepNightMode.collectAsStateWithLifecycle()
    val deadline by SleepTimer.deadline.collectAsStateWithLifecycle()
    val afterTrack by SleepTimer.afterTrack.collectAsStateWithLifecycle()
    val wokenAt by NightScreen.wokenAt.collectAsStateWithLifecycle()
    val night = enabled && (deadline != null || afterTrack)

    var dimmed by remember { mutableStateOf(false) }
    LaunchedEffect(night, wokenAt) {
        dimmed = false
        if (night) {
            delay(IDLE_BEFORE_DIM_MS)
            dimmed = true
        }
    }
    DisposableEffect(window, dimmed) {
        if (dimmed) window.setBrightness(LOWEST_BRIGHTNESS)
        onDispose { window.setBrightness(WindowManager.LayoutParams.BRIGHTNESS_OVERRIDE_NONE) }
    }
    val scrim by animateFloatAsState(
        targetValue = if (dimmed) SCRIM_ALPHA else 0f,
        animationSpec = tween(if (dimmed) 1_500 else 200),
        label = "nightDim",
    )
    if (scrim > 0f) Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = scrim)))
}

private fun Window.setBrightness(value: Float) {
    if (attributes.screenBrightness == value) return
    attributes = attributes.apply { screenBrightness = value }
}

private const val IDLE_BEFORE_DIM_MS = 8_000L

/** Not 0: some phones turn the panel off there. */
private const val LOWEST_BRIGHTNESS = 0.01f
private const val SCRIM_ALPHA = 0.6f
