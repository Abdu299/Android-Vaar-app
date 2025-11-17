package no.uio.ifi.in2000.team1.vrapp.utilities.notifications

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class BootCompletedReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        if (intent?.action == Intent.ACTION_BOOT_COMPLETED) {
            // Assuming your scheduling method is in the MyApp Application class
            context?.let { ctx ->
                val appContext = ctx.applicationContext
                if (appContext is MyApp) {
                    appContext.scheduleNotificationWork()
                }
            }
        }
    }
}
