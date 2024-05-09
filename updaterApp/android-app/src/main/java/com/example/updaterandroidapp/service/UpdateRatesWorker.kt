package com.example.updaterandroidapp.service

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import androidx.work.CoroutineWorker
import androidx.work.ListenableWorker
import androidx.work.WorkerParameters
import com.easyapps.updaterModule.UpdaterModuleApp
import com.example.updaterandroidapp.core.utils.Logger
import com.example.updaterandroidapp.models.WORKER_DEBUG_TAG
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.withContext

class UpdateRatesWorker(
    private val context: Context,
    params: WorkerParameters
) : CoroutineWorker(
    /* context = */ context,
    /* workerParams = */ params
) {

    override suspend fun doWork(): Result {
        return withContext(Dispatchers.IO + Job()) {
            try {
                Logger.log("doWork", WORKER_DEBUG_TAG)
                UpdaterModuleApp.getUpdaterRepository().updateSync()
                sendNotification(context, "Успех")
                Result.success()
            } catch (throwable: Throwable) {
                Logger.log(throwable, WORKER_DEBUG_TAG)
                sendNotification(context, "Ошибка: ${throwable.message}")
                Result.failure()
            }
        }
    }

    fun sendNotification(
        context: Context,
        message: String
    ) {
        if (!context.hasPermission(Manifest.permission.POST_NOTIFICATIONS)) return

        val channelId = "channel_id"
        val notificationId = 1
        val notificationManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Проверяем версию Android, так как создание каналов уведомлений требуется начиная с Android 8.0 (API 26)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Channel Name",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            notificationManager.createNotificationChannel(channel)
        }

        // Построение уведомления
        val notification = NotificationCompat.Builder(context, channelId)
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .build()

        // Отображение уведомления
        notificationManager.notify(notificationId, notification)
    }

    fun Context.hasPermission(permission: String): Boolean {
        return ContextCompat.checkSelfPermission(
            this, permission
        ) == PackageManager.PERMISSION_GRANTED
    }

}