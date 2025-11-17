package no.uio.ifi.in2000.team1.vrapp.utilities.notifications

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

class MyApp : Application() {

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
        scheduleNotificationWork()
    }


    fun scheduleNotificationWork() {

        val notificationWork = PeriodicWorkRequestBuilder<NotificationWorker>(10, TimeUnit.MINUTES)
            .build()

        WorkManager.getInstance(this)
            .enqueueUniquePeriodicWork(
                "WeatherNotificationWork",
                ExistingPeriodicWorkPolicy.KEEP,
                notificationWork
            )
    }

    private fun createNotificationChannel() {

        val channel = NotificationChannel(
            NotificationService.CHANNEL_ID,
            "Notification",
            NotificationManager.IMPORTANCE_HIGH
        )
        channel.description = "Dette er for været varsler"

        val notificationManager =
            getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.createNotificationChannel(channel)
    }
}