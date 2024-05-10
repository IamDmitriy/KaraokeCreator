package com.example.updaterandroidapp.service

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.work.Worker
import androidx.work.WorkerParameters
import com.easyapps.updaterModule.UpdaterModuleApp
import com.example.updaterandroidapp.R
import com.example.updaterandroidapp.core.utils.Logger
import com.example.updaterandroidapp.core.utils.hasPermission
import com.example.updaterandroidapp.models.WORKER_DEBUG_TAG
import kotlin.random.Random

class UpdateRatesWorker(
    private val context: Context,
    params: WorkerParameters
) : Worker(
    /* context = */ context,
    /* workerParams = */ params
) {

    override fun doWork(): Result {
        sendNotification(context, "start")
        Logger.log("doWork", WORKER_DEBUG_TAG)
        return try {
            UpdaterModuleApp.getUpdaterRepository().updateAsync()
            sendNotification(context, "Успех")
            Result.success()
        } catch (throwable: Throwable) {
            Logger.log(throwable, WORKER_DEBUG_TAG)
            sendNotification(context, "Ошибка: ${throwable.message}")
            Result.failure()
        }
    }

    fun sendNotification(
        context: Context,
        message: String
    ) {
        if (!context.hasPermission(Manifest.permission.POST_NOTIFICATIONS)) return

        val channelId = "channel_id"
        val notificationId = Random.nextInt()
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
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .build()

        // Отображение уведомления
        notificationManager.notify(notificationId, notification)
    }

}