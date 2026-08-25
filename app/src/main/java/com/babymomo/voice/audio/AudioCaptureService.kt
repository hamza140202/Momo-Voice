package com.babymomo.voice.audio

import android.app.Notification
import android.app.Service
import android.content.Intent
import android.os.IBinder
import dagger.hilt.android.AndroidEntryPoint

/**
 * Foreground service for audio capture to ensure recording continues
 * even when the app is backgrounded.
 */
@AndroidEntryPoint
class AudioCaptureService : Service() {

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // TODO: Create notification channel and show foreground notification
        return START_NOT_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        super.onDestroy()
        // TODO: Clean up audio resources
    }

    private fun createNotification(): Notification {
        // TODO: Build recording notification
        throw NotImplementedError("TODO")
    }
}