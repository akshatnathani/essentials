package com.akshat.essentials.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.database.ContentObserver
import android.net.Uri
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.provider.MediaStore
import androidx.core.app.NotificationCompat
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.akshat.essentials.R
import com.akshat.essentials.worker.ProcessScreenshotWorker

class ScreenshotForegroundService : Service() {
    private var observer: ContentObserver? = null

    override fun onCreate() {
        super.onCreate()
        ensureChannel()
        startForeground(SERVICE_NOTIFICATION_ID, serviceNotification())
        registerScreenshotObserver()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int = START_STICKY

    override fun onDestroy() {
        observer?.let { contentResolver.unregisterContentObserver(it) }
        observer = null
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun registerScreenshotObserver() {
        observer = object : ContentObserver(Handler(Looper.getMainLooper())) {
            override fun onChange(selfChange: Boolean, uri: Uri?) {
                super.onChange(selfChange, uri)
                if (uri != null) enqueue(uri)
            }
        }
        contentResolver.registerContentObserver(
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
            true,
            observer!!,
        )
    }

    private fun enqueue(uri: Uri) {
        val request = OneTimeWorkRequestBuilder<ProcessScreenshotWorker>()
            .setInputData(workDataOf(ProcessScreenshotWorker.KEY_URI to uri.toString()))
            .build()
        WorkManager.getInstance(this).enqueue(request)
    }

    private fun ensureChannel() {
        val manager = getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(
            NotificationChannel(SERVICE_CHANNEL_ID, getString(R.string.service_channel_name), NotificationManager.IMPORTANCE_LOW),
        )
    }

    private fun serviceNotification(): Notification {
        return NotificationCompat.Builder(this, SERVICE_CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_menu_camera)
            .setContentTitle("Essentials is watching screenshots")
            .setContentText("Local OCR and classification are ready.")
            .setOngoing(true)
            .build()
    }

    companion object {
        private const val SERVICE_CHANNEL_ID = "essentials_service"
        private const val SERVICE_NOTIFICATION_ID = 1001
    }
}

